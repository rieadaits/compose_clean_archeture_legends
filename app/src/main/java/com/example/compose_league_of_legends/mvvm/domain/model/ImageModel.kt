package com.example.compose_league_of_legends.mvvm.domain.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ImageModel(
    @SerialName("full")
    val full: String? = "",
    @SerialName("group")
    val group: String? = "",
    @SerialName("h")
    val h: Int? = 0,
    @SerialName("sprite")
    val sprite: String? = "",
    @SerialName("w")
    val w: Int? = 0,
    @SerialName("x")
    val x: Int? = 0,
    @SerialName("y")
    val y: Int? = 0
)