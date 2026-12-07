package ru.mks14.playlistmaker.presentation.settings

import android.content.ActivityNotFoundException
import android.content.Intent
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
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat.getString
import androidx.core.net.toUri
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ru.mks14.playlistmaker.R
import ru.mks14.playlistmaker.ui.components.PlaylistSwitch
import ru.mks14.playlistmaker.ui.theme.PlaylistTheme

@Composable
fun SettingsScreen(
    appSettingsViewModel: AppSettingsViewModel,
    onBack: () -> Unit = {},
) {

    val isDarkMode by appSettingsViewModel.isDarkMode.collectAsStateWithLifecycle()

    val context = LocalContext.current
    val onShare = {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, getString(context, R.string.share_data))
        }
        context.startActivity(Intent.createChooser(intent, getString(context,R.string.share)))
    }
    val onSupport: () -> Unit = {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = "mailto:".toUri()

            val emailAddress = getString(context, R.string.my_email)
            putExtra(Intent.EXTRA_EMAIL, arrayOf(emailAddress))

            putExtra(Intent.EXTRA_SUBJECT, getString(context, R.string.email_subject))
            putExtra(Intent.EXTRA_TEXT, getString(context, R.string.email_text))


        }

        intent.resolveActivity(context.packageManager)?.let {
            context.startActivity(intent)
        }
    }
    val onMoveToUserAgree = {
        val intent =
            Intent(Intent.ACTION_VIEW, getString(context, R.string.user_url).toUri())
        try {
            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {

        }
    }



    SettingsContent(
        isDarkMode, appSettingsViewModel::switchDarkMode,
        onBack, onShare, onSupport, onMoveToUserAgree
    )
}

@Composable
private fun SettingsContent(
    isDarkMode: Boolean, darkModeSwitch: (Boolean) -> Unit,
    onBack: () -> Unit = {},
    onShare: () -> Unit = {},
    onSupport: () -> Unit = {},
    onMoveToUserAgree: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            SettingsTopBar(onBack)
        }
    ) { innerPadding ->
        Column(Modifier.padding(top = innerPadding.calculateTopPadding())) {
            MenuItem({
                darkModeSwitch(!isDarkMode)
            }, {
                PlaylistSwitch(isDarkMode)
            }, stringResource(R.string.dark_mode))
            MenuItemWithIcon(
                onShare,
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
private fun SettingsTopBar(onBack: () -> Unit) {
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

class SettingsDarkModeParams : PreviewParameterProvider<Boolean> {
    override val values = sequenceOf(false, true)
}

@Preview(showSystemUi = true)
@Composable
private fun SettingsScreenPreview(@PreviewParameter(SettingsDarkModeParams::class) isDark: Boolean) {
    PlaylistTheme(isDark) {
        SettingsContent(isDark, {})
    }
}

@Composable
private fun MenuItemWithIcon(callback: () -> Unit, text: String, icon: Painter) {
    MenuItem(callback, {
        Icon(
            painter = icon, contentDescription = null,
            tint = MaterialTheme.colorScheme.secondary
        )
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