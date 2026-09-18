package ru.mks14.playlistmaker.ui.theme

import androidx.compose.ui.res.fontResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import ru.mks14.playlistmaker.R

val YSTextFont = FontFamily(
    Font(R.font.ystext_bold, FontWeight.Bold),
    Font(R.font.ystext_light, FontWeight.Light),
    Font(R.font.ystext_medium, FontWeight.Medium),
    Font(R.font.ystext_regular, FontWeight.Normal),

    Font(R.font.ystext_bolditalic, FontWeight.Bold, FontStyle.Italic),
    Font(R.font.ystext_lightitalic, FontWeight.Light, FontStyle.Italic),
    Font(R.font.ystext_mediumitalic, FontWeight.Medium, FontStyle.Italic),
    Font(R.font.ystext_regularitalic, FontWeight.Normal, FontStyle.Italic),
)