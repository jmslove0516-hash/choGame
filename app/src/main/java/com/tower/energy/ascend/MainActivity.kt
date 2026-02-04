package com.tower.energy.ascend

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.tower.energy.ascend.data.repository.ItemRepository
import com.tower.energy.ascend.ui.MainViewModel
import com.tower.energy.ascend.ui.screens.CombatScreen
import com.tower.energy.ascend.ui.screens.LobbyScreen
import com.tower.energy.ascend.ui.screens.ShopScreen
import com.tower.energy.ascend.ui.theme.TowerEnergyAscendTheme

class MainActivity : ComponentActivity() {
    
    // 수동 의존성 주입 (Hilt 대용)
    private val viewModel: MainViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val app = application as TowerEnergyApp
                val repository = ItemRepository(app.database.itemDao())
                return MainViewModel(repository) as T
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TowerEnergyAscendTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TowerEnergyAppContent(viewModel)
                }
            }
        }
    }
}

@Composable
fun TowerEnergyAppContent(viewModel: MainViewModel) {
    val navController = rememberNavController()
    
    NavHost(navController = navController, startDestination = "lobby") {
        composable("lobby") {
            LobbyScreen(
                onStartGame = { navController.navigate("combat") },
                onOpenShop = { navController.navigate("shop") }
            )
        }
        composable("combat") {
            CombatScreen(
                viewModel = viewModel,
                onEndCombat = { navController.popBackStack() }
            )
        }
        composable("shop") {
            ShopScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
