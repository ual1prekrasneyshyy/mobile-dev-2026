package kz.kbtu.mobiledev.app.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import kz.kbtu.mobiledev.app.ui.theme.Pink40
import kz.kbtu.mobiledev.app.ui.theme.Purple40
import kz.kbtu.mobiledev.app.ui.theme.PurpleGrey40
import kz.kbtu.mobiledev.app.viewmodel.AddCommentViewModel
import kz.kbtu.mobiledev.app.viewmodel.CommentViewModel
import kz.kbtu.mobiledev.app.viewmodel.ViewModelFactoryProvider

@Composable
fun AddCommentForm(vm: AddCommentViewModel = viewModel(factory = ViewModelFactoryProvider.Factory)) {
    val coroutineScope = rememberCoroutineScope()

    val uiState = vm.uiState

    Row {
        OutlinedTextField(
            label = { Text(text = "Add Comment...") },
            value = uiState.text,
            onValueChange = { vm.updateUiState(it) }
        )
        Button(
            onClick = {
                coroutineScope.launch {
                    vm.addComment()
                }
            },
            modifier = Modifier
        ){
            Text(text = "Add")
        }
    }
}

@Composable
fun CommentsList(vm: CommentViewModel = viewModel(factory = ViewModelFactoryProvider.Factory)) {
    val uiState by vm.uiState.collectAsStateWithLifecycle()
    val isAuthenticated = vm.isAuthenticated.collectAsState(initial = false).value
    val comments = uiState.commentList

    Column {
        AddCommentForm()

        LazyColumn() {
            items(items = comments, key = { it.id!! }) {
                Spacer(modifier = Modifier.height(5.dp))
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row {
                        Column (horizontalAlignment = Alignment.Start)  {
                            Text(
                                modifier = Modifier.padding(10.dp),
                                text = it.text,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.W200
                            )
                        }
                        if(isAuthenticated) {
                            Column(horizontalAlignment = Alignment.End) {
                                Button(
                                    onClick = { vm.deleteComment(it) },
                                    colors = ButtonDefaults.buttonColors(containerColor = Pink40),
                                ) {
                                    Text(text = "Delete")
                                }
                            }
                        }
                    }
                }
            }
        }
    }

}