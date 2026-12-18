package kz.kbtu.mobiledev.app.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import kz.kbtu.mobiledev.app.viewmodel.LoginUiState
import kz.kbtu.mobiledev.app.viewmodel.LoginViewModel
import kz.kbtu.mobiledev.app.viewmodel.ViewModelFactoryProvider

@Composable
fun LoginPage(
    onGoBack: () -> Unit,
    vm: LoginViewModel = viewModel(factory = ViewModelFactoryProvider.Factory)
) {
    when (val uiState = vm.uiState) {
        is LoginUiState.Ready -> LoginForm(
            username = uiState.dto.username,
            password = uiState.dto.password,
            onTypeUsername = { vm.updateUiState(uiState.dto.copy(username = it)) },
            onTypePassword = { vm.updateUiState(uiState.dto.copy(password = it)) },
            onSubmit = { vm.authenticate() },
            onReturn = onGoBack
        )
        is LoginUiState.Success -> Column {
            Text(text = "Successful auth")
            Button(
                onClick = onGoBack
            ) {
                Text(text = "Return to application")
            }
        }
        is LoginUiState.Failure -> Column {
            Text(text = "Invalid login or password")
            Button(
                onClick = {vm.tryAgain()}
            ) {
                Text(text = "Try Again")
            }
        }
    }
}

@Composable
fun LoginForm(
    username: String,
    password: String,
    onTypeUsername: (username: String) -> Unit,
    onTypePassword: (password: String) -> Unit,
    onSubmit: () -> Unit,
    onReturn: () -> Unit,
) {
    Column {
        OutlinedTextField(
            label = { Text(text = "Login") },
            value = username,
            onValueChange = { onTypeUsername(it) },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            label = { Text(text = "Password") },
            value = password,
            onValueChange = { onTypePassword(it) },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(2.dp))
        Button(
            onClick = onSubmit,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Login")
        }
        Spacer(modifier = Modifier.height(2.dp))
        Button(
            onClick = onSubmit,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Back")
        }
    }
}