package com.example.ravenandroidtest.ui

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun MainNavHost(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            val viewModel: NewsListViewModel = hiltViewModel()
            NewsListScreen(viewModel = viewModel, onOpenArticle = { url ->
                navController.navigate("web?url=${java.net.URLEncoder.encode(url ?: "", "utf-8")}")
            })
        }
        composable("web?url={url}") { backStackEntry ->
            val encoded = backStackEntry.arguments?.getString("url") ?: ""
            val url = java.net.URLDecoder.decode(encoded, "utf-8")
            WebViewScreen(url = url)
        }
    }
}