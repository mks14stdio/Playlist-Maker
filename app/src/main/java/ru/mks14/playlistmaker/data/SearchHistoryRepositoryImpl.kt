package ru.mks14.playlistmaker.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import ru.mks14.playlistmaker.domain.api.SearchHistoryRepository

private const val MAX_ENTRIES = 10
private const val SEPARATOR = ","
private val preferencesKey = stringPreferencesKey("words_key")

class SearchHistoryRepositoryImpl(
    private val dataStore: DataStore<Preferences>,
    private val coroutineScope: CoroutineScope = CoroutineScope(CoroutineName("search-history-preferences") + SupervisorJob())
) : SearchHistoryRepository {



    override fun getHistory(): Flow<List<String>> = dataStore.data.map {
        preferences ->
        preferences[preferencesKey].toMutableHistoryList()
    }

    override suspend fun addToHistory(word: String) {
        if (word.isEmpty()) {
            return
        }

        coroutineScope.launch {
            dataStore.updateData { preferences ->
                val history = preferences[preferencesKey].toMutableHistoryList()

                history.remove(word)
                history.add(0, word)

                val subList = history.subList(0, MAX_ENTRIES)
                val updatedString = subList.joinToString(SEPARATOR)


                preferences.toMutablePreferences().apply {
                    this[preferencesKey] = updatedString
                }

            }
        }
    }
}

private fun String?.toMutableHistoryList(): MutableList<String> {
    val historyString = this.orEmpty()
    return if (historyString.isNotEmpty()) {
        historyString.split(SEPARATOR).toMutableList()
    } else {
        mutableListOf()
    }
}