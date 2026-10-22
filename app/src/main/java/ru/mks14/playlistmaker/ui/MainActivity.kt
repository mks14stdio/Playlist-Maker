package ru.mks14.playlistmaker.ui

import android.content.ActivityNotFoundException
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat.getString
import androidx.core.net.toUri
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable
import org.koin.androidx.viewmodel.ext.android.viewModel
import ru.mks14.playlistmaker.R
import ru.mks14.playlistmaker.presentation.SearchViewModel
import ru.mks14.playlistmaker.ui.screen.MainMenuScreen
import ru.mks14.playlistmaker.ui.screen.SearchScreen
import ru.mks14.playlistmaker.ui.screen.SettingsScreen
import ru.mks14.playlistmaker.ui.theme.ApplicationSettings
import ru.mks14.playlistmaker.ui.theme.LocalAppSettings
import ru.mks14.playlistmaker.ui.theme.PlaylistTheme

@Serializable
enum class Screen {
    Main,
    Search,
    Settings
}

class MainActivity : ComponentActivity() {

    private val searchViewModel: SearchViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(
                Color.TRANSPARENT,
                Color.TRANSPARENT
            )
        )

        setContent {

            var isDark by rememberSaveable {
                mutableStateOf(false)
            }

            val appSettings = ApplicationSettings(
                isDark,
                {
                    isDark = !isDark
                }
            )
            val navController = rememberNavController()

            CompositionLocalProvider(
                LocalAppSettings provides appSettings
            ) {
                PlaylistTheme(isDark) {
                    PlaylistHost(navController, searchViewModel)
                }
            }
        }
    }
}

@Composable
fun PlaylistHost(
    navController: NavHostController,
    searchViewModel: SearchViewModel
) {

    val context = LocalContext.current

    NavHost(
        navController, startDestination = Screen.Main.name,
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None }) {
        composable(Screen.Main.name) {
            MainMenuScreen(
                {
                    navController.navigate(Screen.Search.name)
                },
                {
                    navController.navigate(Screen.Settings.name)
                },
                {
                    Toast.makeText(
                        context,
                        getString(context, R.string.playlist),
                        Toast.LENGTH_SHORT
                    ).show()
                },
                {
                    Toast.makeText(
                        context,
                        getString(context, R.string.favorite),
                        Toast.LENGTH_SHORT
                    ).show()
                }
            )
        }

        composable(Screen.Search.name) {
            SearchScreen(searchViewModel = searchViewModel, {}, {
                navController.popBackStack()
            })
        }

        composable(Screen.Settings.name) {
            SettingsScreen({
                navController.popBackStack()
            }, {
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, "Hello World")
                }
                context.startActivity(Intent.createChooser(intent, "Поделится"))
            }, {
                val intent = Intent(Intent.ACTION_SENDTO).apply {
                    data = "mailto:".toUri()

                    val emailAddress = getString(context, R.string.my_email)
                    putExtra(Intent.EXTRA_EMAIL, arrayOf(emailAddress))

                    putExtra(Intent.EXTRA_SUBJECT, getString(context, R.string.email_subject))
                    putExtra(Intent.EXTRA_TEXT, getString(context, R.string.email_text))
                }
                try {
                    context.startActivity(intent)
                } catch (e: ActivityNotFoundException) {
                }
            }, {
                val intent =
                    Intent(Intent.ACTION_VIEW, getString(context, R.string.user_url).toUri())
                try {
                    context.startActivity(intent)
                } catch (e: ActivityNotFoundException) {

                }
            })
        }
    }
}