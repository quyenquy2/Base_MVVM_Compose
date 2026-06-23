package com.tapbi.spark.basejetpackcompose.data.preferences

import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

object PrefKeys {
    val CURRENT_LANGUAGE = stringPreferencesKey("CURRENT_LANGUAGE")
    val FIREBASE_REMOTE_VERSION_UPDATE_THEME = longPreferencesKey("FIREBASE_REMOTE_VERSION_UPDATE_THEME")
}