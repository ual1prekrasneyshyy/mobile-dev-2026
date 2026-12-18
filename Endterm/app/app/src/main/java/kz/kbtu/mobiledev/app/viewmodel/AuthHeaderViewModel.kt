package kz.kbtu.mobiledev.app.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.mapLatest

class AuthHeaderViewModel(
    val isAuthenticated: StateFlow<Boolean>,
    val resetToken: () -> Unit
): ViewModel() {

}