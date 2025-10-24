package com.example.compose_league_of_legends

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.compose_league_of_legends.ui.screen.champion_details.ChampionDetailsScreen
import com.example.compose_league_of_legends.ui.screen.champion_details.viewmodel.ChampionDetailsViewModel
import com.example.compose_league_of_legends.ui.screen.champion_list.ChampionListScreen
import com.example.compose_league_of_legends.ui.screen.viewmodel.ChampionListViewModel
import com.example.compose_league_of_legends.ui.theme.Compose_league_of_legendsTheme
import com.example.compose_league_of_legends.ui.util.ChampionDetails
import com.example.compose_league_of_legends.ui.util.ChampionList
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Compose_league_of_legendsTheme {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = ChampionList){
                    composable<ChampionList>{
                        val viewModel = hiltViewModel<ChampionListViewModel>()
                        val state by viewModel.state.collectAsStateWithLifecycle()
                        ChampionListScreen(
                            state = state,
                            onValueChange = viewModel::onSearchNewText,
                            navigate = { name ->
                                navController.navigate(ChampionDetails(name = name))
                            }
                        )
                    }

                    composable <ChampionDetails>{
                        val viewModel = hiltViewModel<ChampionDetailsViewModel>()
                        viewModel.champion.value?.let {
                            ChampionDetailsScreen(it )
                        }

                    }
                }
            }
        }
    }
}