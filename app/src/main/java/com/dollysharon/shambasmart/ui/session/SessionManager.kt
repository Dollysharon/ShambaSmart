package com.dollysharon.shambasmart.ui.session



import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// One DataStore instance bound to Context
private val Context.sessionDataStore by preferencesDataStore(name = "session")

class SessionManager(private val context: Context) {

    companion object {
        private val KEY_USER_ID = stringPreferencesKey("user_id")
        private val KEY_ROLE    = stringPreferencesKey("role")      // "BUYER" | "SELLER" | "BOTH"
        private val KEY_NAME    = stringPreferencesKey("name")
    }

    val userIdFlow: Flow<String?> = context.sessionDataStore.data.map { it[KEY_USER_ID] }
    val roleFlow:   Flow<String?> = context.sessionDataStore.data.map { it[KEY_ROLE] }
    val nameFlow:   Flow<String?> = context.sessionDataStore.data.map { it[KEY_NAME] }

    suspend fun setSession(userId: String, role: String, name: String? = null) {
        context.sessionDataStore.edit { p ->
            p[KEY_USER_ID] = userId
            p[KEY_ROLE]    = role
            if (name != null) p[KEY_NAME] = name
        }
    }

    suspend fun clear() {
        context.sessionDataStore.edit { it.clear() }
    }
}
