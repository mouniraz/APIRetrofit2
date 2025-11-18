package com.example.retrofit2project

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "favorites")

object FavoriteKeys {
    val FAVORITES = stringSetPreferencesKey("favorites")
}

class FavoriteDataStore(private val context: Context) {

    private val dataStore = context.dataStore

    val favoritesFlow = dataStore.data
        .map { prefs -> prefs[FavoriteKeys.FAVORITES] ?: emptySet() }

    suspend fun toggleFavorite(id: String) {
        dataStore.edit { prefs ->
            val current = prefs[FavoriteKeys.FAVORITES] ?: emptySet()
            prefs[FavoriteKeys.FAVORITES] =
                if (id in current) current - id else current + id
        }
    }
}
