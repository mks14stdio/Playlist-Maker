package ru.mks14.playlistmaker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import ru.mks14.playlistmaker.ui.screen.SearchScreen
import ru.mks14.playlistmaker.ui.theme.PlaylistTheme


class SearchActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            PlaylistTheme {
                SearchScreen({
                    finish()
                })
            }
        }
    }

}