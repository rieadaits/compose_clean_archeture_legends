package com.example.compose_league_of_legends.ui.screen.champion_details

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.compose_league_of_legends.mvvm.data.repository.ApiRepositoryImpl
import com.example.compose_league_of_legends.mvvm.domain.model.ChampionModel
import com.example.compose_league_of_legends.ui.screen.champion_details.composible.ChampionHeader
import com.example.compose_league_of_legends.ui.screen.champion_details.composible.ChampionLore
import com.example.compose_league_of_legends.ui.screen.champion_details.composible.ChampionPassive
import com.example.compose_league_of_legends.ui.screen.champion_details.composible.ChampionSpell

@Composable
fun ChampionDetailsScreen(champion: ChampionModel) {
    Scaffold { innerPadding ->
        LazyColumn(
            contentPadding = innerPadding
        ) {

            item {
                AsyncImage(
                    model = ApiRepositoryImpl.imageSplashUrl+"${champion.name}_0.jpg",
                    contentDescription = null,
                    contentScale = ContentScale.FillWidth,
                    modifier = Modifier.fillMaxWidth().height(200.dp)
                )

                ChampionHeader(
                    champion = champion,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )

                ChampionLore(
                    lore = champion.lore ?: "",
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )

                ChampionPassive(
                    passive = champion.passive,
                    modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp)
                )

                champion.spells.forEach { spell->
                    ChampionSpell(
                        spell = spell,
                        modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp)
                    )

                }
            }

        }

    }
}