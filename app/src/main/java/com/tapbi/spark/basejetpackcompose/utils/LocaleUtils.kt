package com.tapbi.spark.basejetpackcompose.utils

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.content.res.Resources
import android.os.Build
import android.preference.PreferenceManager
import android.text.TextUtils
import androidx.core.app.ActivityCompat
import com.tapbi.spark.basejetpackcompose.App
import com.tapbi.spark.basejetpackcompose.R
import com.tapbi.spark.basejetpackcompose.common.Constant
import com.tapbi.spark.basejetpackcompose.common.models.Language
import com.tapbi.spark.basejetpackcompose.common.models.ListLanguage
import com.tapbi.spark.basejetpackcompose.ui.main.MainActivity
import java.util.Locale

object LocaleUtils {

    var codeLanguageCurrent: String? = Constant.LANGUAGE_EN

    fun applyLocale(context: Context) {
        val preferences = PreferenceManager
            .getDefaultSharedPreferences(context)
        codeLanguageCurrent =
            preferences.getString(Constant.PREF_SETTING_LANGUAGE, Constant.LANGUAGE_EN)
        if (TextUtils.isEmpty(codeLanguageCurrent)) {
            codeLanguageCurrent = Constant.LANGUAGE_EN
        }
        val newLocale = Locale(codeLanguageCurrent)
        updateResource(context, newLocale)
        if (context !== context.applicationContext) {
            updateResource(context.applicationContext, newLocale)
        }
    }

    @JvmStatic
    fun isAtLeastSdkVersion(versionCode: Int): Boolean {
        return Build.VERSION.SDK_INT >= versionCode
    }

    private fun updateResource(context: Context, locale: Locale) {
        Locale.setDefault(locale)
        val resources = context.resources
        val current = getLocaleCompat(resources)
        if (current === locale) {
            return
        }
        val configuration = Configuration(resources.configuration)
        if (isAtLeastSdkVersion(Build.VERSION_CODES.N)) {
            configuration.setLocale(locale)
        } else if (isAtLeastSdkVersion(Build.VERSION_CODES.JELLY_BEAN_MR1)) {
            configuration.setLocale(locale)
        } else {
            configuration.locale = locale
        }
        resources.updateConfiguration(configuration, resources.displayMetrics)
    }

    fun getLocaleCompat(resources: Resources): Locale {
        val configuration = resources.configuration
        return if (isAtLeastSdkVersion(Build.VERSION_CODES.N)) configuration.locales[0] else configuration.locale
    }

    fun applyLocaleAndRestart(activity: Activity, localeString: String?) {
        val preferences = PreferenceManager
            .getDefaultSharedPreferences(activity)
        preferences.edit().putString(Constant.PREF_SETTING_LANGUAGE, localeString).apply()
        applyLocale(activity)
        val intent = Intent(activity, MainActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        activity.startActivity(intent)
        ActivityCompat.finishAffinity(activity)
    }

    fun applyLocalInFirst(activity: Activity, localeString: String?) {
        val preferences = PreferenceManager
            .getDefaultSharedPreferences(activity)
        preferences.edit().putString(Constant.PREF_SETTING_LANGUAGE, localeString).apply()
        applyLocale(activity)
    }

    fun getLanguages(context: Context): List<Language> {
        val order = listOf(
            Language(
                R.drawable.national_vietnamese,
                Constant.VIETNAM_LANGUAGE_CODE,
                context.getString(R.string.vn)
            ),
            Language(
                R.drawable.national_korean,
                Constant.KOREA_LANGUAGE_CODE,
                context.getString(R.string.korean)
            ),
            Language(
                R.drawable.national_indoesian,
                Constant.INDONESIA_LANGUAGE_CODE,
                context.getString(R.string.indonesian)
            ),
            Language(
                R.drawable.national_russian,
                Constant.RUSSIAN_LANGUAGE_CODE,
                context.getString(R.string.russian)
            ),
            Language(
                R.drawable.national_german,
                Constant.GERMAN_LANGUAGE_CODE,
                context.getString(R.string.german)
            ),
            Language(
                R.drawable.national_italia,
                Constant.ITALIA_LANGUAGE_CODE,
                context.getString(R.string.italian)
            ),
            Language(
                R.drawable.national_english,
                Constant.LANGUAGE_EN,
                context.getString(R.string.english)
            ),
            Language(
                R.drawable.national_spanish,
                Constant.SPANISH_LANGUAGE_CODE,
                context.getString(R.string.spanish)
            ),
            Language(
                R.drawable.national_portuguese,
                Constant.PORTUGAL_LANGUAGE_CODE,
                context.getString(R.string.portuguese)
            ),
            Language(
                R.drawable.national_french,
                Constant.FRENCH_LANGUAGE_CODE,
                context.getString(R.string.french)
            ),
            Language(
                R.drawable.national_hindi,
                Constant.HINDI_LANGUAGE_CODE,
                context.getString(R.string.indian_hindi)
            ),
            Language(
                R.drawable.national_japanese,
                Constant.JAPAN_LANGUAGE_CODE,
                context.getString(R.string.japanese)
            )
        )
        return order
    }

    fun getListLanguage(): ListLanguage {
        val list: List<Language> = getLanguages(App.instance)
        var posSelected = 0
        for (i in list.indices) {
            if (list[i].codeLocale == codeLanguageCurrent
            ) {
                posSelected = i
                break
            }
        }
        return ListLanguage(list, posSelected)
    }
}