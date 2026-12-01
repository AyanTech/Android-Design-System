# Android Project Build and Migration Rules

## Purpose

This document defines the required build-tool versions, Gradle conventions, dependency management, and release-signing rules for the Android project.

The words **MUST**, **MUST NOT**, **SHOULD**, and **SHOULD NOT** describe the expected level of enforcement.

## 1. Required Build Toolchain

| Tool | Required version |
|------|------------------|
| Android Gradle Plugin (AGP) | `9.3.0` |
| Kotlin | `2.4.0` |
| Kotlin Symbol Processing (KSP) | `2.3.9` |
| Gradle | `9.6.0` |
| JDK | `17` |

AGP `9.3.0` requires Gradle `9.5.0` or newer. This project standardizes on Gradle `9.6.0`, which is newer than that minimum.

The required `gradle/wrapper/gradle-wrapper.properties` value is:

```properties
distributionUrl=https\://services.gradle.org/distributions/gradle-9.6.0-bin.zip
```

All developers and build agents MUST use the committed Gradle wrapper. A separately installed system Gradle version MUST NOT be required.

## 2. Kotlin Rules for AGP 9

- Android modules MUST use AGP 9's built-in Kotlin support.
- Android modules MUST NOT apply `org.jetbrains.kotlin.android` or `kotlin-android`.
- Kotlin compiler settings MUST use `kotlin { compilerOptions { ... } }`, not `android { kotlinOptions { ... } }`.

## 3. Kotlin DSL Migration

All Gradle Groovy scripts MUST be migrated to Kotlin DSL.

| Groovy file | Kotlin DSL replacement |
|-------------|------------------------|
| `settings.gradle` | `settings.gradle.kts` |
| Root `build.gradle` | Root `build.gradle.kts` |
| Module `build.gradle` | Module `build.gradle.kts` |
| Applied `*.gradle` script | `*.gradle.kts` or a convention plugin |

Migration rules:

1. Rename and migrate one build file at a time.
2. Build and test after each module migration.
3. Use type-safe assignments such as `isMinifyEnabled = true`.
4. Use function calls such as `implementation(...)` instead of Groovy's space-separated syntax.
5. Replace `ext` properties with version-catalog entries or typed convention plugin configuration.
6. Avoid dynamic Groovy APIs and deprecated AGP variant APIs.
7. Do not keep both the Groovy and Kotlin DSL version of the same build file.

Example conversion:

```groovy
// Before: app/build.gradle
plugins {
    id 'com.android.application'
}

android {
    namespace 'com.example.app'

    buildTypes {
        release {
            minifyEnabled true
        }
    }
}

dependencies {
    implementation 'androidx.core:core-ktx:1.17.0'
}
```

```kotlin
// After: app/build.gradle.kts
plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.app"

    buildTypes {
        release {
            isMinifyEnabled = true
        }
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
}
```

## 4. Version Catalog Rules

- Plugin and dependency versions MUST be centralized in `gradle/libs.versions.toml`.
- Module build files MUST use `libs` aliases instead of hardcoded dependency coordinates and versions.
- Aliases MUST use clear, consistent names based on the artifact or feature.
- Libraries sharing a release train SHOULD reference the same version key.
- A dependency version MUST NOT be duplicated across module build files.
- Dependency bundles SHOULD be limited to groups that are normally added and upgraded together.
- The standard `gradle/libs.versions.toml` catalog is loaded automatically; do not import that same file manually in `settings.gradle.kts`.

### `gradle/libs.versions.toml`

```toml
[versions]
agp = "9.3.0"
kotlin = "2.4.0"
ksp = "2.3.9"
androidx-core = "1.17.0"

[libraries]
kotlin-gradle-plugin = {
    module = "org.jetbrains.kotlin:kotlin-gradle-plugin",
    version.ref = "kotlin"
}
ksp-gradle-plugin = {
    module = "com.google.devtools.ksp:symbol-processing-gradle-plugin",
    version.ref = "ksp"
}
androidx-core-ktx = {
    module = "androidx.core:core-ktx",
    version.ref = "androidx-core"
}

[plugins]
android-application = {
    id = "com.android.application",
    version.ref = "agp"
}
android-library = {
    id = "com.android.library",
    version.ref = "agp"
}
```

### Root `build.gradle.kts`

```kotlin
buildscript {
    dependencies {
        // Pins the versions used by AGP's built-in Kotlin and KSP integration.
        classpath(libs.kotlin.gradle.plugin)
        classpath(libs.ksp.gradle.plugin)
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
}
```

### Android module `build.gradle.kts`

```kotlin
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.example.app"

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)

    // Example only; replace with the project's actual KSP processor.
    // ksp(libs.room.compiler)
}
```

## 5. Shared Fake Signing Rules

### Goal

Every developer and build agent MUST be able to run debug and release builds without receiving the real production keystore, creating a personal keystore, or editing local configuration.

The repository, therefore, contains a clearly named fake development keystore and fake credentials. This key provides build convenience only and MUST NOT be used to publish an application.

### Files committed to the repository

```text
project-root/
├── fake-signing.jks
├── gradle.properties
└── app/
    └── build.gradle.kts
```

The fake keystore MUST:

