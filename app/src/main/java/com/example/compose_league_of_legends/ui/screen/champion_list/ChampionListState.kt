package com.example.compose_league_of_legends.ui.screen.champion_list

import com.example.compose_league_of_legends.mvvm.domain.model.ChampionModel

data class ChampionListState(
    val searchText: String = "",
    val champions: List<ChampionModel> = emptyList(),
    val filteredChampions: List<ChampionModel> = emptyList()
)
