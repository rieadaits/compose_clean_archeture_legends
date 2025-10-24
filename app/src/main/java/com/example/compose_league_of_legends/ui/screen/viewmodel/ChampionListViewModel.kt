package com.example.compose_league_of_legends.ui.screen.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.compose_league_of_legends.mvvm.domain.model.toChampionList
import com.example.compose_league_of_legends.mvvm.domain.repository.ApiRepository
import com.example.compose_league_of_legends.ui.screen.champion_list.ChampionListState
import com.skydoves.sandwich.ktor.statusCode
import com.skydoves.sandwich.message
import com.skydoves.sandwich.onError
import com.skydoves.sandwich.onException
import com.skydoves.sandwich.onFailure
import com.skydoves.sandwich.onSuccess
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChampionListViewModel @Inject constructor(
    private val apiRepository: ApiRepository
) : ViewModel() {

    private val _state = MutableStateFlow(ChampionListState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            apiRepository.getAllChampions()
                .onSuccess {
                    // Correctly update the state
                    _state.update { currentState ->

                        currentState.copy(
                            champions = data.champion.toChampionList()
                        )
                    }
                }
                .onError {
                    // 'this' refers to the ApiResponse.Failure.Error object
                    Log.e(
                        "ChampionListViewModel",
                        "API Error - Status: ${this.statusCode}, Response: ${this.message()}"
                    )
                }
                .onFailure {
                    // 'this' refers to the Throwable
                    Log.e("ChampionListViewModel", "API Failure - Message: ${this.message()}")
                }
                .onException {
                    Log.d("ChampionListViewModel", "calling exception")
                }
        }
    }

    fun onSearchNewText(text: String) {
        _state.update {
            it.copy(
                searchText = text,
                filteredChampions = it.champions.filter { champion ->
                    champion.name?.contains(text, ignoreCase = true) == true
                }
            )
        }
    }


}