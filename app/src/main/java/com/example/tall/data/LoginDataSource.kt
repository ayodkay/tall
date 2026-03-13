package com.example.tall.data

import com.example.tall.R
import com.example.tall.data.model.LoggedInUser
import java.io.IOException

class LoginDataSource {

    fun login(username: String, password: String): Result<LoggedInUser> {
        try {
            if (username.isEmpty()){
                return Result.Error(Exception(R.string.empty_username.toString()))
            }

            if (password.isEmpty()){
                return Result.Error(Exception(R.string.empty_password.toString()))
            }
            val fakeUser = LoggedInUser(java.util.UUID.randomUUID().toString(), username)
            return Result.Success(fakeUser)
        } catch (e: Throwable) {
            return Result.Error(IOException("Error logging in", e))
        }
    }

    fun logout() {
        // TODO: revoke authentication
    }
}