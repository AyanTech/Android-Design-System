package ir.ayantech.designsystem.compose.component.textfield

internal fun validateAndDispatchNumberFieldValueChange(value: String, onValueChange: (String) -> Unit) {
    val digitsOnly = value.all { character ->
        character.isDigit()
    }
    if (digitsOnly) {
        onValueChange(value)
    }
}
