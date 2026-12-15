# Sample App

[Back to README](../README.md)

## Run the sample app

Run `app` in Android Studio, or install and launch it:

```sh
./gradlew :app:installDebug
adb shell am start -n ir.ayantech.designsystem.sample/.MainActivity
```

Open Colors, Typography, Button demo, or Text fields from **Theme foundations**.
Use the gallery controls to switch appearance and language.
For the Debug button and plate galleries, use their device launcher entries.
Sample APKs are for non-production use; see the [signing policy](team/Ayan-Android-Project-Policies.md#signing-configuration).

## View Compose previews in Android Studio

Sync, select the `app` Debug variant, and open a preview file in **Split/Design**:

| Preview | File |
| --- | --- |
| Theme | [ThemeSamplesPreview.kt](../app/src/debug/kotlin/ir/ayantech/designsystem/sample/ThemeSamplesPreview.kt) |
| Buttons | [ButtonMatrixPreview.kt](../app/src/debug/kotlin/ir/ayantech/designsystem/sample/ButtonMatrixPreview.kt) |
| Button usage | [ButtonUsagePreview.kt](../app/src/debug/kotlin/ir/ayantech/designsystem/sample/ButtonUsagePreview.kt) |
| Text fields | [TextFieldPreview.kt](../app/src/debug/kotlin/ir/ayantech/designsystem/sample/TextFieldPreview.kt) |
| Plates | [PlateFieldsPreview.kt](../app/src/debug/kotlin/ir/ayantech/designsystem/sample/PlateFieldsPreview.kt) |

Use Interactive Mode for input, or Run Preview on a device.

## Sample app source guide

`:designsystem` owns the theme and components. `:app` supplies fonts, brand colors,
and gallery navigation. See [MainActivity.kt](../app/src/main/kotlin/ir/ayantech/designsystem/sample/MainActivity.kt)
for theme setup and [ButtonDemo.kt](../app/src/main/kotlin/ir/ayantech/designsystem/sample/ButtonDemo.kt)
for usage.

## Sample app screenshots

| Screen | Light | Dark |
| --- | --- | --- |
| Colors | <img src="screenshots/colors-light.png" alt="Colors screen in Light mode, showing the Light and Dark palette columns" width="270"> | <img src="screenshots/colors-dark.png" alt="Colors screen in Dark mode, showing the Light and Dark palette columns" width="270"> |
| Typography | <img src="screenshots/typography-light.png" alt="Typography screen in Light mode with font sizes and line heights" width="270"> | <img src="screenshots/typography-dark.png" alt="Typography screen in Dark mode with font sizes and line heights" width="270"> |

Component screenshots are included with their usage:

- [Buttons](USAGE.md#buttons)
- [Icon Buttons](USAGE.md#icon-buttons)
- [FAB and Extended FAB](USAGE.md#floating-action-buttons)
- [Text and number fields](FIELDS.md#screenshots)
- [Car and motorcycle plates](PLATE_FIELDS.md#screenshots)

## Modal demo

Open **Modal demo** from Theme foundations. See [Modal controls and usage](MODAL.md#preview-and-sample) for the size, content, footer, theme and direction switches.
