package ru.mks14.playlistmaker.presentation.search

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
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
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.viewmodel.koinViewModel
import ru.mks14.playlistmaker.R
import ru.mks14.playlistmaker.domain.model.Track
import ru.mks14.playlistmaker.ui.components.InformerState
import ru.mks14.playlistmaker.ui.components.SearchTextField
import ru.mks14.playlistmaker.ui.components.TrackListItem
import ru.mks14.playlistmaker.ui.theme.PlaylistTheme

@Composable
fun SearchScreen(
    onDetailScreen: (Long) -> Unit, onBack: () -> Unit
) {
    val searchViewModel: SearchViewModel = koinViewModel()

    val focusManager = LocalFocusManager.current

    val query by searchViewModel.query.collectAsStateWithLifecycle()
    val screenState by searchViewModel.searchScreenState.collectAsStateWithLifecycle()
    val history by searchViewModel.history.collectAsStateWithLifecycle()

    LaunchedEffect(screenState) {
        if (screenState is SearchState.Success) {
            focusManager.clearFocus()
        }
    }


    SearchContent(query, history, screenState, { text -> searchViewModel.updateQuery(text) }, {
        searchViewModel.clearSearch()
    }, onSearch = searchViewModel::search, onDetailScreen, onBack)
}

@Composable
private fun SearchContent(
    query: String,
    history: List<String>,
    state: SearchState,
    onQueryValueChange: (String) -> Unit,
    onClear: () -> Unit,
    onSearch: () -> Unit,
    onDetailScreen: (Long) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            SearchScreenTopBar(onBack)
        }) { iPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(iPadding)
        ) {
            Box {

                Column {
                    Spacer(Modifier.height(36.dp + 16.dp))
                    SearchResults(
                        screenState = state, onTrackClick = onDetailScreen,
                        onSearch = onSearch
                    )
                }
                SearchTextField(
                    query = query,
                    modifier = Modifier.padding(horizontal = 16.dp),
                    onValueChange = onQueryValueChange,
                    onClear = onClear,
                    onSearch = onSearch,
                    history = history,
                    onHistoryClick = { word ->
                        onQueryValueChange(word)
                        onSearch()
                    },
                )
            }
        }

    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SearchScreenTopBar(onBack: () -> Unit) {
    TopAppBar(title = {
        Text(
            stringResource(R.string.search), style = MaterialTheme.typography.titleLarge
        )
    }, navigationIcon = {
        Box(
            Modifier
                .size(48.dp)
                .clip(CircleShape)
                .clickable(onClick = onBack),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painterResource(R.drawable.ic_chevron_left),
                modifier = Modifier.size(16.dp),
                contentDescription = null
            )
        }
    })
}


@Composable
private fun SearchResults(
    screenState: SearchState, modifier: Modifier = Modifier, onSearch: () -> Unit, onTrackClick: (Long) -> Unit
) {
    when (screenState) {
        is SearchState.Initial -> {

        }

        is SearchState.Searching -> {
            Box(
                modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is SearchState.Success -> {
            val tracks = screenState.foundList
            LazyColumn {
                items(tracks, key = { it.id }) { track ->
                    TrackListItem(
                        track = track,
                        onTrackClick = { onTrackClick(track.id) },
                        modifier = Modifier.padding(horizontal = 14.dp)
                    )
                }

            }
        }

        is SearchState.EmptyResult -> {
            InformerState(
                emoji = painterResource(R.drawable.ic_emoji_mask),
                titleText = stringResource(R.string.no_tracks_found)
            ) {
                Button(onClick = onSearch) {
                    Text(stringResource(R.string.reload))
                }
            }

        }

        is SearchState.Fail -> {
            InformerState(
                emoji = painterResource(R.drawable.ic_wifi_mask),
                titleText = stringResource(R.string.сonnection_problems),
                subtitleText = stringResource(R.string.check_connection)
            ){
                Button(onClick = onSearch) {
                    Text(stringResource(R.string.reload))
                }
            }
        }
    }
}


class SettingsDarkModeParams : PreviewParameterProvider<Boolean> {
    override val values = sequenceOf(false, true)
}

private val tracks = buildList {
    for (i in 1..10) {
        add(Track(i.toLong(), "Track $i", "Artist $i", "6:00", null, null, false))
    }
}


@Preview(showSystemUi = true)
@Composable
private fun SearchScreenPreview(@PreviewParameter(SettingsDarkModeParams::class) isDark: Boolean) {
    PlaylistTheme(isDark) {
        SearchContent("Query", emptyList(), SearchState.Success(tracks), {}, {}, {}, {}, {})
    }
}


