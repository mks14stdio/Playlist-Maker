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
import ru.mks14.playlistmaker.ui.screen.MainMenuScreen
import ru.mks14.playlistmaker.ui.theme.PlaylistTheme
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
            PlaylistTheme {
                MainMenuScreen(
                    {
                        val intent = Intent(this, SearchActivity::class.java)
                        startActivity(intent)
                    },
                    {
                        val intent = Intent(this, SettingsActivity::class.java)
                        startActivity(intent)
                    },
                    { buttonClicked(getString(R.string.playlist)) },
                    { buttonClicked(getString(R.string.favorite)) })
            }
        }
    }
}
