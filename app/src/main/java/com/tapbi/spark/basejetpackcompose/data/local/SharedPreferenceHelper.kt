package com.tapbi.spark.basejetpackcompose.data.local

import android.content.SharedPreferences
import javax.inject.Inject

class SharedPreferenceHelper @Inject constructor(
    private val prefs: SharedPreferences
) {

    private inline fun SharedPreferences.edit(block: SharedPreferences.Editor.() -> Unit) {
        val editor = edit()
        block(editor)
        editor.apply()
    }

    // ===== String =====
    fun putString(key: String, value: String?) {
        prefs.edit { putString(key, value) }
    }

    fun getString(key: String, default: String = ""): String {
        return prefs.getString(key, default) ?: default
    }

    // ===== Int =====
    fun putInt(key: String, value: Int) {
        prefs.edit { putInt(key, value) }
    }

    fun getInt(key: String, default: Int = 0): Int {
        return prefs.getInt(key, default)
    }

    // ===== Long =====
    fun putLong(key: String, value: Long) {
        prefs.edit { putLong(key, value) }
    }

    fun getLong(key: String, default: Long = 0L): Long {
        return prefs.getLong(key, default)
    }

    // ===== Boolean =====
    fun putBoolean(key: String, value: Boolean) {
        prefs.edit { putBoolean(key, value) }
    }

    fun getBoolean(key: String, default: Boolean = false): Boolean {
        return prefs.getBoolean(key, default)
    }

    // ===== Float =====
    fun putFloat(key: String, value: Float) {
        prefs.edit { putFloat(key, value) }
    }

    fun getFloat(key: String, default: Float = 0f): Float {
        return prefs.getFloat(key, default)
    }

    // ===== String List (dùng Set - nhanh hơn JSON) =====
    fun putStringList(key: String, values: List<String>) {
        prefs.edit { putStringSet(key, values.toSet()) }
    }

    fun getStringList(key: String): List<String> {
        return prefs.getStringSet(key, emptySet())?.toList() ?: emptyList()
    }

    // ===== Remove / Clear =====
    fun remove(key: String) {
        prefs.edit { remove(key) }
    }

    fun clear() {
        prefs.edit { clear() }
    }

    fun contains(key: String): Boolean {
        return prefs.contains(key)
    }
}

