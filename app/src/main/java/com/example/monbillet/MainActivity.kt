package com.example.monbillet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.monbillet.ui.screens.CheckoutRoute
import com.example.monbillet.ui.screens.SearchScreen
import com.example.monbillet.ui.theme.MonBilletTheme
import com.example.monbillet.viewmodel.SearchViewModel
import com.example.monbillet.ui.screens.SelectedOfferHolder

class MainActivity : ComponentActivity() {

    private val searchViewModel by viewModels<SearchViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MonBilletTheme {
                val navController = rememberNavController()
                Surface(color = MaterialTheme.colorScheme.background) {
                    NavHost(navController = navController, startDestination = "search") {
                        composable("search") {
                            SearchScreen(
                                viewModel = searchViewModel,
                                onOfferClick = { offer ->
                                    SelectedOfferHolder.selected = offer
                                    navController.navigate("checkout")
                                }
                            )
                        }
                        composable("checkout") {
                            CheckoutRoute(
                                offer = SelectedOfferHolder.selected,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
