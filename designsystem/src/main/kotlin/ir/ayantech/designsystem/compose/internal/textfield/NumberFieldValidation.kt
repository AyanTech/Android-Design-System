package ir.ayantech.designsystem.compose.internal.textfield



internal fun validateAndDispatchNumberFieldValueChange(value: String, onValueChange: (String) -> Unit) {
    val digitsOnly = value.all { character ->
        character.isDigit()
    }
    if (digitsOnly) {
        onValueChange(value)
    }
}
