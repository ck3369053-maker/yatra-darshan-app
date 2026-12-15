package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.AppLanguage
import com.example.data.model.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.yatraDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "yatradarshan_preferences"
)

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val LANGUAGE = stringPreferencesKey("app_language")
        val THEME_MODE = stringPreferencesKey("theme_mode")
    }

    val languageFlow: Flow<AppLanguage> = context.yatraDataStore.data.map { prefs ->
        when (prefs[Keys.LANGUAGE]) {
            AppLanguage.HINDI.code -> AppLanguage.HINDI
            else -> AppLanguage.ENGLISH
        }
    }

    val themeModeFlow: Flow<ThemeMode> = context.yatraDataStore.data.map { prefs ->
        when (prefs[Keys.THEME_MODE]) {
            ThemeMode.LIGHT.key -> ThemeMode.LIGHT
            ThemeMode.DARK.key -> ThemeMode.DARK
            else -> ThemeMode.SYSTEM
        }
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.yatraDataStore.edit { prefs ->
            prefs[Keys.LANGUAGE] = language.code
        }
    }

    suspend fun setThemeMode(themeMode: ThemeMode) {
        context.yatraDataStore.edit { prefs ->
            prefs[Keys.THEME_MODE] = themeMode.key
        }
    }
}
