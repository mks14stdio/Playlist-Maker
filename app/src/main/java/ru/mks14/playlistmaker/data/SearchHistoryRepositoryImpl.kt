package ru.mks14.playlistmaker.data

import ru.mks14.playlistmaker.domain.api.SearchHistoryRepository

class SearchHistoryRepositoryImpl : SearchHistoryRepository {
    private val _history = mutableListOf<String>()
    override suspend fun getHistory(): List<String> = _history.toList()
    override fun addToHistory(word: String) { _history.add(word) }
}