package ru.mks14.playlistmaker.ui.screen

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
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.SolidColor
import ru.mks14.playlistmaker.ui.theme.AppTheme
import ru.mks14.playlistmaker.ui.theme.PlaylistTheme

@Composable
fun SearchScreen(onBack: () -> Unit) {

    var textFieldValue by remember {
        mutableStateOf("")
    }

    Scaffold(
        topBar = {
            SearchScreenTopBar(onBack)
        }
    ) { iPadding ->
        Surface(
            modifier = Modifier
                .padding(iPadding)
                .padding(horizontal = 16.dp)
        ) {
            SearchTextField({ s -> textFieldValue = s }, textFieldValue)
        }

    }

}

@Preview()
@Composable
fun SearchTextFieldPreview() {
    PlaylistTheme {
        SearchTextField({ s -> {} })
    }
}

@Composable
private fun SearchTextField(
    onValueChange: (String) -> Unit,
    query: String = "",
) {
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
                        modifier = Modifier.size(14.dp),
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
                            Modifier.size(width = 40.dp, height = 36.dp)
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
            Row(verticalAlignment = Alignment.CenterVertically) {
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
                Spacer(Modifier.width(12.dp))
                Text(
                    stringResource(R.string.search),
                    style = MaterialTheme.typography.titleLarge
                )
            }
        }
    )
}