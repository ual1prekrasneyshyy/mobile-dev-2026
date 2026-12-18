package kz.kbtu.mobiledev.app.view

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.collectLatest
import kz.kbtu.mobiledev.app.viewmodel.AuthHeaderViewModel
import kz.kbtu.mobiledev.app.viewmodel.ViewModelFactoryProvider

@Composable
fun AuthHeader(
    onClickToLogin: () -> Unit,
    vm: AuthHeaderViewModel = viewModel(factory = ViewModelFactoryProvider.Factory)
) {
    val isAuthenticated = vm.isAuthenticated.collectAsState(initial = false).value
    Box(
        modifier = Modifier.padding(5.dp)
    ) {
        if (isAuthenticated) {
            Button(
                onClick = vm.resetToken,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Logout")
            }
        } else {
            Button(
                onClick = onClickToLogin,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Login")
            }
        }
    }
}