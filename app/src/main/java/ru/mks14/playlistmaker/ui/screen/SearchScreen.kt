package ru.mks14.playlistmaker.ui.screen

import android.app.Activity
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
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.mks14.playlistmaker.R
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import ru.mks14.playlistmaker.domain.model.Track
import ru.mks14.playlistmaker.presentation.SearchState
import ru.mks14.playlistmaker.presentation.SearchViewModel
import ru.mks14.playlistmaker.ui.theme.AppTheme
import ru.mks14.playlistmaker.ui.theme.PlaylistTheme

@Composable
fun SearchScreen(searchViewModel: SearchViewModel,
                 onDetailScreen: (Track) -> Unit,
                 onBack: () -> Unit) {
    var textFieldValue by remember {
        mutableStateOf("")
    }

    val screenState by searchViewModel.searchScreenState.collectAsState()

    Scaffold(
        topBar = {
            SearchScreenTopBar(onBack)
        }
    ) { iPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(iPadding)
                .padding(horizontal = 16.dp)
        ) {
            Column {
                SearchTextField(textFieldValue, { text -> textFieldValue = text}, {
                    textFieldValue = ""
                    searchViewModel.clearSearch()
                }) {
                    searchViewModel.searchTracks(textFieldValue)
                }
                SearchResults(
                    screenState = screenState,
                    modifier = Modifier.padding(top = 16.dp),
                    onTrackClick = onDetailScreen
                )
            }
        }

    }

}


@Composable
private fun SearchTextField(
    query: String = "",
    onValueChange: (String) -> Unit,
    onClear: () -> Unit,
    onSearch: () -> Unit
) {
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .heightIn(min = 36.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(AppTheme.colorScheme.searchBackground),
        verticalArrangement = Arrangement.Center
    ) {
        BasicTextField(
            cursorBrush = SolidColor(Color.Blue),
            modifier = Modifier.fillMaxWidth(),
            value = query,
            textStyle = MaterialTheme.typography.bodyLarge,
            singleLine = true,
            onValueChange = onValueChange,
            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Search
            ),
            decorationBox = { innerTextField ->
                Row(
                    Modifier.padding(start = 13.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        modifier = Modifier.size(14.dp)
                            .clickable(
                                indication = null,
                                interactionSource = null,
                                onClick = {
                                    onSearch()
                                    focusManager.clearFocus()
                                }
                            ),
                        painter = painterResource(R.drawable.ic_search),
                        tint = AppTheme.colorScheme.onSearch,
                        contentDescription = null
                    )
                    Spacer(Modifier.width(8.dp))
                    Box(
                        modifier = Modifier.weight(1.0f),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        if (query.isEmpty()) {
                            Text(
                                stringResource(R.string.search),
                                style = MaterialTheme.typography.bodyLarge,
                                color = AppTheme.colorScheme.onSearch
                            )
                        }
                        innerTextField()
                    }
                    if (!query.isEmpty()) {
                        Box(
                            Modifier
                                .size(width = 40.dp, height = 36.dp)
                                .clip(CircleShape)
                                .clickable(
                                    interactionSource = null,
                                    indication = null,
                                    onClick = {
                                        onValueChange("")
                                    }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                modifier = Modifier
                                    .size(12.dp, 12.dp),
                                painter = painterResource(R.drawable.ic_clear),
                                tint = AppTheme.colorScheme.onSearch,
                                contentDescription = null
                            )
                        }
                    }
                }
            },
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SearchScreenTopBar(onBack: () -> Unit) {
    TopAppBar(
        title = {
            Text(
                stringResource(R.string.search),
                style = MaterialTheme.typography.titleLarge
            )
        },
        navigationIcon = {
            Box(
                Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .clickable(onClick = onBack),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painterResource(R.drawable.ic_chevron_left),
                    modifier = Modifier
                        .size(16.dp),
                    contentDescription = null
                )
            }
        }
    )
}


@Composable
private fun SearchResults(
    screenState: SearchState,
    modifier: Modifier,
    onTrackClick: (Track) -> Unit
) {
    when (screenState) {
        is SearchState.Initial -> {
            // Ничего не показываем в начальном состоянии
        }

        is SearchState.Searching -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is SearchState.Success -> {
            val tracks = screenState.foundList
            if (tracks.isEmpty()) {
                InformerState(stringResource(R.string.no_tracks_found))
            } else {
                LazyColumn(modifier = modifier, verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    items(tracks.size) { index ->
                        TrackListItem(
                            track = tracks[index],
                            onClick = { onTrackClick(tracks[index]) }
                        )
                    }
                }
            }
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
    titleText: String,
    subtitleText: String? = null,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = titleText,
            fontSize = 18.sp,
            color = Color.Black,
            textAlign = TextAlign.Center
        )

        subtitleText?.let {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = it,
                fontSize = 14.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center
            )
        }
    }
}


@Composable
private fun TrackListItem(
    track: Track,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        // Иконка трека (заглушка)
        Icon(
            painter = painterResource(id = android.R.drawable.ic_menu_gallery),
            contentDescription = "Track icon",
            modifier = Modifier.size(100.dp),
            tint = Color.LightGray
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column(
            modifier = Modifier
                .weight(1f),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                track.trackName,
                fontSize = 16.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = track.artistName,
                    fontSize = 11.sp,
                    color = Color.Gray,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = "•",
                    fontSize = 16.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
                Text(
                    track.trackTime,
                    fontSize = 11.sp,
                    color = Color.Gray,
                    maxLines = 1,
                )
            }
        }
        Spacer(
            modifier = Modifier
                .padding(4.dp)
        )
        Icon(
            modifier = Modifier
                .size(24.dp)
                .padding(4.dp),
            painter = painterResource(R.drawable.ic_chevron_right),
            contentDescription = stringResource(R.string.arrow_forward),
            tint = Color.Gray,
        )
    }
}