package ru.mks14.playlistmaker.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.mks14.playlistmaker.domain.api.TrackRepository
import ru.mks14.playlistmaker.domain.model.Track

sealed class SearchState {
    object Initial : SearchState()
    object Searching : SearchState()
    data class Success(val foundList: List<Track>) : SearchState()
    data class EmptyResult(val query: String) : SearchState()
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
            _searchScreenState.update{SearchState.Searching}
            try {
                val foundedTracks = trackRepository.searchTracks(query)

                if (foundedTracks.isNotEmpty()) {
                    _searchScreenState.update {SearchState.Success(foundedTracks)}
                } else {
                    _searchScreenState.update{SearchState.EmptyResult(query)}
                }
            } catch (e: Exception) {
                _searchScreenState.update{SearchState.Fail("${e.message}")}
            }
        }
    }

    fun clearSearch() {
        _searchScreenState.value = SearchState.Initial
    }
}