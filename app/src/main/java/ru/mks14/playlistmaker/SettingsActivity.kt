package ru.mks14.playlistmaker

import android.annotation.SuppressLint
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import ru.mks14.playlistmaker.ui.screen.SearchScreen
import ru.mks14.playlistmaker.ui.screen.SettingsScreen
import ru.mks14.playlistmaker.ui.theme.PlaylistTheme
import androidx.core.net.toUri

class SettingsActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlaylistTheme {
                SettingsScreen({
                    finish()
                },
                    {
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_TEXT, "Hello World")
                        }
                        startActivity(Intent.createChooser(intent, "Поделится"))
                    },
                    {
                        val intent = Intent(Intent.ACTION_SENDTO).apply {
                            data = "mailto:".toUri()

                            val emailAddress = getString(R.string.my_email)
                            putExtra(Intent.EXTRA_EMAIL, arrayOf(emailAddress))

                            putExtra(Intent.EXTRA_SUBJECT, getString(R.string.email_subject))
                            putExtra(Intent.EXTRA_TEXT, getString(R.string.email_text))
                        }
                        try {
                            startActivity(intent)
                        } catch (e: ActivityNotFoundException) {

                        }
                    },
                    {
                        val intent = Intent(Intent.ACTION_VIEW,  "https://yandex.ru/legal/practicum_offer/ru/".toUri())
                        try {
                            startActivity(intent)
                        } catch (e: ActivityNotFoundException) {

                        }
                    })
            }
        }
    }

}