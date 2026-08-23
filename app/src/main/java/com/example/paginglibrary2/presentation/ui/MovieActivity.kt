package com.example.paginglibrary2.presentation.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.paginglibrary2.presentation.viewmodel.MovieViewModel
import com.example.paginglibrary2.ui.theme.PagingLibrary2Theme
import com.example.paginglibrary2.utils.Screen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MovieActivity : ComponentActivity() {

    lateinit var movieViewModel: MovieViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PagingLibrary2Theme {
                movieViewModel = hiltViewModel()
                val navigationController = rememberNavController()
                NavPage(movieViewModel, navigationController)
            }
        }
    }
}

@Composable
fun NavPage(movieViewModel: MovieViewModel, navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.screen
    ) {
        composable(
            route = Screen.Home.screen
        ) {
            HomePage(movieViewModel, navController, Screen.Home)
        }

        composable(
            route = Screen.Detail.screen,
            arguments = listOf(
                navArgument("imdbID") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val imdbID = backStackEntry.arguments?.getString("imdbID")
            DetailPage(movieViewModel, navController, imdbID, Screen.Detail)
        }
    }
}