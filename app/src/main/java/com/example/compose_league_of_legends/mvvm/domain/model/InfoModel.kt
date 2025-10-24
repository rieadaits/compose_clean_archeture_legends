package com.example.compose_league_of_legends.mvvm.domain.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class InfoModel(
    @SerialName("attack")
    val attack: Int? = 0,
    @SerialName("defense")
    val defense: Int? = 0,
    @SerialName("difficulty")
    val difficulty: Int? = 0,
    @SerialName("magic")
    val magic: Int? = 0
)