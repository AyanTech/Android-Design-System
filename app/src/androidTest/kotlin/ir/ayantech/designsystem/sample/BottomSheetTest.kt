package ir.ayantech.designsystem.sample

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.InputMode
import androidx.compose.ui.input.InputModeManager
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalInputModeManager
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performKeyInput
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.pressKey
import androidx.compose.ui.test.swipeDown
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.test.platform.app.InstrumentationRegistry
import ir.ayantech.designsystem.compose.component.bottomsheet.BottomSheet
import ir.ayantech.designsystem.compose.component.bottomsheet.BottomSheetHeight
import ir.ayantech.designsystem.compose.component.button.Button
import ir.ayantech.designsystem.compose.theme.AyanTheme
import java.util.Locale
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

@RunWith(Parameterized::class)
class BottomSheetTest(private val dark: Boolean, private val rtl: Boolean) {
    @get:Rule
    val compose = createComposeRule()

    @Test
    fun closeRequestsDismissalAndCallerRemovesDialog() {
        var opened by mutableStateOf(true)
        compose.setContent {
            TestTheme {
                if (opened) {
                    BottomSheet(onDismissRequest = {
                        opened = false
                    }, title = "Decision") {
                        BasicText("Body")
                    }
                }
            }
        }

        compose.onNodeWithContentDescription(
            InstrumentationRegistry.getInstrumentation().targetContext
                .getString(ir.ayantech.designsystem.R.string.ds_modal_close),
        ).performClick()

        compose.onNodeWithText("Decision").assertDoesNotExist()
    }

    @Test
    fun longBodyScrollsWhileFooterRemainsReachable() {
        compose.setContent {
            TestTheme {
                BottomSheet(onDismissRequest = {}, title = "Decision", footer = {
                    Button(label = "Confirm", onClick = {})
                }) {
                    repeat(100) { index ->
                        BasicText("Paragraph $index")
                    }
                }
            }
        }

        compose.onNodeWithText("Confirm").assertIsDisplayed()
        compose.onNodeWithText("Paragraph 99").performScrollTo()

        compose.onNodeWithText("Paragraph 99").assertIsDisplayed()
        compose.onNodeWithText("Confirm").assertIsDisplayed()
    }

    @Test
    fun backDoesNotDismissWhenDisabled() {
        compose.setContent {
            TestTheme {
                BottomSheet(onDismissRequest = {
                    error("Back must not request dismissal")
                }, title = "Protected", dismissOnBackPress = false) {
                    BasicText("Body")
                }
            }
        }

        InstrumentationRegistry.getInstrumentation().uiAutomation
            .performGlobalAction(android.accessibilityservice.AccessibilityService.GLOBAL_ACTION_BACK)

        compose.onNodeWithText("Protected").assertIsDisplayed()
    }

    @Test
    fun dialogRetainsCallerLocale() {
        val base = InstrumentationRegistry.getInstrumentation().targetContext
        val configuration = Configuration(base.resources.configuration)
        configuration.setLocale(Locale.forLanguageTag("fa"))
        val localized = base.createConfigurationContext(configuration)
        compose.setContent {
            TestTheme {
                CompositionLocalProvider(LocalContext provides localized) {
                    BottomSheet(onDismissRequest = {}, title = "Language") {
                        BasicText(stringResource(R.string.modal_demo_body))
                    }
                }
            }
        }

        compose.onNodeWithContentDescription("بستن").assertIsDisplayed()
        compose.onNodeWithText("توضیحات مودال را بخوانید و سپس ادامه دهید.").assertIsDisplayed()
    }

    @Test
    fun absentTitleOmitsHeaderAndCloseAction() {
        compose.setContent {
            TestTheme {
                BottomSheet(onDismissRequest = {}) {
                    BasicText("Guidance")
                }
            }
        }

        compose.onNodeWithText("Guidance").assertIsDisplayed()
        compose.onNodeWithContentDescription(
            InstrumentationRegistry.getInstrumentation().targetContext
                .getString(ir.ayantech.designsystem.R.string.ds_modal_close),
        ).assertDoesNotExist()
    }

    @Test
    fun largeTextKeepsLongBodyAndFooterReachable() {
        compose.setContent {
            TestTheme {
                val density = LocalDensity.current.density
                CompositionLocalProvider(LocalDensity provides Density(density, fontScale = 1.8f)) {
                    BottomSheet(onDismissRequest = {}, title = "A longer title that must wrap without hiding the actions", footer = {
                        Button(label = "Confirm", onClick = {})
                    }) {
                        repeat(100) { index ->
                            BasicText("Paragraph $index")
                        }
                    }
                }
            }
        }

        compose.onNodeWithText("Confirm").assertIsDisplayed()
        compose.onNodeWithText("Paragraph 99").performScrollTo()

        compose.onNodeWithText("Paragraph 99").assertIsDisplayed()
        compose.onNodeWithText("Confirm").assertIsDisplayed()
    }

