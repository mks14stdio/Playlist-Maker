package ru.mks14.playlistmaker.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.mks14.playlistmaker.domain.api.TrackRepository
import ru.mks14.playlistmaker.domain.model.Track

sealed class SearchState {
    object Initial : SearchState()
    object Searching : SearchState()
    data class Success(val foundList: List<Track>) : SearchState()
    data class Fail(val error: String) : SearchState()
}

class SearchViewModel(
    private val trackRepository: TrackRepository
) : ViewModel()
{
    private val _searchScreenState = MutableStateFlow<SearchState>(SearchState.Initial)
    val searchScreenState = _searchScreenState.asStateFlow()

    fun searchTracks(query: String) {
        viewModelScope.launch(Dispatchers.IO) {
            _searchScreenState.emit(SearchState.Searching)
            try {
                val foundedTracks = trackRepository.searchTracks(query)

                if (foundedTracks.isNotEmpty()) {
                    _searchScreenState.emit(SearchState.Success(foundedTracks))
                } else {
                    _searchScreenState.emit(SearchState.Fail("Ошибка при поиске $query"))
                }
            } catch (e: Exception) {
                _searchScreenState.emit(SearchState.Fail("${e.message}"))
            }
        }
    }

    fun clearSearch() {
        _searchScreenState.value = SearchState.Initial
    }
}