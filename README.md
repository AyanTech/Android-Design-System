# Ayan Android Design System

Shared Jetpack Compose theme and UI components for Ayan Android apps.
Supports Light and Dark themes, app-owned fonts, and Persian RTL layouts.

<img src="doc/screenshots/buttons-light.png" alt="Ayan buttons in Light mode, showing enabled and loading states" width="420">

## Getting Started

The library supports Android API 21+.

For a [JitPack release](https://jitpack.io/#AyanTech/Android-Design-System), add
`maven("https://jitpack.io")` to `dependencyResolutionManagement.repositories`
in `settings.gradle.kts`. Replace `<tag>` with the release tag in your module:

```kotlin
implementation("com.github.AyanTech:Android-Design-System:<tag>")
```

For local development, include `:designsystem` in your project
and add it to the consuming module:

```kotlin
dependencies {
    implementation(project(":designsystem"))
}
```

Wrap your UI in `AyanTheme`. Supply localized labels and actions from your app:

```kotlin
AyanTheme(theme = AyanTheme(darkTheme = isSystemInDarkTheme())) {
    PrimaryButton(label = saveLabel, onClick = onSave)
}
```

## Components

Each guide contains usage and screenshots.

| Component | Guide |
| --- | --- |
| Button | [Usage and screenshots](doc/BUTTON.md) |
| Icon Button | [Usage and screenshots](doc/ICON_BUTTON.md) |
| FAB | [Usage and screenshots](doc/FAB.md) |
| Extended FAB | [Usage and screenshots](doc/EXTENDED_FAB.md) |
| Text Field | [Usage and screenshots](doc/TEXT_FIELD.md) |
| Number Field | [Usage and screenshots](doc/NUMBER_FIELD.md) |
| Car Plate Field | [Usage and screenshots](doc/CAR_PLATE_FIELD.md) |
| Motorcycle Plate Field | [Usage and screenshots](doc/MOTORCYCLE_PLATE_FIELD.md) |
| Text Area | [Usage and screenshots](doc/TEXT_AREA.md) |
| Modal | [Usage and screenshots](doc/MODAL.md) |
| Bottom Sheet | [Usage and screenshots](doc/BOTTOM_SHEET.md) |

## Theming

The app supplies fonts and optional brand action palettes:

```kotlin
val theme = AyanTheme(
    darkTheme = isSystemInDarkTheme(),
    typography = Typography(appFontFamily),
    actionPalettes = ActionPalettes(
        primary = ActionPaletteSet(light = brandLight, dark = brandDark),
    ),
)
AyanTheme(theme = theme) {
    PrimaryButton(label = saveLabel, onClick = onSave)
}
```

Import theme types from `ir.ayantech.designsystem.compose.theme`.
`brandLight` and `brandDark` are app-owned `ActionPalette` values; omitted
palettes use defaults. Read tokens through `AyanTheme.colors`,
`AyanTheme.typography`, `AyanTheme.radius`, and `AyanTheme.space`.
See [sample theme setup](app/src/main/kotlin/ir/ayantech/designsystem/sample/MainActivity.kt).

| Foundation | Light | Dark |
| --- | --- | --- |
| Colors | <img src="doc/screenshots/colors-light.png" alt="Colors, Light" width="240"> | <img src="doc/screenshots/colors-dark.png" alt="Colors, Dark" width="240"> |
| Typography | <img src="doc/screenshots/typography-light.png" alt="Typography, Light" width="240"> | <img src="doc/screenshots/typography-dark.png" alt="Typography, Dark" width="240"> |

## Sample App

Run `app` in Android Studio, or install and launch it:

```sh
./gradlew :app:installDebug
adb shell am start -n ir.ayantech.designsystem.sample/.MainActivity
```

Explore the component demos from **Theme foundations** and use their appearance
and language controls. Component files include Compose previews; select the Debug
variant and open **Split/Design** in Android Studio.

`:app` depends on `:designsystem`. The library owns theme tokens and UI behavior;
apps own content, screen state, navigation, and business rules.

## Building From Source

Install Android SDK Platform 37 and set `ANDROID_HOME` or `sdk.dir` in
`local.properties`. The Gradle daemon requests JetBrains Runtime 25; JVM target is 17.

```sh
./gradlew :designsystem:assembleDebug :designsystem:testDebugUnitTest :designsystem:lintDebug
./gradlew :app:checkDebugAarMetadata :app:assembleDebug :app:lintDebug
```

See the [signing policy](docs/team/Ayan-Android-Project-Policies.md#signing-configuration)
for local APKs.

## Contributing

Keep one short guide per component in `doc/`, with usage and screenshots in
`doc/screenshots/`. Keep setup and theme guidance in this README.

Follow the team's [code quality](docs/team/Mobile-team-code-quality.md),
[Git](docs/team/Ayan-Mobile-team-git-conventions.md), and
[Merge Request](docs/team/Ayan-Mobile-team-mr-convention.md) conventions.

## Reporting Issues

Report bugs and component requests in the team's issue tracker.
Include reproduction steps and a screenshot for visual issues.

## Useful Links

- [Central Design System in Figma](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1118)
- [Button design in Figma](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=59-18827)
