package ru.mks14.playlistmaker.ui.theme


import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import ru.mks14.playlistmaker.R


@OptIn(ExperimentalTextApi::class)
val YSTextFont = FontFamily(
    Font(
        resId = R.font.ystext_upright_weight_vf,
        weight = FontWeight.Normal,
        style = FontStyle.Normal,
        variationSettings = FontVariation.Settings(
            FontVariation.weight(FontWeight.Normal.weight)
        )
    ),

    Font(
        resId = R.font.ystext_italic_weight_vf,
        weight = FontWeight.Normal,
        style = FontStyle.Italic,
        variationSettings = FontVariation.Settings(
            FontVariation.weight(FontWeight.Normal.weight)
        )
    )
)

/*
val YSTextFont = FontFamily(
    Font(R.font.ystext_upright_weight_vf, FontWeight.W500),
    Font(R.font.ystext_bold, FontWeight.Bold, style = FontStyle.Normal),
    Font(R.font.ystext_light, FontWeight.Light, style = FontStyle.Normal),
    Font(R.font.ystext_medium, FontWeight.Medium, style = FontStyle.Normal),
    Font(R.font.ystext_regular, FontWeight.Normal, style = FontStyle.Normal),

    Font(R.font.ystext_bolditalic, FontWeight.Bold, FontStyle.Italic),
    Font(R.font.ystext_lightitalic, FontWeight.Light, FontStyle.Italic),
    Font(R.font.ystext_mediumitalic, FontWeight.Medium, FontStyle.Italic),
    Font(R.font.ystext_regularitalic, FontWeight.Normal, FontStyle.Italic),
)
*/
