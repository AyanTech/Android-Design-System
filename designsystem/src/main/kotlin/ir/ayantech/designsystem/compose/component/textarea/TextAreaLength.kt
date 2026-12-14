package ir.ayantech.designsystem.compose.component.textarea

internal fun canAcceptTextAreaEdit(currentValue: String, proposedValue: String, maxLength: Int?): Boolean {
    require(maxLength == null || maxLength >= 0) {
        "maxLength must be non-negative."
    }
    if (proposedValue == currentValue) {
        return false
    }

    if (maxLength == null) {
        return true
    }

    if (proposedValue.length <= maxLength) {
        return true
    }

    if (proposedValue.length < currentValue.length) {
        return true
    }

    return false
}
