package com.example.habitnote


import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// 1. إنشاء DataStore بشكل ثابت مرتبط بالـ Context
val Context.dataStore by preferencesDataStore(name = "app_settings")

// 2. مفاتيح التفضيلات
object DataStoreKeys {
    val ONBOARDING_SEEN = booleanPreferencesKey("onboarding_seen")
    val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
}

// 3. كلاس DataStoreManager
class DataStoreManager(private val context: Context) {

    // قراءة حالة "onboarding"
    val onboardingSeen: Flow<Boolean> = context.dataStore.data
        .map { preferences ->
            preferences[DataStoreKeys.ONBOARDING_SEEN] ?: false
        }

    // تعيين حالة "onboarding"
    suspend fun setOnboardingSeen(seen: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[DataStoreKeys.ONBOARDING_SEEN] = seen
        }
    }

    // قراءة حالة "تسجيل الدخول"
    val isLoggedIn: Flow<Boolean> = context.dataStore.data
        .map { preferences ->
            preferences[DataStoreKeys.IS_LOGGED_IN] ?: false
        }

    // تعيين حالة "تسجيل الدخول"
    suspend fun setLoggedIn(loggedIn: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[DataStoreKeys.IS_LOGGED_IN] = loggedIn
        }
    }

    // (اختياري) لتسجيل الخروج وحذف كل البيانات
    suspend fun clearAll() {
        context.dataStore.edit { it.clear() }
    }
}
