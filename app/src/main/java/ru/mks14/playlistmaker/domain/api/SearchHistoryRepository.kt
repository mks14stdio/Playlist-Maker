package ru.mks14.playlistmaker.domain.api

import kotlinx.coroutines.flow.Flow

interface SearchHistoryRepository {
    fun getHistory(): Flow<List<String>>
    suspend fun addToHistory(word: String)
}