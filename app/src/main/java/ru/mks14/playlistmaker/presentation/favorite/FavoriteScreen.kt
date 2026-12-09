package ru.mks14.playlistmaker.presentation.favorite

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.viewmodel.koinViewModel
import ru.mks14.playlistmaker.R
import ru.mks14.playlistmaker.domain.model.Track
import ru.mks14.playlistmaker.ui.components.InformerState
import ru.mks14.playlistmaker.ui.components.TrackListItem
import ru.mks14.playlistmaker.ui.theme.PlaylistTheme

private fun FavoriteEvent.RemoveFromFavorite.toUIMsg(context: Context) = context.getString(R.string.remove_from_favorites, this.trackName)

@Composable
fun FavoriteScreen(
    onBack: () -> Unit,
    onTrackClick: (Track) -> Unit) {
    val viewModel: FavoriteViewModel = koinViewModel()
    val state by viewModel.tracks.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.event.collect {
            event ->
            when (event) {
                is FavoriteEvent.RemoveFromFavorite -> {
                    Toast.makeText(context, event.toUIMsg(context), Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    when (val currentState = state) {
        FavoriteState.Error -> {}
        FavoriteState.Loading -> {
            Surface(modifier = Modifier.fillMaxSize()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
        }

        is FavoriteState.Success -> {
            FavoriteContent(
                onBack = onBack,
                tracks = currentState.tracks,
                onTrackClick = onTrackClick,
                onLongTrackClick = viewModel::removeFromFavorite
            )
        }
    }
}

@Composable
private fun FavoriteContent(
    tracks: List<Track>,
    onBack: () -> Unit,
    onTrackClick: (Track) -> Unit,
    onLongTrackClick: (Track) -> Unit
) {

    Scaffold(
        topBar = {
            TopBar(onBack = onBack)
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            if (tracks.isEmpty()) {
                InformerState(
                    emoji = painterResource(R.drawable.ic_emoji_mask),
                    titleText = stringResource(R.string.media_is_empty)
                )
            } else {
                LazyColumn {
                    items(tracks, key = { it.id }) {
                        TrackListItem(track = it, onTrackClick = onTrackClick, onLongTrackClick = onLongTrackClick,
                            modifier = Modifier.padding(horizontal = 14.dp))
                    }
                }
            }
        }
    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TopBar(onBack: () -> Unit) {
    TopAppBar(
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
        },
        title = {
        Text(
            stringResource(R.string.favorite), style = MaterialTheme.typography.titleLarge
        )
    })
}

@Composable
@Preview(showBackground = true)
private fun FavoritePreview() {
    val tracks = buildList {
        repeat(10) {
            add(Track(it.toLong(), "Track #$it", "Artist", "1:00", null, null, true))
        }
    }

    PlaylistTheme(isSystemInDarkTheme()) {
        FavoriteContent(tracks, {}, {}) {}
    }
}