    @Test
    fun enlargedActionLabelsRemainSingleLineAndClickable() {
        val label = if (rtl) {
            "تأیید اطلاعات واردشده و ادامه به مرحله بعد"
        } else {
            "Confirm the entered information and continue to the next step"
        }
        var confirmed = false
        compose.setContent {
            TestTheme {
                val density = LocalDensity.current.density
                CompositionLocalProvider(LocalDensity provides Density(density, fontScale = 2f)) {
                    BottomSheet(onDismissRequest = {}, title = "Decision", footer = {
                        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            Button(
                                label = label,
                                onClick = {
                                    confirmed = true
                                },
                                modifier = Modifier.weight(1f),
                            )
                            Button(
                                label = "Cancel and return to the previous step",
                                onClick = {},
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }) {
                        BasicText("Body", style = AyanTheme.current.typography.text4Regular)
                    }
                }
            }
        }
        val results = mutableListOf<TextLayoutResult>()

        compose.onNodeWithText(label, useUnmergedTree = true)
            .performSemanticsAction(SemanticsActions.GetTextLayoutResult) { getResult ->
                getResult(results)
            }

        assertEquals(1, results.single().lineCount)
        assertTrue(results.single().isLineEllipsized(0))
        compose.onNodeWithText(label).assertIsDisplayed().performClick()
        assertTrue(confirmed)
    }

    @Test
    fun largeTextKeepsVerticalFooterPinnedInCompactWindow() {
        val title = if (rtl) {
            "بررسی اطلاعات"
        } else {
            "Review details"
        }
        compose.setContent {
            TestTheme {
                val density = LocalDensity.current.density
                CompositionLocalProvider(LocalDensity provides Density(density, fontScale = 2f)) {
                    BottomSheet(
                        onDismissRequest = {},
                        modifier = Modifier.heightIn(max = 480.dp),
                        title = title,
                        footer = {
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Button(label = "Confirm", onClick = {})
                                Button(label = "Cancel", onClick = {})
                                BasicText("Time remaining: 02:14", style = AyanTheme.current.typography.text4Regular)
                            }
                        },
                    ) {
                        repeat(30) { index ->
                            BasicText("Paragraph $index", style = AyanTheme.current.typography.text4Regular)
                        }
                    }
                }
            }
        }

        compose.onNodeWithText("Confirm").assertIsDisplayed()
        compose.onNodeWithText("Cancel").assertIsDisplayed()
        compose.onNodeWithText("Paragraph 29").performScrollTo().assertIsDisplayed()
        compose.onNodeWithText("Cancel").assertIsDisplayed().performClick()
        compose.onNodeWithText(title).assertIsDisplayed()
        val results = mutableListOf<TextLayoutResult>()
        compose.onNodeWithText(title).performSemanticsAction(SemanticsActions.GetTextLayoutResult) { getResult ->
            getResult(results)
        }
        assertFalse(results.single().hasVisualOverflow)
    }

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun focusedCloseCanBeActivatedWithEnter() {
        var opened by mutableStateOf(true)
        var dialogInputMode: InputModeManager? = null
        compose.setContent {
            TestTheme {
                if (opened) {
                    BottomSheet(onDismissRequest = {
                        opened = false
                    }, title = "Keyboard decision") {
                        dialogInputMode = LocalInputModeManager.current
                        BasicText("Body")
                    }
                }
            }
        }
        val close = compose.onNodeWithContentDescription(
            InstrumentationRegistry.getInstrumentation().targetContext
                .getString(ir.ayantech.designsystem.R.string.ds_modal_close),
        )
        compose.runOnIdle {
            checkNotNull(dialogInputMode).requestInputMode(InputMode.Keyboard)
        }
        compose.waitForIdle()
        close.performSemanticsAction(SemanticsActions.RequestFocus) { request ->
            request()
        }

        compose.waitForIdle()
        close.performKeyInput {
            pressKey(Key.Enter)
        }

        compose.onNodeWithText("Keyboard decision").assertDoesNotExist()
    }

    @Test
    fun fullHeightExpandsShortContentBeyondItsNaturalHeight() {
        var height by mutableStateOf(BottomSheetHeight.Content)
        compose.setContent {
            TestTheme {
                BottomSheet({}, modifier = Modifier.testTag("sheet"), height = height, title = "Decision") {
                    BasicText("Short body")
                }
            }
        }
        val shortHeight = compose.onNodeWithTag("sheet").fetchSemanticsNode().boundsInRoot.height

        compose.runOnIdle {
            height = BottomSheetHeight.Full
        }
        compose.waitForIdle()

        val fullHeight = compose.onNodeWithTag("sheet").fetchSemanticsNode().boundsInRoot.height
        assertTrue(fullHeight > shortHeight * 2)
        compose.onNodeWithText("Short body").assertIsDisplayed()
    }

    @Test
    fun swipeDownRequestsDismissalWithoutAVisibleHandle() {
        var opened by mutableStateOf(true)
        compose.setContent {
            TestTheme {
                if (opened) {
                    BottomSheet(
                        onDismissRequest = {
                            opened = false
                        },
                        modifier = Modifier.testTag("sheet"),
                        title = "Swipe decision",
                        showDragHandle = false,
                    ) {
                        BasicText("Short body")
                    }
                }
            }
        }

        compose.onNodeWithTag("sheet").performTouchInput {
            swipeDown(startY = 2f, endY = height - 1f, durationMillis = 200)
        }
        compose.waitForIdle()

        compose.onNodeWithText("Swipe decision").assertDoesNotExist()
    }

    @Composable
    private fun TestTheme(content: @Composable () -> Unit) {
        val direction = if (rtl) {
            LayoutDirection.Rtl
        } else {
            LayoutDirection.Ltr
        }
        AyanTheme(theme = AyanTheme(darkTheme = dark)) {
            CompositionLocalProvider(LocalLayoutDirection provides direction, content = content)
        }
    }

    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "dark={0}, rtl={1}")
        fun modes(): List<Array<Boolean>> {
            return listOf(arrayOf(false, false), arrayOf(false, true), arrayOf(true, false), arrayOf(true, true))
        }
    }
}
