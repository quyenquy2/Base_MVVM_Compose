package com.tapbi.spark.basejetpackcompose.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.tapbi.spark.basejetpackcompose.R

@Immutable
class TypographyApp internal constructor(
    val titlePage: TextStyle,
    val titleSection: TextStyle,
) {
    constructor (
        defaultFontFamily: FontFamily = DEFAULT_FONT_FAMILY,
        titlePage: TextStyle =
            TextStyle(
                fontWeight = FontWeight.Normal,
                fontSize = 18.sp,
                lineHeight = 26.sp,
            ),
        titleSection: TextStyle =
            TextStyle(
                fontWeight = FontWeight.Normal,
                fontSize = 14.sp,
                lineHeight = 18.sp,
            )
    ) : this(
        titlePage = titlePage.withDefaultFontFamily(defaultFontFamily),
        titleSection = titleSection.withDefaultFontFamily(defaultFontFamily),
    )

    val materialTypography = Typography()

    companion object {
        // Add more fonts to the family when it needs
        private val DEFAULT_FONT_FAMILY =
            FontFamily(
                Font(R.font.sf_pro_display_regular, FontWeight.Normal),
                Font(R.font.sf_pro_display_medium, FontWeight.Medium),
                Font(R.font.sf_pro_display_semi_bold, FontWeight.SemiBold),
                Font(R.font.sf_pro_display_bold, FontWeight.Bold),
            )
    }
}

private fun TextStyle.withDefaultFontFamily(default: FontFamily): TextStyle {
    return if (fontFamily != null) this else copy(fontFamily = default)
}
