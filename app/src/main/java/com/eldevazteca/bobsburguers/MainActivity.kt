package com.eldevazteca.bobsburguers

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.eldevazteca.bobsburguers.ui.characters.CharacterDetailScreen
import com.eldevazteca.bobsburguers.ui.characters.CharactersScreen
import com.eldevazteca.bobsburguers.ui.theme.BobsBurguersTheme
import com.eldevazteca.bobsburguers.ui.viewmodel.CharactersViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BobsBurguersTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val viewModel: CharactersViewModel = viewModel()
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "characters"
                    ) {
                        composable("characters") {
                            CharactersScreen(
                                viewModel = viewModel,
                                onCharacterClick = { id ->
                                    navController.navigate("character/$id")
                                }
                            )
                        }
                        composable(
                            route = "character/{id}",
                            arguments = listOf(
                                navArgument("id") { type = NavType.IntType }
                            )
                        ) { backStackEntry ->
                            val id = backStackEntry.arguments?.getInt("id") ?: return@composable
                            CharacterDetailScreen(
                                characterId = id,
                                viewModel = viewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
