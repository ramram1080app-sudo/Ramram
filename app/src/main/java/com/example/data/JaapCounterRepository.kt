package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.config.OwnerConfig
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.jaapCounterDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "personal_jaap_counter"
)

/**
 * Stores ONLY the visitor's personal devotional Jaap count (0..1080) locally on-device.
 * No personal details, booking data, or tracking identifiers are ever stored.
 */
class JaapCounterRepository(private val context: Context) {

    private val countKey = intPreferencesKey("jaap_count")

    val jaapCountFlow: Flow<Int> = context.jaapCounterDataStore.data.map { prefs ->
        (prefs[countKey] ?: 0).coerceIn(0, OwnerConfig.JAAP_TARGET)
    }

    suspend fun incrementCount() {
        context.jaapCounterDataStore.edit { prefs ->
            val current = prefs[countKey] ?: 0
            if (current < OwnerConfig.JAAP_TARGET) {
                prefs[countKey] = current + 1
            }
        }
    }

    suspend fun resetCount() {
        context.jaapCounterDataStore.edit { prefs ->
            prefs[countKey] = 0
        }
    }
}
