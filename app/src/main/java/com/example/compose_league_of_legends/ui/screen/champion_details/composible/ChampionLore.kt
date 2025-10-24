package com.example.compose_league_of_legends.ui.screen.champion_details.composible

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.compose_league_of_legends.ui.theme.Compose_league_of_legendsTheme

@Composable
fun ChampionLore(
    lore: String,
    modifier: Modifier = Modifier
){
    var isExpanded by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = modifier.clickable{
            isExpanded = !isExpanded
        }

    ) {
        Text(
            text = "Lore:",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 4.dp)
        )

        Text(
            text = lore,
            style = MaterialTheme.typography.bodyMedium,
            maxLines = if(isExpanded) Int.MAX_VALUE else 3,
            overflow = TextOverflow.Ellipsis,
            lineHeight = 22.sp,
            modifier = Modifier.animateContentSize()
        )

        Text(
            text = if (isExpanded) "Show less" else "Show more",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ChampionLorePreview(){
    Compose_league_of_legendsTheme {
        ChampionLore(lore = "Lore")
    }
}