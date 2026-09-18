package ru.mks14.playlistmaker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.mks14.playlistmaker.ui.theme.PlaylistmakerandroidsovadenisTheme
import ru.mks14.playlistmaker.ui.theme.YSTextFont

@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )
        setContent {
            PlaylistmakerandroidsovadenisTheme {
                MainMenuScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainMenuScreen(
) {
    Scaffold(
        topBar = { TopAppBar(
            title = {
                Text(stringResource(R.string.app_name),
                    fontWeight = FontWeight.W500,
                    fontFamily = YSTextFont,
                    fontSize = 22.sp,
                )
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color(0xFF3772E7),
                titleContentColor = Color.White
            )
        )
        },
        containerColor = Color(0xFF3772E7)
    ) { padding ->
        Box(modifier = Modifier
            .padding(top = padding.calculateTopPadding())
            .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
            .background(Color.White)
            .fillMaxSize()) {
            Column(
                modifier = Modifier
                    .padding(top = 8.dp)
                    .padding(horizontal = 8.dp)
            ) {
                MenuItem(
                    painterResource(R.drawable.ic_search),
                    stringResource(R.string.search)
                ) { }
                MenuItem(
                    painterResource(R.drawable.ic_library),
                    stringResource(R.string.playlist)
                ) { }
                MenuItem(
                    painterResource(R.drawable.ic_favorite),
                    stringResource(R.string.favorite)
                ) { }
                MenuItem(
                    painterResource(R.drawable.ic_settings),
                    stringResource(R.string.settings)
                ) { }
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
    Box(modifier = Modifier.fillMaxWidth()
        .height(66.dp)
        .clip(RoundedCornerShape(32.dp))
        .clickable(onClick = onClick)
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(icon, contentDescription = null)
                Text(label,
                    fontWeight = FontWeight.W500,
                    fontSize = 22.sp,
                    fontFamily = YSTextFont)
            }
            Icon(
                painterResource(R.drawable.ic_chevron_right),
                contentDescription = null,
                tint = Color(0xFFAEAFB4)
            )
        }
    }
}