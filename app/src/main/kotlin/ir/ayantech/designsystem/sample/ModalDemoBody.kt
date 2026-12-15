package ir.ayantech.designsystem.sample

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.button.Button
import ir.ayantech.designsystem.compose.component.button.ButtonStyle
import ir.ayantech.designsystem.compose.component.textfield.TextField
import ir.ayantech.designsystem.compose.theme.AyanTheme

internal enum class ModalDemoBodyType {
    ShortText,
    LongText,
    Question,
    Form,
    Card,
    Image,
    TextWithIllustration,
}

@Composable
internal fun ModalDemoBody(type: ModalDemoBodyType) {
    when (type) {
        ModalDemoBodyType.ShortText -> {
            ModalDemoText(R.string.modal_demo_short_description)
        }
        ModalDemoBodyType.LongText -> {
            repeat(20) {
                ModalDemoText(R.string.modal_demo_short_description)
            }
        }
        ModalDemoBodyType.Question -> {
            ModalDemoText(R.string.modal_demo_question)
        }
        ModalDemoBodyType.Form -> {
            ModalDemoForm()
        }
        ModalDemoBodyType.Card -> {
            ModalDemoCard()
        }
        ModalDemoBodyType.Image -> {
            ModalDemoAsset(R.string.modal_demo_image_slot, 300.dp)
        }
        ModalDemoBodyType.TextWithIllustration -> {
            Column(modifier = Modifier.padding(bottom = 16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                ModalDemoAsset(R.string.modal_demo_illustration_slot, 160.dp)
                ModalDemoText(R.string.modal_demo_body)
            }
        }
    }
}

@Composable
private fun ModalDemoForm() {
    var first by rememberSaveable {
        mutableStateOf("")
    }
    var second by rememberSaveable {
        mutableStateOf("")
    }
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        ModalDemoText(R.string.modal_demo_form_subtitle)
        TextField(value = first, onValueChange = { value ->
            first = value
        }, label = stringResource(R.string.modal_demo_form_first))
        TextField(value = second, onValueChange = { value ->
            second = value
        }, label = stringResource(R.string.modal_demo_form_second))
    }
}

@Composable
private fun ModalDemoCard() {
    var selected by rememberSaveable {
        mutableStateOf(false)
    }
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        ModalDemoText(R.string.modal_demo_card_description)
        Button(
            label = stringResource(R.string.modal_demo_card),
            onClick = {
                selected = !selected
            },
            modifier = Modifier.fillMaxWidth(),
            style = if (selected) {
                ButtonStyle.Filled
            } else {
                ButtonStyle.Outlined
            },
        )
    }
}

@Composable
private fun ModalDemoAsset(@StringRes label: Int, height: Dp) {
    Box(
        modifier = Modifier.fillMaxWidth().height(height)
            .background(AyanTheme.current.colors.layer.level1, RoundedCornerShape(8.dp)),
        contentAlignment = Alignment.Center,
    ) {
        ModalDemoText(label)
    }
}

@Composable
private fun ModalDemoText(@StringRes text: Int) {
    BasicText(
        text = stringResource(text),
        style = AyanTheme.current.typography.text4Regular.copy(color = AyanTheme.current.colors.text.gray2),
    )
}
