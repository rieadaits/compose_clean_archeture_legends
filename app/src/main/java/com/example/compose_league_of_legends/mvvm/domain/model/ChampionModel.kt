package com.example.compose_league_of_legends.mvvm.domain.model


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ChampionModel(
    @SerialName("allytips")
    val allytips: List<String>? = listOf(),
    @SerialName("blurb")
    val blurb: String? = "",
    @SerialName("enemytips")
    val enemytips: List<String>? = listOf(),
    @SerialName("id")
    val id: String? = "",
    @SerialName("image")
    val image: ImageModel? = ImageModel(),
    @SerialName("info")
    val info: InfoModel? = InfoModel(),
    @SerialName("key")
    val key: String? = "",
    @SerialName("lore")
    val lore: String? = "",
    @SerialName("name")
    val name: String? = "",
    @SerialName("partype")
    val partype: String? = "",
    @SerialName("passive")
    val passive: PassiveModel = PassiveModel(),
    @SerialName("spells")
    val spells: List<SpellModel> = emptyList(),
    @SerialName("tags")
    val tags: List<String> = emptyList(),
    @SerialName("title")
    val title: String? = ""
)