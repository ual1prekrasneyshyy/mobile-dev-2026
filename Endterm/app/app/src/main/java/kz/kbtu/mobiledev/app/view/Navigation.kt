package kz.kbtu.mobiledev.app.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun Navigation(navController: NavHostController = rememberNavController()) {
    Column {
        AuthHeader(onClickToLogin = { navController.navigate("login") })

        Spacer(modifier = Modifier.height(5.dp))

        NavHost(navController = navController, startDestination = "home", modifier = Modifier.padding(12.dp)) {
            composable(route = "home") {
                ArticleListPage(
                    onNavigateToAddArticlePage = { navController.navigate("add") },
                    onNavigateToArticleDetailsPage = { navController.navigate("view/${it}") },
                )
            }
            composable(route = "add") {
                AddArticlePage(
                    onRedirectToHomePage = { navController.navigate("home") },
                    onRedirectToDetailPage = { navController.navigate("view/${it}") },
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(
                route = "view/{id}",
                arguments = listOf(navArgument("id") {
                    type = NavType.IntType
                })
            ) {
                ArticleDetailsPage(
                    onNavigateToUpdateArticlePage = { navController.navigate("edit/${it}") },
                    onReturnBack = { navController.popBackStack() },
                    onRedirectToHomePage = { navController.navigate("home") }
                )
            }
            composable(
                route = "edit/{id}",
                arguments = listOf(navArgument("id") {
                    type = NavType.IntType
                })
            ) {
                UpdateArticlePage(
                    onRedirectToDetailPage = { navController.navigate("view/${it}") },
                    onRedirectToHomePage = { navController.navigate("home") },
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(route = "login") {
                LoginPage(onGoBack = { navController.popBackStack() })
            }
        }
    }
}