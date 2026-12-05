package kz.kbtu.mobiledev.app.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch
import kz.kbtu.mobiledev.app.ui.theme.Purple80
import kz.kbtu.mobiledev.app.ui.theme.PurpleGrey40
import kz.kbtu.mobiledev.app.viewmodel.AddArticleUIState
import kz.kbtu.mobiledev.app.viewmodel.AddArticleViewModel
import kz.kbtu.mobiledev.app.viewmodel.UpdateArticleUiState
import kz.kbtu.mobiledev.app.viewmodel.UpdateArticleViewModel
import kz.kbtu.mobiledev.app.viewmodel.ViewModelFactoryProvider

@Composable
fun AddArticlePage(
    onNavigateBack: () -> Unit,
    onRedirectToHomePage: () -> Unit,
    onRedirectToDetailPage: (articleId: Int) -> Unit,
    vm: AddArticleViewModel = viewModel(factory = ViewModelFactoryProvider.Factory)
) {
    val coroutineScope = rememberCoroutineScope()

    Column (
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(text = "Add Article", fontSize = 25.sp, fontWeight = FontWeight.Medium)
        Spacer(modifier = Modifier.height(8.dp))

        when(val uiState = vm.uiState) {
            is AddArticleUIState.Error -> ErrorScreen()
            is AddArticleUIState.Success -> SuccessScreen(
                onRedirectToDetailPage = { onRedirectToDetailPage(uiState.newArticleId) },
                onRedirectToHomePage = { onRedirectToHomePage() }
            )
            is AddArticleUIState.Ready -> ArticleForm(
                articleTitle = uiState.dto.title,
                onChangeArticleTitle = { vm.updateUiState(uiState.dto.copy(title = it)) },
                articleContent = uiState.dto.content,
                onChangeArticleContent = { vm.updateUiState(uiState.dto.copy(content = it)) },
                articleAuthor = uiState.dto.author,
                onChangeArticleAuthor = { vm.updateUiState(uiState.dto.copy(author = it)) },
                onFormSubmit = { vm.save() },
                onReturnBack = { onNavigateBack() },
                submitBtnEnabled = uiState.isInputValid
            )
        }
    }
}

@Composable
fun UpdateArticlePage(
    onNavigateBack: () -> Unit,
    onRedirectToDetailPage: (articleId: Int) -> Unit,
    onRedirectToHomePage: () -> Unit,
    vm: UpdateArticleViewModel = viewModel(factory = ViewModelFactoryProvider.Factory)
) {
    Column (
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(text = "Update Article", fontSize = 25.sp, fontWeight = FontWeight.Medium)
        Spacer(modifier = Modifier.height(8.dp))

        when (val uiState = vm.uiState) {
            is UpdateArticleUiState.Loading -> LoadingScreen()
            is UpdateArticleUiState.Error -> ErrorScreen()
            is UpdateArticleUiState.Success -> SuccessScreen(
                onRedirectToDetailPage = { onRedirectToDetailPage(uiState.articleId) },
                onRedirectToHomePage = { onRedirectToHomePage() }
            )
            is UpdateArticleUiState.Ready -> ArticleForm(
                articleTitle = uiState.articleDto.title,
                onChangeArticleTitle = { vm.updateUiState(uiState.articleDto.copy(title = it)) },
                articleContent = uiState.articleDto.content,
                onChangeArticleContent = { vm.updateUiState(uiState.articleDto.copy(content = it)) },
                articleAuthor = uiState.articleDto.author,
                onChangeArticleAuthor = { vm.updateUiState(uiState.articleDto.copy(author = it)) },
                onFormSubmit = { vm.save() },
                onReturnBack = { onNavigateBack() },
                submitBtnEnabled = uiState.isInputValid
            )
        }
    }
}

@Composable
fun ArticleForm(
    articleTitle: String,
    onChangeArticleTitle: (ttl: String) -> Unit,
    articleContent: String,
    onChangeArticleContent: (ttl: String) -> Unit,
    articleAuthor: String,
    onChangeArticleAuthor: (ttl: String) -> Unit,
    onFormSubmit: () -> Unit,
    onReturnBack: () -> Unit,
    submitBtnEnabled: Boolean,
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        OutlinedTextField(
            value = articleTitle,
            onValueChange = { onChangeArticleTitle(it) },
            label = { Text(text = "Title:") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(3.dp))
        OutlinedTextField(
            value = articleContent,
            onValueChange = { onChangeArticleContent(it) },
            label = { Text(text = "Content:") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(3.dp))
        OutlinedTextField(
            value = articleAuthor,
            onValueChange = { onChangeArticleAuthor(it) },
            label = { Text(text = "Author:") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(3.dp))
        Button(
            onClick = { onFormSubmit() },
            content = { Text(text = "Save") },
            modifier = Modifier.padding(10.dp).fillMaxWidth(),
            enabled = submitBtnEnabled
        )
        Spacer(modifier = Modifier.height(3.dp))
        Button(
            onClick = { onReturnBack() },
            content = { Text(text = "Cancel") },
            modifier = Modifier.padding(10.dp).fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Purple80,
                contentColor = PurpleGrey40
            )
        )
    }
}

@Composable
fun SuccessScreen(
    onRedirectToDetailPage: () -> Unit,
    onRedirectToHomePage: () -> Unit
) {
    Column {
        Text(text = "Article saved!")
        Spacer(modifier = Modifier.height(4.dp))
        Button(
            onClick = { onRedirectToDetailPage() },
            content = { Text(text = "View Details") },
            modifier = Modifier.padding(10.dp).fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = PurpleGrey40
            )
        )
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