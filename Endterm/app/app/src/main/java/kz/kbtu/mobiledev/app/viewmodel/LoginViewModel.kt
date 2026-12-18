package kz.kbtu.mobiledev.app.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kz.kbtu.mobiledev.app.model.dto.LoginRequest
import kz.kbtu.mobiledev.app.model.repository.AuthRepository

sealed interface LoginUiState {
    data class Ready(val dto: LoginRequest = LoginRequest()): LoginUiState
    object Success: LoginUiState
    object Failure: LoginUiState
}

class LoginViewModel(
    private val authRepository: AuthRepository,
    private val setToken: (token: String) -> Unit
): ViewModel() {
    var uiState: LoginUiState by mutableStateOf(LoginUiState.Ready())
        private set

    fun updateUiState(dto: LoginRequest) {
        uiState = LoginUiState.Ready(dto = dto)
    }

    fun tryAgain() {
        uiState = LoginUiState.Ready()
    }

    fun authenticate() {
        if(uiState is LoginUiState.Ready) {
            val state = uiState as LoginUiState.Ready

            viewModelScope.launch {
                try {
                    val response = authRepository.login(state.dto)
                    setToken(response.token)
                    uiState = LoginUiState.Success
                } catch (e: Exception) {
                    uiState = LoginUiState.Failure
                }

            }
        }
    }
}