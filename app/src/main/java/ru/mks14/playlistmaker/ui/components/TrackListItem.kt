package ru.mks14.playlistmaker.ui.components

import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import ru.mks14.playlistmaker.R
import ru.mks14.playlistmaker.domain.model.Track


@Composable
fun TrackListItem(track: Track,
                  onTrackClick: (Track) -> Unit,
                  modifier: Modifier = Modifier,
                  onLongTrackClick: (Track) -> Unit = {}) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .combinedClickable(onClick = {
                onTrackClick(track)
            }, onLongClick = { onLongTrackClick(track) })
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        AsyncImage(
            modifier = Modifier.size(45.dp),
            model = track.image,
            placeholder = painterResource(R.drawable.ic_music),
            contentDescription = "Track ${track.trackName}",
            error = painterResource(R.drawable.ic_music)
        )
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = track.trackName,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.bodyLarge
            )
            Row {
                Text(
                    text = track.artistName,
                    color = MaterialTheme.colorScheme.secondary,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text("●", style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.size(13.dp),
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.secondary)
                Text(
                    text = track.trackTime, color = MaterialTheme.colorScheme.secondary,
                    style = MaterialTheme.typography.bodySmall,
                )

            }

        }
        Icon(painterResource(R.drawable.ic_chevron_right),
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            tint = MaterialTheme.colorScheme.secondary)
    }
}