package ru.mks14.playlistmaker.domain.api

interface SearchHistoryRepository {
    suspend fun getHistory(): List<String>
    fun addToHistory(word: String)
}