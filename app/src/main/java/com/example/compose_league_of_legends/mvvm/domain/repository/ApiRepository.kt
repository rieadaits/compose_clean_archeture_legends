package com.example.compose_league_of_legends.mvvm.domain.repository

import com.example.compose_league_of_legends.mvvm.domain.model.ChampionRepositoryModel
import com.skydoves.sandwich.ApiResponse

interface ApiRepository {

    suspend fun getAllChampions(): ApiResponse<ChampionRepositoryModel>

    suspend fun getChampionByName(name: String): ApiResponse<ChampionRepositoryModel>
}