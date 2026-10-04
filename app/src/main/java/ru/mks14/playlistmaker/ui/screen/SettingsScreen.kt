package ru.mks14.playlistmaker.ui.screen

import android.app.Activity
import android.content.Intent
import android.graphics.drawable.Icon
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import ru.mks14.playlistmaker.R
import ru.mks14.playlistmaker.ui.components.PlaylistSwitch
import ru.mks14.playlistmaker.ui.theme.AppTheme
import ru.mks14.playlistmaker.ui.theme.PlaylistTheme

@Composable
fun SettingsScreen(onBack: () -> Unit = {},
                   onShare: () -> Unit = {},
                   onSupport: () -> Unit = {},
                   onMoveToUserAgree: () -> Unit = {}) {

    val appSettings = AppTheme.appSettings

    Scaffold(
        topBar = {
            SettingsTopBar(onBack)
        }
    ) { innerPadding ->
        Column(Modifier.padding(top = innerPadding.calculateTopPadding())) {
            MenuItem({
                appSettings.switchDarkMode()
            }, {
                PlaylistSwitch(appSettings.isDark)
            }, stringResource(R.string.dark_mode))
            MenuItemWithIcon(onShare,
                stringResource(R.string.share_this_app),
                painterResource(R.drawable.ic_share)
            )
            MenuItemWithIcon(
                onSupport,
                stringResource(R.string.app_support),
                painterResource(R.drawable.ic_support)
            )
            MenuItemWithIcon(
                onMoveToUserAgree,
                stringResource(R.string.user_agreement),
                painterResource(R.drawable.ic_chevron_right)
            )
        }

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsTopBar(onBack: () -> Unit) {
    TopAppBar(
        title = {
            Text(
                stringResource(R.string.settings),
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
        })
}

@Preview(showSystemUi = true)
@Composable
fun SettingsScreenPreview() {
    PlaylistTheme(false) {
        SettingsScreen()
    }
}

@Composable
fun MenuItemWithIcon(callback: () -> Unit, text: String, icon: Painter) {
    MenuItem(callback, {
        Icon(painter = icon, contentDescription = null,
            tint = MaterialTheme.colorScheme.secondary)
    }, text)
}

@Composable
fun MenuItem(callback: () -> Unit, content: @Composable RowScope.() -> Unit, text: String) {
    Row(
        Modifier
            .heightIn(min = 61.dp)
            .clickable(onClick = callback)
            .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(Modifier.weight(1.0f))
        content()
    }

}