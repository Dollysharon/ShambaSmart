package com.dollysharon.shambasmart.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dollysharon.shambasmart.model.User
import com.dollysharon.shambasmart.repository.UserRepository
import kotlinx.coroutines.launch

/**
 * AuthViewModel
 *
 * - registerUser(user): saves a new user via repository
 * - loginUser(email, password): fetches a user and returns it through [loggedInUser] callback
 *
 * NOTE: Public API is unchanged from your original version.
 */
class AuthViewModel(private val repository: UserRepository) : ViewModel() {

    /** Callback invoked after login; receives the logged-in User or null on failure. */
    var loggedInUser: ((User?) -> Unit)? = null

    /** Register a new user (same signature/behavior as before). */
    fun registerUser(user: User) {
        viewModelScope.launch {
            try {
                repository.registerUser(user)
            } catch (_: Exception) {
                // Swallow or log if you want: Log.e("AuthViewModel", "registerUser failed", e)
            }
        }
    }

    /** Login with email/phone and password (same signature/behavior as before). */
    fun loginUser(email: String, password: String) {
        viewModelScope.launch {
            try {
                val user = repository.loginUser(email, password)
                loggedInUser?.invoke(user) // may be null if auth failed
            } catch (_: Exception) {
                // On error, behave like a failed login and return null
                loggedInUser?.invoke(null)
            }
        }
    }
}
