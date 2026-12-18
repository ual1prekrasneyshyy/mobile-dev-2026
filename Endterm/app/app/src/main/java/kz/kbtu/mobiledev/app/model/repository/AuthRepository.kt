package kz.kbtu.mobiledev.app.model.repository

import kz.kbtu.mobiledev.app.model.dto.LoginRequest
import kz.kbtu.mobiledev.app.model.dto.LoginResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthRepository {
    @POST("login")
    suspend fun login(@Body loginRequest: LoginRequest): LoginResponse
}