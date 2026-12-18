package kz.kbtu.mobiledev.app.model.dto

data class LoginRequest (
    val username: String = "",
    val password: String = ""
)

data class LoginResponse (
    val token: String
)