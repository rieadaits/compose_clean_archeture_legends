package com.example.compose_league_of_legends.ui.screen.champion_details.composible

import androidx.compose.foundation.layout.size
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.compose_league_of_legends.mvvm.data.repository.ApiRepositoryImpl
import com.example.compose_league_of_legends.mvvm.domain.model.ChampionModel
import com.example.compose_league_of_legends.ui.theme.Compose_league_of_legendsTheme

@Composable
fun ChampionHeader(
    champion: ChampionModel,
    modifier: Modifier = Modifier
){
    ListItem(
        modifier = modifier,
        headlineContent = {
            Text(
                text = champion.name ?: "",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
            )
        },
        supportingContent = {
            Text(
                text = champion.tags.firstOrNull() ?: ""
            )
        },
        leadingContent = {
            AsyncImage(
                model = ApiRepositoryImpl.imageSquareUrl+"${champion.name}.png",
                contentDescription = null,
                modifier = Modifier.size(30.dp)
            )
        },
        trailingContent = {
            Text(
                text = champion.title ?: "",
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleMedium
            )
        }
    )
}


@Preview(showBackground = true)
@Composable
private fun ChampionHeaderPreview(){
    Compose_league_of_legendsTheme {
        ChampionHeader(
            champion = ChampionModel(
                name = "Ahri",
                title = "the Nine-Tailed Fox",
                tags = listOf("Mage"),

            )

        )
    }

}