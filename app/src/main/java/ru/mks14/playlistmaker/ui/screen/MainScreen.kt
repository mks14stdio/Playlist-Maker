package ru.mks14.playlistmaker.ui.screen

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import ru.mks14.playlistmaker.R
import ru.mks14.playlistmaker.ui.theme.PlaylistTheme
import ru.mks14.playlistmaker.ui.theme.PrimaryColor


@Composable
fun MainMenuScreen(
    onSearch: () -> Unit,
    onSettings: () -> Unit,
    onPlaylist: () -> Unit,
    onFavorite: () -> Unit,
) {
    Scaffold(
        topBar = {
            MainTopBar()
        },
        containerColor = Color(0xFF3772E7)
    ) { padding ->
        Surface(
            modifier = Modifier
                .padding(top = padding.calculateTopPadding())
                .padding(top = 14.dp)
                .fillMaxSize()
                .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                .background(MaterialTheme.colorScheme.background)
        ) {
            Column(
                modifier = Modifier
                    .padding(top = 8.dp)
                    .padding(horizontal = 8.dp),
            ) {
                MenuItem(
                    painterResource(R.drawable.ic_big_search),
                    stringResource(R.string.search),
                    onClick = onSearch
                )
                MenuItem(
                    painterResource(R.drawable.ic_library),
                    stringResource(R.string.playlist),
                    onClick = onPlaylist
                )
                MenuItem(
                    painterResource(R.drawable.ic_favorite),
                    stringResource(R.string.favorite),
                    onClick = onFavorite
                )
                MenuItem(
                    painterResource(R.drawable.ic_settings),
                    stringResource(R.string.settings),
                    onClick = onSettings
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainTopBar() {
    TopAppBar(
        title = {
            Text(
                stringResource(R.string.app_name),
                style = MaterialTheme.typography.titleLarge
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = PrimaryColor,
            titleContentColor = Color.White
        )
    )
}


@Preview(showBackground = true)
@Composable
fun MenuItemPreview() {
    PlaylistTheme(false) {
        MenuItem(
            icon = painterResource(R.drawable.ic_big_search),
            label = stringResource(R.string.search),
        ) {}
    }
}

@Composable
fun MenuItem(
    icon: Painter,
    label: String,
    onClick: () -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 66.dp)
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 18.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.onBackground)
            Text(
                label,
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center
            )
        }
        Icon(
            painterResource(R.drawable.ic_chevron_right),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.secondary
        )
    }
}