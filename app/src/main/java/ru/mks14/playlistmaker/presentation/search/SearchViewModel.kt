package ru.mks14.playlistmaker.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.compose
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.koin.core.qualifier._q
import ru.mks14.playlistmaker.domain.api.SearchHistoryRepository
import ru.mks14.playlistmaker.domain.api.TrackRepository
import ru.mks14.playlistmaker.domain.model.Track
import java.io.IOException
import kotlin.time.Duration.Companion.milliseconds

sealed class SearchState {
    object Initial : SearchState()
    object Searching : SearchState()
    data class Success(val foundList: List<Track>) : SearchState()
    data class EmptyResult(val query: String) : SearchState()
    data class Fail(val error: String) : SearchState()
}

class SearchViewModel(
    private val trackRepository: TrackRepository,
    private val historyRepository: SearchHistoryRepository
) : ViewModel()
{

    private val _query = MutableStateFlow<String>("")
    val query = _query.asStateFlow()

    private val _searchScreenState = MutableStateFlow<SearchState>(SearchState.Initial)
    val searchScreenState = _searchScreenState.asStateFlow()
    val history: StateFlow<List<String>> = _query.map {
        if (_query.value.isNotBlank()) getHistoryList() else emptyList()
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList<String>())

    init {
        viewModelScope.launch {
            @OptIn(FlowPreview::class)
            _query.debounce(1000.milliseconds)
                .distinctUntilChanged()
                .collectLatest {
                    if (it.isNotBlank()) {
                        performTracks(it)
                    } else {
                        _searchScreenState.value = SearchState.Initial
                    }
                }
        }
    }

    suspend fun performTracks(query: String) {
        withContext(Dispatchers.IO) {
            _searchScreenState.update { SearchState.Searching }
            try {
                val foundedTracks = trackRepository.searchTracks(query)
                historyRepository.addToHistory(query)

                if (foundedTracks.isNotEmpty()) {
                    _searchScreenState.update { SearchState.Success(foundedTracks) }
                } else {
                    _searchScreenState.update { SearchState.EmptyResult(query) }
                }
            } catch (e: IOException) {
                _searchScreenState.update { SearchState.Fail("${e.message}") }

            }
        }
    }

    fun updateQuery(query: String) {
        _query.value = query
    }

    fun clearSearch() {
        _searchScreenState.value = SearchState.Initial
        updateQuery("")
    }

    private suspend fun getHistoryList() = historyRepository.getHistory()
}