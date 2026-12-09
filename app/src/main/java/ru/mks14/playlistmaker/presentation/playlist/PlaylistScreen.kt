package ru.mks14.playlistmaker.presentation.playlist

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import org.koin.compose.viewmodel.koinViewModel
import ru.mks14.playlistmaker.R
import ru.mks14.playlistmaker.domain.model.Playlist
import ru.mks14.playlistmaker.domain.model.Track
import ru.mks14.playlistmaker.ui.components.InformerState
import ru.mks14.playlistmaker.ui.theme.PlaylistTheme


@Composable
fun PlaylistScreen(
    onBack: () -> Unit = {},
    onNewPlaylist: () -> Unit = {},
    onPlaylistClick: (Playlist) -> Unit = {}
) {
    val playlistsViewModel: PlaylistsViewModel = koinViewModel()
    val state by playlistsViewModel.playlists.collectAsStateWithLifecycle()

    when (val currentState = state) {
        PlaylistScreenState.Loading -> {
            Box(modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
        is PlaylistScreenState.Success -> {
            PlaylistContent(
                playlists = currentState.playlists,
                onBack = onBack,
                onNewPlaylist = onNewPlaylist,
                onPlaylistClick = onPlaylistClick
            )
        }

        PlaylistScreenState.Fail -> {
            Box(modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background), contentAlignment = Alignment.Center) {
                InformerState(stringResource(R.string.unknown_error), painterResource(R.drawable.ic_emoji_mask))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaylistContent(
    playlists: List<Playlist>,
    onBack: () -> Unit = {},
    onNewPlaylist: () -> Unit = {},
    onPlaylistClick: (Playlist) -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        stringResource(R.string.playlist),
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                navigationIcon = {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .clickable(onClick = onBack),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painterResource(R.drawable.ic_chevron_left),
                            contentDescription = null
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNewPlaylist,
                shape = CircleShape,
                containerColor = Color.LightGray,
                contentColor = Color.Black
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = stringResource(R.string.new_playlist)
                )
            }
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                items(playlists) { playlist ->
                    PlaylistListItem(
                        playlist = playlist,
                        onClick = { onPlaylistClick(playlist) }
                    )
                }
            }
        }
    }
}

@Composable
fun PlaylistListItem(
    playlist: Playlist,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(modifier = Modifier
            .size(60.dp)
            .clip(RoundedCornerShape(8.dp))) {
            if (playlist.coverImageUri != null) {
                AsyncImage(
                    model = playlist.coverImageUri,
                    placeholder = painterResource(R.drawable.ic_music),
                    error =  painterResource(R.drawable.ic_music),
                    contentDescription = stringResource(R.string.playlist_cover),
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.White),
                    contentScale = ContentScale.Crop
                )
            } else {
                Image(
                    painter = painterResource(id = R.drawable.ic_music),
                    contentDescription = stringResource(R.string.playlist_cover),
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.White),
                    contentScale = ContentScale.Crop
                )
            }
        }
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = playlist.name,
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = stringResource(R.string.tracks_count, playlist.tracks.size),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.secondary
            )
        }
    }
}


@Preview(showSystemUi = true)
@Composable
fun PlaylistPreview() {
    val samplePlaylists = listOf(
        Playlist(
            id = 1,
            name = "Best songs 2021",
            description = "My favorite songs",
            tracks = List(98) { Track(it.toLong(), "Track $it", "Artist $it", "3:00", null,null, false) }
        ),
        Playlist(
            id = 2,
            name = "Summer Party",
            description = "Summer vibes",
            tracks = List(157) { Track(it.toLong(), "Track $it", "Artist $it", "3:00", null, null, false) }
        ),
        Playlist(
            id = 3,
            name = "Morning",
            description = "Wake up",
            tracks = List(32) { Track(it.toLong(), "Track $it", "Artist $it", "3:00", null, null, false) }
        )
    )

    PlaylistTheme(false) {
        PlaylistContent(playlists = samplePlaylists)
    }
}