- be named `fake-signing.jks`;
- be stored at the project root;
- contain no real or previously used production signing identity;
- use only the public fake credentials documented below;
- be committed so a fresh clone builds without signing setup; and
- be replaced immediately if it is ever used for a published application.

### Committed root `gradle.properties`

Add these non-secret development defaults to the root `gradle.properties`:

```properties
# Shared fake signing configuration for local and non-production builds only.
FAKE_SIGNING_STORE_FILE=fake-signing.jks
FAKE_SIGNING_STORE_PASSWORD=fake-signing-password
FAKE_SIGNING_KEY_ALIAS=fake-signing-key
FAKE_SIGNING_KEY_PASSWORD=fake-signing-password
```

These values are intentionally public. Real signing values MUST NOT be added to the project-level `gradle.properties` file.

### Create the fake JKS file once

The repository owner runs this command once and commits the generated `fake-signing.jks`. Individual developers MUST NOT need to run it.

```bash
keytool -genkeypair \
  -keystore fake-signing.jks \
  -storetype JKS \
  -storepass fake-signing-password \
  -alias fake-signing-key \
  -keypass fake-signing-password \
  -keyalg RSA \
  -keysize 2048 \
  -validity 10000 \
  -dname "CN=Fake Development Key, OU=Mobile, O=Example, L=Tehran, ST=Tehran, C=IR"
```

val verifyProductionSigning by tasks.registering { group = "verification" description = "Fails when a production build still uses fake signing."

```
doLast {
    check(hasProductionSigning) {
        "Production publishing is blocked: fake-signing.jks is active."
    }
}
```

}

tasks.matching { it.name == "bundleRelease" }.configureEach { mustRunAfter(verifyProductionSigning) }

````

Local and test builds may use the shared fake key:

```bash
./gradlew assembleDebug
./gradlew assembleRelease
./gradlew bundleRelease
````

The production pipeline MUST request verification in the same Gradle invocation:

```bash
./gradlew verifyProductionSigning bundleRelease
```

### Production override

Production credentials MUST come from protected CI variables, a secret manager, or the developer's user-level `~/.gradle/gradle.properties`. All four production values MUST be supplied together. A partial production configuration fails immediately instead of mixing real and fake values.

Example environment-variable names for CI:

```bash
PRODUCTION_SIGNING_STORE_FILE=/secure/path/release.jks
PRODUCTION_SIGNING_STORE_PASSWORD=protected-store-password
PRODUCTION_SIGNING_KEY_ALIAS=protected-key-alias
PRODUCTION_SIGNING_KEY_PASSWORD=protected-key-password
```

The real keystore path MUST point to a protected file provided by CI. The real keystore and credentials MUST never be copied into the repository.

### `.gitignore`

```gitignore
*.iml
.gradle
/local.properties
.DS_Store
/build
/captures
.externalNativeBuild
.cxx
local.properties
/.idea/
/.kotlin/
```

### README section

Add this text to the project README:

```markdown
## Signing configuration

The repository includes `fake-signing.jks` and fake credentials in
`gradle.properties`. They allow local and non-production builds to work
immediately after cloning the project. Developers do not need the production
keystore and must not generate individual JKS files.
```

## 6. Migration Order

Use small, reviewable changes in this order:

 1. Ensure the build runs with JDK 17.
 2. Update the Gradle wrapper to `9.6.0`.
 3. Upgrade AGP to `9.3.0`.
 4. Migrate Android modules to built-in Kotlin.
 5. Pin Kotlin `2.4.0` on the root build classpath.
 6. Migrate Groovy scripts to Kotlin DSL.
 7. Create the version catalog and replace hardcoded versions.
 8. Generate and commit the shared `fake-signing.jks` file.
 9. Add fake signing defaults to the root `gradle.properties`.
10. Update the README with the signing rules.
11. Run the verification checklist.

## 7. Verification Checklist

Before merging the migration:

- [ ] No `build.gradle` or `settings.gradle` Groovy scripts remain.
- [ ] AGP is `9.3.0` and the Gradle wrapper is `9.6.0`.
- [ ] Android modules do not apply `org.jetbrains.kotlin.android`.
- [ ] No dependency version is hardcoded in a module build file.
- [ ] Root `gradle.properties` contains only the documented `FAKE_SIGNING_*` values.
- [ ] `fake-signing.jks` exists at the project root and is committed.
- [ ] A fresh clone builds without signing setup.
- [ ] The README clearly states that the committed key is fake.
- [ ] Debug build succeeds: `./gradlew assembleDebug`.
- [ ] Release build succeeds with the committed fake signing configuration: `./gradlew assembleRelease`.
- [ ] A clean build succeeds: `./gradlew clean build`.

## References

- [Android Gradle Plugin 9.3 release notes](https://developer.android.com/build/releases/agp-9-3-0-release-notes)
- [Migrate to built-in Kotlin](https://developer.android.com/build/migrate-to-built-in-kotlin)
- [Migrate to Kotlin DSL](https://developer.android.com/build/migrate-to-kotlin-dsl)
- [Migrate to version catalogs](https://developer.android.com/build/migrate-to-catalogs)
- [Getting started with KSP](https://kotlinlang.org/docs/ksp-quickstart.html)
- [Gradle build environment and property precedence](https://docs.gradle.org/current/userguide/build_environment.html)