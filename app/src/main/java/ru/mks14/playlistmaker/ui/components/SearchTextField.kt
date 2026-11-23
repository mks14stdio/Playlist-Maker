package ru.mks14.playlistmaker.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.focus.FocusState
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.mks14.playlistmaker.R
import ru.mks14.playlistmaker.ui.theme.AppTheme

@Composable
fun SearchTextField(
    modifier: Modifier = Modifier,
    query: String = "",
    onValueChange: (String) -> Unit,
    onClear: () -> Unit,
    onSearch: () -> Unit,
    history: List<String>,
    onHistoryClick: (String) -> Unit,
) {

    var isFocused by rememberSaveable {
        mutableStateOf(false)
    }

    Column(
        modifier = modifier
            .heightIn(min = 36.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(AppTheme.colorScheme.searchBackground),
        verticalArrangement = Arrangement.Center
    ) {
        SearchInputRow(query = query, onValueChange = onValueChange, onSearch = onSearch, onClear = onClear, onFocusChanged = { focused ->
            isFocused = focused
        })
        AnimatedVisibility(isFocused && history.isNotEmpty() && query.isNotBlank()) {
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 8.dp),
                color = AppTheme.colorScheme.onSearch
            )
            HistoryRequests(history, onHistoryClick)
        }
    }
}

@Composable
private fun HistoryRequests(
    historyList: List<String>,
    onClick: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(max = 200.dp)
    ) {
        items(historyList.size) { index ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onClick(historyList[index]) }
                    .padding(13.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_clock),
                    contentDescription = null,
                    tint = AppTheme.colorScheme.onSearch,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = historyList[index])
            }
        }
    }
}

@Composable
private fun SearchInputRow(query: String, onValueChange: (String) -> Unit, onSearch: () -> Unit, onClear: () -> Unit, onFocusChanged: (Boolean) -> Unit) {
    BasicTextField(
        cursorBrush = SolidColor(Color.Blue),
        modifier = Modifier.fillMaxWidth().onFocusChanged { focusState ->
            onFocusChanged(focusState.isFocused)
        },
        value = query,
        textStyle = MaterialTheme.typography.bodyLarge,
        singleLine = true,
        onValueChange = onValueChange,
        keyboardOptions = KeyboardOptions(
            imeAction = ImeAction.Search
        ),
        keyboardActions = KeyboardActions(
            onSearch = {
                onSearch()
            }),
        decorationBox = { innerTextField ->
            Row(
                Modifier.padding(start = 13.dp), verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    modifier = Modifier
                        .size(16.dp)
                        .clickable(
                            indication = null, interactionSource = null, onClick = {
                                onSearch()
                            }),
                    painter = painterResource(R.drawable.ic_search),
                    tint = AppTheme.colorScheme.onSearch,
                    contentDescription = null
                )
                Spacer(Modifier.width(8.dp))
                Box(
                    modifier = Modifier.weight(1.0f), contentAlignment = Alignment.CenterStart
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
                if (query.isNotEmpty()) {
                    Box(
                        Modifier
                            .size(width = 40.dp, height = 36.dp)
                            .clip(CircleShape)
                            .clickable(
                                interactionSource = null, indication = null, onClick = onClear
                            ), contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            modifier = Modifier.size(12.dp, 12.dp),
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

@Composable
@Preview
private fun SearchTextFieldWithoutHistoryPreview() {
    MaterialTheme {
        SearchTextField(
            query = "Hello World",
            onValueChange = {},
            onClear = {},
            onSearch = {},
            history = listOf(),
            onHistoryClick = {},
        )
    }
}

@Composable
@Preview
private fun SearchTextFieldWithHistoryPreview() {
    MaterialTheme {
        SearchTextField(
            query = "Hello World",
            onValueChange = {},
            onClear = {},
            onSearch = {},
            history = List(30) {
                "Hello World $it"
            },
            onHistoryClick = {},
        )
    }
}