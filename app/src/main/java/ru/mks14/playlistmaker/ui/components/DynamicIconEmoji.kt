package ru.mks14.playlistmaker.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.mks14.playlistmaker.R


@Composable
fun DynamicNoteEmoji(
    emoji: Painter,
    noteColor: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(120.dp)
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_note),
            contentDescription = null,
            tint = noteColor,
            modifier = Modifier.fillMaxSize()
        )
        Image(
            painter = emoji,
            contentDescription = null,
            modifier = Modifier.fillMaxSize()
        )
        Icon(
            painter = painterResource(id = R.drawable.ic_note_part_two),
            contentDescription = null,
            tint = noteColor,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Preview
@Composable
private fun DynamicNoteEmojiPreview() {
    DynamicNoteEmoji(
        emoji = painterResource(R.drawable.ic_emoji_mask),
        noteColor = Color.White,
    )
}