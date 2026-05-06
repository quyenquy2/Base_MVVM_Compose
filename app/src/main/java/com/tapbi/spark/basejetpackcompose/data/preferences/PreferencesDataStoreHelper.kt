package com.tapbi.spark.basejetpackcompose.data.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import kotlin.reflect.KClass

class PreferencesDataStoreHelper @Inject constructor(
    val dataStore: DataStore<Preferences>
) {
    companion object {
        const val DEFAULT_STRING = ""
        const val DEFAULT_INT = 0
        const val DEFAULT_LONG = 0L
        const val DEFAULT_FLOAT = 0f
        const val DEFAULT_DOUBLE = 0.0
    }

    suspend fun putInt(key: String, value: Int) {
        dataStore.edit { pref ->
            pref[intPreferencesKey(key)] = value
        }
    }

    suspend fun getInt(key: String, default: Int? = null): Int {
        val preferences = dataStore.data.first()
        return preferences[intPreferencesKey(key)] ?: (default ?: DEFAULT_INT)
    }

    fun getFlowInt(
        key: String,
        default: Int? = null,
        isDistinctUntilChanged: Boolean = true
    ): Flow<Int> {
        val flow = dataStore.data
            .map { it[intPreferencesKey(key)] ?: (default ?: DEFAULT_INT) }

        return if (isDistinctUntilChanged) {
            flow.distinctUntilChanged()
        } else {
            flow
        }
    }

    suspend fun putString(key: String, value: String) {
        dataStore.edit { pref ->
            pref[stringPreferencesKey(key)] = value
        }
    }

    suspend fun getString(key: String, default: String? = null): String {
        val preferences = dataStore.data.first()
        return preferences[stringPreferencesKey(key)] ?: (default ?: DEFAULT_STRING)
    }

    fun getFlowString(
        key: String, default: String? = null,
        isDistinctUntilChanged: Boolean = true
    ): Flow<String> {
        val flow =
            dataStore.data.map { it[stringPreferencesKey(key)] ?: (default ?: DEFAULT_STRING) }
        return if (isDistinctUntilChanged) {
            flow.distinctUntilChanged()
        } else {
            flow
        }
    }

    suspend fun putBoolean(key: String, value: Boolean) {
        dataStore.edit { pref ->
            pref[booleanPreferencesKey(key)] = value
        }
    }

    suspend fun getBoolean(key: String, default: Boolean): Boolean {
        val preferences = dataStore.data.first()
        return preferences[booleanPreferencesKey(key)] ?: default
    }

    fun getFlowBoolean(
        key: String, default: Boolean,
        isDistinctUntilChanged: Boolean = true
    ): Flow<Boolean> {
        val flow =
            dataStore.data.map { it[booleanPreferencesKey(key)] ?: default }
        return if (isDistinctUntilChanged) {
            flow.distinctUntilChanged()
        } else {
            flow
        }
    }

    suspend fun putLong(key: String, value: Long) {
        dataStore.edit { pref ->
            pref[longPreferencesKey(key)] = value
        }
    }

    suspend fun getLong(key: String, default: Long? = null): Long {
        val preferences = dataStore.data.first()
        return preferences[longPreferencesKey(key)] ?: (default ?: DEFAULT_LONG)
    }

    fun getFlowLong(
        key: String, default: Long? = null,
        isDistinctUntilChanged: Boolean = true
    ): Flow<Long> {
        val flow =
            dataStore.data.map { it[longPreferencesKey(key)] ?: (default ?: DEFAULT_LONG) }
        return if (isDistinctUntilChanged) {
            flow.distinctUntilChanged()
        } else {
            flow
        }
    }

    suspend fun putFloat(key: String, value: Float) {
        dataStore.edit { pref ->
            pref[floatPreferencesKey(key)] = value
        }
    }

    suspend fun getFloat(key: String, default: Float? = null): Float {
        val preferences = dataStore.data.first()
        return preferences[floatPreferencesKey(key)] ?: (default ?: DEFAULT_FLOAT)
    }

    fun getFlowFloat(
        key: String, default: Float? = null,
        isDistinctUntilChanged: Boolean = true
    ): Flow<Float> {
        val flow =
            dataStore.data.map { it[floatPreferencesKey(key)] ?: (default ?: DEFAULT_FLOAT) }
        return if (isDistinctUntilChanged) {
            flow.distinctUntilChanged()
        } else {
            flow
        }
    }

    suspend fun putDouble(key: String, value: Double) {
        dataStore.edit { pref ->
            pref[doublePreferencesKey(key)] = value
        }
    }

    suspend fun getDouble(key: String, default: Double? = null): Double {
        val preferences = dataStore.data.first()
        return preferences[doublePreferencesKey(key)] ?: (default ?: DEFAULT_DOUBLE)
    }

    fun getFlowDouble(
        key: String, default: Double? = null,
        isDistinctUntilChanged: Boolean = true
    ): Flow<Double> {
        val flow =
            dataStore.data.map { it[doublePreferencesKey(key)] ?: (default ?: DEFAULT_DOUBLE) }
        return if (isDistinctUntilChanged) {
            flow.distinctUntilChanged()
        } else {
            flow
        }
    }

    suspend fun removeKey(key: String, kc: KClass<*>) {
        val k = when (kc) {
            Int::class -> intPreferencesKey(key)
            String::class -> stringPreferencesKey(key)
            Boolean::class -> booleanPreferencesKey(key)
            Float::class -> floatPreferencesKey(key)
            Double::class -> doublePreferencesKey(key)
            else -> stringPreferencesKey(key)
        }
        dataStore.edit { prefs ->
            prefs.remove(k)
        }
    }

    suspend fun resetAll() {
        dataStore.edit { prefs ->
            prefs.clear()
        }
    }

    suspend fun containKey(key: String, kc: KClass<*>): Boolean {
        val k = when (kc) {
            Int::class -> intPreferencesKey(key)
            String::class -> stringPreferencesKey(key)
            Boolean::class -> booleanPreferencesKey(key)
            Float::class -> floatPreferencesKey(key)
            Double::class -> doublePreferencesKey(key)
            else -> stringPreferencesKey(key)
        }
        val prefs = dataStore.data.first()
        return prefs.contains(k)
    }

}