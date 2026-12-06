package ru.mks14.playlistmaker.data.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStoreFile
import org.koin.android.ext.koin.androidContext
import org.koin.core.qualifier.named
import org.koin.dsl.module

const val WORD_DATASTORE = "_words_datastore"
const val SETTINGS_DATASTORE = "_settings_datastore"

val dataStoreModule = module {

    single<DataStore<Preferences>>(named(WORD_DATASTORE)) {
        PreferenceDataStoreFactory.create {
            androidContext().preferencesDataStoreFile("words")
        }
    }

    single<DataStore<Preferences>>(named(SETTINGS_DATASTORE)) {
        PreferenceDataStoreFactory.create {
            androidContext().preferencesDataStoreFile("settings")
        }
    }


}