package ru.mks14.playlistmaker.presentation.playlist

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf
import ru.mks14.playlistmaker.R
import ru.mks14.playlistmaker.domain.model.Playlist
import ru.mks14.playlistmaker.domain.model.Track
import ru.mks14.playlistmaker.ui.components.TrackListItem
import ru.mks14.playlistmaker.ui.theme.PlaylistTheme

@Composable
fun PlaylistDetailScreen(
    playlistId: Long, onBack: () -> Unit = {}, onTrackClick: (Track) -> Unit = {}
) {
    val viewModel: PlaylistDetailViewModel = koinViewModel(
        parameters = { parametersOf(playlistId) })
    val state by viewModel.playlist.collectAsStateWithLifecycle()
    val currentTrackOnDelete by viewModel.currentTrack.collectAsStateWithLifecycle(null)

    currentTrackOnDelete?.let {
        AlertDialog(title = {
            Text(stringResource(R.string.dialog_delete_track_title))
        }, text = {
            Text(text = stringResource(R.string.dialog_delete_track_message, it.trackName))
        }, onDismissRequest = viewModel::onDismissDeleteDialog, confirmButton = {
            TextButton(
                onClick = viewModel::onConfirmDeleteTrack
            ) {
                Text(stringResource(R.string.dialog_delete_track_confirm))
            }
        }, dismissButton = {
            TextButton(
                onClick = viewModel::onDismissDeleteDialog
            ) {
                Text(stringResource(R.string.dialog_delete_track_cancel))
            }
        })

    }

    when (val currentState = state) {
        DetailScreenState.Loading -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        DetailScreenState.NotFound -> {
            Box(
                modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
            ) {
                Text(stringResource(R.string.not_found))
            }
        }

        is DetailScreenState.Success -> {
            PlaylistDetailContent(
                playlist = currentState.playlist,
                onBack = onBack,
                onTrackClick = onTrackClick,
                onTrackLongClick = viewModel::onDeleteTrackClick
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaylistDetailContent(
    playlist: Playlist,
    onBack: () -> Unit = {},
    onTrackClick: (Track) -> Unit = {},
    onTrackLongClick: (Track) -> Unit = {},
) {
    val totalMinutes = calculateTotalMinutes(playlist.tracks)

    Scaffold(
        topBar = {
            TopAppBar(title = {}, navigationIcon = {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onBack),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painterResource(R.drawable.ic_chevron_left),
                        contentDescription = stringResource(R.string.back)
                    )
                }
            })
        }) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {

                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color.White)
                    ) {
                        AsyncImage(
                            model = playlist.coverImageUri,
                            placeholder = painterResource(R.drawable.ic_music),
                            error = painterResource(R.drawable.ic_music),
                            contentDescription = playlist.name,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }
                    Spacer(modifier = Modifier.height(24.dp))
                }

                item {
                    Text(
                        text = playlist.name,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    if (playlist.description.isNotBlank()) {
                        Text(
                            text = playlist.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                    Text(
                        text = stringResource(
                            R.string.playlist_track_info,
                            totalMinutes,
                            playlist.tracks.size
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = {}) {
                            Icon(
                                imageVector = Icons.Default.MoreVert, contentDescription = stringResource(
                                    R.string.menu
                                )
                            )
                        }
                    }
                }

                items(playlist.tracks) { track ->
                    TrackListItem(
                        track = track,
                        onTrackClick = { onTrackClick(track) },
                        onLongTrackClick = onTrackLongClick
                    )
                }
            }
        }
    }
}

//@Composable
//private fun PlaylistTrackItem(
//    track: Track,
//    onClick: () -> Unit
//) {
//    Row(
//        modifier = Modifier
//            .fillMaxWidth()
//            .clickable(onClick = onClick)
//            .padding(vertical = 8.dp),
//        verticalAlignment = Alignment.CenterVertically,
//        horizontalArrangement = Arrangement.spacedBy(12.dp)
//    ) {
//        AsyncImage(
//            model = track.image ?: track.highImage,
//            placeholder = painterResource(R.drawable.ic_music),
//            error = painterResource(R.drawable.ic_music),
//            contentDescription = null,
//            modifier = Modifier
//                .size(48.dp)
//                .background(Color.White)
//                .clip(RoundedCornerShape(8.dp)),
//            contentScale = ContentScale.Crop
//        )
//        Column(
//            modifier = Modifier.weight(1f),
//            verticalArrangement = Arrangement.Center
//        ) {
//            Text(
//                text = track.trackName,
//                style = MaterialTheme.typography.bodyLarge,
//                maxLines = 1,
//                fontWeight = FontWeight.Medium
//            )
//            Spacer(modifier = Modifier.height(2.dp))
//            Text(
//                text = "${track.artistName} • ${track.trackTime}",
//                style = MaterialTheme.typography.bodySmall,
//                color = MaterialTheme.colorScheme.secondary,
//                maxLines = 1
//            )
//        }
//        Icon(
//            painter = painterResource(R.drawable.ic_chevron_right),
//            contentDescription = null,
//            tint = MaterialTheme.colorScheme.secondary
//        )
//    }
//}

private fun calculateTotalMinutes(tracks: List<Track>): Int {
    val totalSeconds = tracks.sumOf { track ->
        val parts = track.trackTime.split(":")
        if (parts.size == 2) {
            val min = parts[0].toIntOrNull() ?: 0
            val sec = parts[1].toIntOrNull() ?: 0
            min * 60 + sec
        } else {
            0
        }
    }
    return totalSeconds / 60
}

@Preview(showSystemUi = true)
@Composable
private fun PlaylistDetailPreview() {
    val playlist = Playlist(
        id = 1,
        name = "Best songs 2021",
        description = "2022",
        coverImageUri = null,
        tracks = buildList {
            repeat(10) {
                add(
                    Track(
                        id = it.toLong(),
                        trackName = "Yesterday (Remastered 2009)",
                        artistName = "The Beatles",
                        trackTime = "02:55",
                        image = null,
                        highImage = null,
                        favorite = false
                    )
                )
            }
        })

    PlaylistTheme(darkTheme = false) {
        PlaylistDetailContent(playlist = playlist)
    }
}