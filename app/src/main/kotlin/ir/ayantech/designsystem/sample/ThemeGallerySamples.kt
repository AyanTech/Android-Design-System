package ir.ayantech.designsystem.sample

import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.theme.AyanTheme

@Composable
internal fun GalleryTypography() {
    val scale = AyanTheme.typography
    TypeGroup(
        R.string.gallery_type_bold,
        listOf(
            scale.text1Bold, scale.text2Bold, scale.text3Bold, scale.text4Bold, scale.text5Bold, scale.text6Bold,
            scale.text7Bold, scale.text8Bold, scale.text9Bold, scale.text10Bold, scale.text11Bold, scale.text12Bold, scale.text13Bold,
        ),
    )
    TypeGroup(
        R.string.gallery_type_medium,
        listOf(
            scale.text1Medium, scale.text2Medium, scale.text3Medium, scale.text4Medium, scale.text5Medium,
            scale.text6Medium, scale.text7Medium, scale.text8Medium, scale.text9Medium,
        ),
    )
    TypeGroup(
        R.string.gallery_type_regular,
        listOf(
            scale.text1Regular, scale.text2Regular, scale.text3Regular, scale.text4Regular, scale.text5Regular,
            scale.text6Regular, scale.text7Regular, scale.text8Regular, scale.text9Regular,
        ),
    )
    TypeGroup(
        R.string.gallery_type_light,
        listOf(
            scale.text1Light, scale.text2Light, scale.text3Light, scale.text4Light, scale.text5Light,
            scale.text6Light, scale.text7Light,
        ),
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TypeGroup(@StringRes label: Int, styles: List<TextStyle>) {
    val spacing = AyanTheme.spacing
    val colors = AyanTheme.colors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, colors.palette.neutral05, RoundedCornerShape(AyanTheme.radius.radiusLarge))
            .padding(spacing.spaceLarge),
        verticalArrangement = Arrangement.spacedBy(spacing.spaceMedium),
    ) {
        GalleryLabel(stringResource(label))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(spacing.spaceLarge),
            verticalArrangement = Arrangement.spacedBy(spacing.spaceMedium),
        ) {
            for (style in styles) {
                Column {
                    BasicText(
                        text = stringResource(R.string.gallery_type_sample),
                        style = style.copy(color = colors.palette.neutral10),
                    )
                    BasicText(
                        text = stringResource(
                            R.string.gallery_sp_pair,
                            style.fontSize.value.toInt(),
                            style.lineHeight.value.toInt(),
                        ),
                        style = AyanTheme.typography.text8Medium.copy(color = colors.palette.neutral10),
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun GalleryCorners() {
    val colors = AyanTheme.colors
    val radii = AyanTheme.radius
    val spacing = AyanTheme.spacing
    val stroke = colors.palette.primary08
    val corners = listOf(
        radii.radiusNone,
        radii.radiusSmall,
        radii.radiusMedium,
        radii.radiusLarge,
        radii.radiusXLarge,
        radii.radius2XLarge,
        radii.radius3XLarge,
        radii.radius4XLarge,
        radii.radius5XLarge,
        radii.radius6XLarge,
    )
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(spacing.spaceLarge),
        verticalArrangement = Arrangement.spacedBy(spacing.spaceLarge),
    ) {
        for (radius in corners) {
            val shape = RoundedCornerShape(radius)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    Modifier
                        .size(112.dp)
                        .background(colors.palette.neutral03, shape)
                        .border(1.dp, stroke, shape),
                )
                GalleryLabel(stringResource(R.string.gallery_dp, radius.value.toInt()))
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun GallerySpacing() {
    val colors = AyanTheme.colors
    val spacing = AyanTheme.spacing
    val steps = listOf(
        spacing.spaceNegative4, spacing.spaceNone, spacing.spaceSmall, spacing.spaceMedium, spacing.spaceLarge, spacing.spaceXLarge,
        spacing.space2XLarge, spacing.space3XLarge, spacing.space4XLarge,
        spacing.space5XLarge, spacing.space6XLarge, spacing.space7XLarge,
        spacing.space8XLarge, spacing.space9XLarge, spacing.space10XLarge,
        spacing.space11XLarge, spacing.space12XLarge,
    )
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(spacing.spaceMedium),
        verticalArrangement = Arrangement.spacedBy(spacing.spaceMedium),
    ) {
        for (step in steps) {
            Column(modifier = Modifier.widthIn(min = spacing.space6XLarge)) {
                GalleryLabel(stringResource(R.string.gallery_dp, step.value.toInt()))
                Box(
                    Modifier
                        .width(step.coerceAtLeast(0.dp))
                        .height(spacing.spaceSmall)
                        .background(colors.palette.primary08),
                )
            }
        }
    }
}


@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun GalleryIconAndStrokes() {
    val colors = AyanTheme.colors
    val stroke = colors.palette.primary09
    val spacing = AyanTheme.spacing
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(spacing.spaceLarge),
        verticalArrangement = Arrangement.spacedBy(spacing.spaceMedium),
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.size(56.dp), contentAlignment = Alignment.Center) {
                Image(
                    painter = painterResource(R.drawable.sample_chevron_end),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    colorFilter = ColorFilter.tint(colors.palette.neutral10),
                )
            }
            GalleryLabel(stringResource(R.string.gallery_dp, 24))
        }
        for (width in listOf(1, 2)) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    Modifier.size(56.dp).border(width.dp, stroke, RoundedCornerShape(AyanTheme.radius.radiusMedium)),
                )
                GalleryLabel(stringResource(R.string.gallery_dp, width))
            }
        }
    }
}
