package kz.kbtu.mobiledev.app.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kz.kbtu.mobiledev.app.model.dto.ArticleDetailsDto
import kz.kbtu.mobiledev.app.model.entity.Comment
import kz.kbtu.mobiledev.app.ui.theme.Pink40
import kz.kbtu.mobiledev.app.ui.theme.Purple40
import kz.kbtu.mobiledev.app.ui.theme.PurpleGrey40
import kz.kbtu.mobiledev.app.viewmodel.ArticleDetailsUiState
import kz.kbtu.mobiledev.app.viewmodel.ArticleDetailsViewModel
import kz.kbtu.mobiledev.app.viewmodel.ViewModelFactoryProvider

@Composable
fun ArticleDetailsPage(
    onNavigateToUpdateArticlePage: (id: Int) -> Unit,
    onReturnBack: () -> Unit,
    onRedirectToHomePage: () -> Unit,
    vm: ArticleDetailsViewModel = viewModel(factory = ViewModelFactoryProvider.Factory),
) {
    when(val uiState = vm.uiState) {
        is ArticleDetailsUiState.Loading -> LoadingScreen()
        is ArticleDetailsUiState.Error -> ErrorScreen()
        is ArticleDetailsUiState.Removed -> RemovedScreen(onRedirectToHomePage = onRedirectToHomePage)
        is ArticleDetailsUiState.Success -> ArticleDetailsScreen(
            isAuthenticated = vm.isAuthenticated,
            articleDetails = uiState.articleDetails,
            onNavigateToUpdateArticlePage = onNavigateToUpdateArticlePage,
            onReturnBack = onReturnBack,
            onDelete = { vm.deleteArticle() }
        )
    }
}

@Composable
fun ArticleDetailsScreen(
    isAuthenticated: StateFlow<Boolean>,
    articleDetails: ArticleDetailsDto,
    onNavigateToUpdateArticlePage: (id: Int) -> Unit,
    onReturnBack: () -> Unit,
    onDelete: () -> Unit
) {
    var showDeleteConfirmation by rememberSaveable { mutableStateOf(false) }
    val isAuthenticated = isAuthenticated.collectAsState(initial = false).value

    Column {
        Text(
            text = "Article #${articleDetails.id}",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(5.dp)
        )
        Text(
            text = articleDetails.title,
            fontSize = 30.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(5.dp)
        )
        Text(
            text = articleDetails.content,
            fontSize = 24.sp,
            fontWeight = FontWeight.W500,
            modifier = Modifier.padding(5.dp)
        )
        Text(
            text = "Posted by ${articleDetails.author}",
            fontSize = 20.sp,
            fontWeight = FontWeight.W300,
            modifier = Modifier.padding(5.dp)
        )
        Text(
            text = "${articleDetails.views} views",
            fontSize = 18.sp,
            fontWeight = FontWeight.W300,
            modifier = Modifier.padding(5.dp)
        )

        Row (
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth().padding(10.dp)
        ) {
            Column (horizontalAlignment = Alignment.Start)  {
                Button(
                    colors = ButtonDefaults.buttonColors(containerColor = Purple40),
                    onClick = {
                        onReturnBack()
                    }
                ) {
                    Text(text = "Home")
                }
            }
            if(isAuthenticated) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Button(
                        colors = ButtonDefaults.buttonColors(containerColor = PurpleGrey40),
                        onClick = { onNavigateToUpdateArticlePage(articleDetails.id) },
                    ) {
                        Text(text = "Edit")
                    }
                }
                Column(horizontalAlignment = Alignment.End) {
                    Button(
                        colors = ButtonDefaults.buttonColors(containerColor = Pink40),
                        onClick = { showDeleteConfirmation = true }
                    ) {
                        Text(text = "Delete")
                    }
                }
            }
        }

        if(showDeleteConfirmation) {
            DeleteConfirmationDialog(
                onDeleteCancel = { showDeleteConfirmation = false },
                onDeleteConfirm = {
                    showDeleteConfirmation = false
                    onDelete()
                }
            )
        }

        CommentsList()
    }
}

@Composable
private fun DeleteConfirmationDialog(
    onDeleteConfirm: () -> Unit,
    onDeleteCancel: () -> Unit
) {
    AlertDialog(onDismissRequest = { onDeleteCancel },
        title = { Text(text = "Are sure?") },
        text = { Text(text = "Article will be permanently deleted!") },
        dismissButton = {
            TextButton(onClick = onDeleteCancel) {
                Text(text = "No")
            }
        },
        confirmButton = {
            TextButton(onClick = onDeleteConfirm) {
                Text(text = "Yes")
            }
        }
    )
}

@Composable
fun RemovedScreen(
    onRedirectToHomePage: () -> Unit
) {
    Column {
        Text(text = "Article has been successfully removed!")
        Spacer(modifier = Modifier.height(4.dp))
        Button(
            onClick = { onRedirectToHomePage() },
            content = { Text(text = "Go Home") },
            modifier = Modifier.padding(10.dp).fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = PurpleGrey40
            )
        )
    }
}