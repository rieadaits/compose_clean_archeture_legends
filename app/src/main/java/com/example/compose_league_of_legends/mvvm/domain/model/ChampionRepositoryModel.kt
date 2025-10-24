package com.example.compose_league_of_legends.mvvm.domain.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ChampionRepositoryModel(
    @SerialName("data")
    val champion: Map<String, ChampionModel> = emptyMap(),
    @SerialName("format")
    val format: String? = "",
    @SerialName("type")
    val type: String? = "",
    @SerialName("version")
    val version: String? = ""
)

fun Map<String, ChampionModel>.toChampionList(): List<ChampionModel> =
    this.values.toList()