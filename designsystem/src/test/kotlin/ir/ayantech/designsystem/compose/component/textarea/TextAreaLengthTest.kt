package ir.ayantech.designsystem.compose.component.textarea

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TextAreaLengthTest {
    @Test
    fun absentLimitAcceptsLongInput() {
        val proposed = "a".repeat(101)

        val accepted = canAcceptTextAreaEdit("", proposed, null)

        assertTrue(accepted)
    }

    @Test
    fun exactLimitIsAccepted() {
        val proposed = "abc"

        val accepted = canAcceptTextAreaEdit("ab", proposed, 3)

        assertTrue(accepted)
    }

    @Test
    fun insertionBeyondLimitIsRejected() {
        val current = "abc"

        val accepted = canAcceptTextAreaEdit(current, "abcd", 3)

        assertFalse(accepted)
    }

    @Test
    fun oversizedPasteIsRejectedAsAWhole() {
        val current = "ab"

        val accepted = canAcceptTextAreaEdit(current, "ab pasted text", 4)

        assertFalse(accepted)
    }

    @Test
    fun replacingSelectedTextWithinLimitIsAccepted() {
        val current = "abcd"

        val accepted = canAcceptTextAreaEdit(current, "aXYd", 4)

        assertTrue(accepted)
    }

    @Test
    fun deletionAtLimitIsAccepted() {
        val current = "abcd"

        val accepted = canAcceptTextAreaEdit(current, "abc", 4)

        assertTrue(accepted)
    }

    @Test
    fun zeroLimitRejectsNonEmptyInput() {
        val proposed = "a"

        val accepted = canAcceptTextAreaEdit("", proposed, 0)

        assertFalse(accepted)
    }

    @Test
    fun zeroLimitAllowsClearingAnExternalValue() {
        val current = "external"

        val accepted = canAcceptTextAreaEdit(current, "", 0)

        assertTrue(accepted)
    }

    @Test
    fun anOverLimitExternalValueCanBeShortened() {
        val current = "external"

        val accepted = canAcceptTextAreaEdit(current, "externa", 3)

        assertTrue(accepted)
    }

    @Test
    fun anOverLimitExternalValueCannotGrow() {
        val current = "external"

        val accepted = canAcceptTextAreaEdit(current, "external!", 3)

        assertFalse(accepted)
    }

    @Test
    fun unchangedTextDoesNotDispatchAnEdit() {
        val current = "abc"

        val accepted = canAcceptTextAreaEdit(current, current, 3)

        assertFalse(accepted)
    }

    @Test
    fun newlineAndPersianLettersCountTowardTheLimit() {
        val proposed = "اب\nج"

        val accepted = canAcceptTextAreaEdit("اب", proposed, 3)

        assertFalse(accepted)
    }

    @Test
    fun emojiIsRejectedWithoutSplittingItsSurrogatePair() {
        val proposed = "a\uD83D\uDE00"

        val accepted = canAcceptTextAreaEdit("a", proposed, 2)

        assertFalse(accepted)
    }

    @Test(expected = IllegalArgumentException::class)
    fun negativeLimitIsRejected() {
        val invalidLimit = -1

        canAcceptTextAreaEdit("", "a", invalidLimit)
    }
}
