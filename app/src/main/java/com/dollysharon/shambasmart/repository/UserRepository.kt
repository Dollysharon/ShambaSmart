package com.dollysharon.shambasmart.repository


import com.dollysharon.shambasmart.data.UserDao
import com.dollysharon.shambasmart.model.User


class UserRepository(private val userDao: UserDao) {
    suspend fun registerUser(user: User) {
        userDao.registerUser(user)
    }

    suspend fun loginUser(email: String, password: String): User? {
        return userDao.loginUser(email, password)
    }
}