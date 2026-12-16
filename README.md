# Ayan Android Design System

Shared Jetpack Compose theme and UI components for Ayan Android apps.
Supports Light and Dark themes, app-owned fonts, and Persian RTL layouts.

<img src="docs/screenshots/buttons-light.png" alt="Ayan buttons in Light mode, showing enabled and loading states" width="420">

## Getting Started

The library supports Android API 21+. Include `:designsystem` in your project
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

| Component                       | Guide                                          |
| ------------------------------- | ---------------------------------------------- |
| Bottom Sheet                    | [Usage](docs/BOTTOM_SHEET.md)                  |
| Modal                           | [Usage](docs/MODAL.md)                         |
| Text Area                       | [Usage](docs/TEXT_AREA.md)                     |
| Button                          | [Usage](docs/USAGE.md#buttons)                 |
| Icon Button                     | [Usage](docs/USAGE.md#icon-buttons)            |
| FAB and Extended FAB            | [Usage](docs/USAGE.md#floating-action-buttons) |
| Text Field and Number Field     | [Usage](docs/FIELDS.md#text-fields)            |
| Car and Motorcycle Plate Fields | [Usage](docs/PLATE_FIELDS.md#vehicle-plate-fields)   |

## Theming

Customize colors, typography, spacing, and corner radii through `AyanTheme`.
See [theme usage](docs/USAGE.md#use-the-library) and [brand colors](docs/USAGE.md#supply-the-apps-brand-colors).

## Sample App

Run the `app` configuration in Android Studio to explore the theme and components.
The galleries include Light/Dark and English/Persian examples.
Open **Bottom Sheet demo** for content/full height, gestures and the same appearance controls.
Open **Modal demo** for sizes, scrolling, actions, Light/Dark and LTR/RTL controls.
Open **Text Area demo** from **Theme foundations** for multiline input,
validation, counters, Read Only, and Disabled examples.

[Run instructions and previews](docs/SAMPLE_APP.md) ·
[Screenshots](docs/SAMPLE_APP.md#sample-app-screenshots)

## Documentation

- [Library usage and customization](docs/USAGE.md)
- [Bottom Sheet](docs/BOTTOM_SHEET.md)
- [Modal](docs/MODAL.md)
- [Multiline Text Area](docs/TEXT_AREA.md)
- [Text and number fields](docs/FIELDS.md)
- [Car and motorcycle plates](docs/PLATE_FIELDS.md)
- [Button visual guide and accessibility](docs/BUTTONS.md)
- [Roadmap and verification gaps](PLAN.md)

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

Follow the team's [code quality](docs/team/Mobile-team-code-quality.md),
[Git](docs/team/Ayan-Mobile-team-git-conventions.md), and
[Merge Request](docs/team/Ayan-Mobile-team-mr-convention.md) conventions.

## Reporting Issues

Report bugs and component requests in the team's issue tracker.
Include reproduction steps and a screenshot for visual issues.

## Useful Links

- [Central Design System in Figma](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1118)
- [Button design in Figma](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=59-18827)
