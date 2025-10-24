package com.example.compose_league_of_legends.ui.screen.champion_details.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.compose_league_of_legends.mvvm.domain.model.ChampionModel
import com.example.compose_league_of_legends.mvvm.domain.repository.ApiRepository
import com.example.compose_league_of_legends.ui.util.ChampionDetails
import com.skydoves.sandwich.onSuccess
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChampionDetailsViewModel @Inject constructor(
    private val apiRepository: ApiRepository,
    private val saveStateHandle: SavedStateHandle
)   : ViewModel() {

    var champion = mutableStateOf<ChampionModel?>(null)

    init {
        val args = saveStateHandle.toRoute<ChampionDetails>()

        viewModelScope.launch {
            apiRepository.getChampionByName(args.name)
                .onSuccess {
                    champion.value = data.champion.values.firstOrNull()
                }
        }
    }

}