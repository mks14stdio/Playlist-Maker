package ru.mks14.playlistmaker

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.mks14.playlistmaker.ui.theme.PlaylistmakerandroidsovadenisTheme
import ru.mks14.playlistmaker.ui.theme.PrimaryColor

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )

        setContent {

            val buttonClicked: (String) -> Unit = { buttonName ->
                Toast.makeText(this, "Нажата кнопка \"${buttonName}\"", Toast.LENGTH_SHORT).show()
            }

            PlaylistmakerandroidsovadenisTheme {
                MainMenuScreen(
                    {
                        val intent = Intent(this, SearchActivity::class.java)
                        startActivity(intent)
                    },
                    {
                        val intent = Intent(this, SearchActivity::class.java)
                        startActivity(intent)
                    },
                    { buttonClicked(getString(R.string.playlist)) },
                    { buttonClicked(getString(R.string.favorite)) })
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainMenuScreen(
    onSearch: () -> Unit,
    onSettings: () -> Unit,
    onPlaylist: () -> Unit,
    onFavorite: () -> Unit,
) {
    Scaffold(
        topBar = {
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
                    .padding(horizontal = 8.dp)
            ) {
                MenuItem(
                    painterResource(R.drawable.ic_search),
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

@Preview(showBackground = true)
@Composable
fun MenuItemPreview() {
    MenuItem(
        icon = painterResource(R.drawable.ic_search),
        label = stringResource(R.string.search),
    ) {}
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
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 20.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.onBackground)
            Text(
                label,
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.titleLarge
            )
        }
        Icon(
            painterResource(R.drawable.ic_chevron_right),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.secondary
        )
    }
}