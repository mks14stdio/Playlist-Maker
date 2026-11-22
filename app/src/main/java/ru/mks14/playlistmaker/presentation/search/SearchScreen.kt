package ru.mks14.playlistmaker.presentation.search

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import ru.mks14.playlistmaker.R
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.viewmodel.koinViewModel
import ru.mks14.playlistmaker.domain.model.Track
import ru.mks14.playlistmaker.ui.components.SearchTextField
import ru.mks14.playlistmaker.ui.theme.AppTheme
import ru.mks14.playlistmaker.ui.theme.PlaylistTheme

fun SearchState.EmptyResult.toUIError(context: Context) = context.getString(R.string.search_error_message, query)

@Composable
fun SearchScreen(
    onDetailScreen: (Track) -> Unit, onBack: () -> Unit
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


    SearchContent(query, history, screenState,{ text -> searchViewModel.updateQuery(text) }, {
        searchViewModel.clearSearch()
    }, onSearch = {}, onDetailScreen, onBack)
}

@Composable
private fun SearchContent(
    query: String,
    history: List<String>,
    state: SearchState,
    onQueryValueChange: (String) -> Unit,
    onClear: () -> Unit,
    onSearch: () -> Unit,
    onDetailScreen: (Track) -> Unit,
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
            Box() {

                Column {
                    Spacer(Modifier.height(36.dp + 16.dp))
                    SearchResults(
                        screenState = state,
                        onTrackClick = onDetailScreen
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
    screenState: SearchState, modifier: Modifier = Modifier, onTrackClick: (Track) -> Unit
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
            if (tracks.isEmpty()) {
                InformerState(stringResource(R.string.no_tracks_found))
            } else {
                LazyColumn {
                    items(tracks, key = { it.id }) { track ->
                        TrackListItem(
                            track = track, onTrackClick = { onTrackClick(track) })
                    }
                }
            }
        }
        is SearchState.EmptyResult -> {
            InformerState(
                titleText = screenState.toUIError(LocalContext.current),
            )
        }

        is SearchState.Fail -> {
            InformerState(
                titleText = screenState.error,
                subtitleText = stringResource(R.string.check_connection)
            )
        }
    }
}


@Composable
private fun InformerState(
    titleText: String, modifier: Modifier = Modifier, subtitleText: String? = null,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = titleText, fontSize = 18.sp, color = Color.Black, textAlign = TextAlign.Center
        )

        subtitleText?.let {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = it, fontSize = 14.sp, color = Color.Gray, textAlign = TextAlign.Center
            )
        }
    }
}


@Composable
fun TrackListItem(track: Track, onTrackClick: (Track) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = {
                onTrackClick(track)
            })
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_music),
            contentDescription = "Трек ${track.trackName}",
            modifier = Modifier.size(45.dp).clip(RoundedCornerShape( 2.dp))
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

class SettingsDarkModeParams : PreviewParameterProvider<Boolean> {
    override val values = sequenceOf(false, true)
}

private val tracks = buildList {
    for (i in 1..10) {
        add(Track(i.toLong(), "Track $i", "Artist $i", "6:00", "", false))
    }
}


@Preview(showSystemUi = true)
@Composable
private fun SearchScreenPreview(@PreviewParameter(SettingsDarkModeParams::class) isDark: Boolean) {
    PlaylistTheme(isDark) {
        SearchContent(
            "Query",  emptyList(), SearchState.Success(tracks), {},
            {}, {}, {}, {})
    }
}
