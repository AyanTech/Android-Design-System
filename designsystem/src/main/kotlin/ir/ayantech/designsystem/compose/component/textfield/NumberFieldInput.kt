package ir.ayantech.designsystem.compose.component.textfield

internal fun dispatchNumberFieldValueChange(value: String, onValueChange: (String) -> Unit) {
    val digitsOnly = value.all { character ->
        character.isDigit()
    }
    if (digitsOnly) {
        onValueChange(value)
    }
}
