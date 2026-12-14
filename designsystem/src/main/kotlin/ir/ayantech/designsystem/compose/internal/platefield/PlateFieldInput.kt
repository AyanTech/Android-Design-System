package ir.ayantech.designsystem.compose.internal.platefield


internal const val CAR_PLATE_PREFIX_LENGTH = 2
internal const val CAR_PLATE_SERIAL_LENGTH = 3
internal const val CAR_PLATE_REGION_LENGTH = 2
internal const val MOTORCYCLE_PLATE_PREFIX_LENGTH = 3
internal const val MOTORCYCLE_PLATE_SERIAL_LENGTH = 5

internal fun normalizePlateSegment(value: String, maxDigits: Int): String? {
    if (value.length > maxDigits) {
        return null
    }

    return buildString(value.length) {
        for (character in value) {
            val digit = character.digitToIntOrNull() ?: return null
            append(digit.digitToChar())
        }
    }
}

internal fun displayPlateDigits(value: String): String {
    val digitGlyphs = "۰۱۲۳۴۵۶۷۸۹"
    return buildString(value.length) {
        for (character in value) {
            val digit = character.digitToIntOrNull()
            append(if (digit == null) {
                character
            } else {
                digitGlyphs[digit]
            })
        }
    }
}
