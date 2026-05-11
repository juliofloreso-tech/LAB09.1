package com.example.myapplication

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun ScreenRecipes(servicio: RecipeApiService) {

    var lista by remember {
        mutableStateOf(listOf<Recipe>())
    }

    LaunchedEffect(Unit) {

        lista = servicio.getRecipes().recipes
    }

    LazyColumn {

        items(lista) { item ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {

                Column {

                    AsyncImage(
                        model = item.image,
                        contentDescription = item.name,

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(220.dp)
                    )

                    Text(
                        text = item.name,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(8.dp)
                    )

                    Text(
                        text = "Cocina: ${item.cuisine}",
                        modifier = Modifier.padding(8.dp)
                    )

                    Text(
                        text = "Rating: ${item.rating}",
                        modifier = Modifier.padding(8.dp)
                    )

                    Text(
                        text = "Tiempo: ${item.cookTimeMinutes} min",
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }
        }
    }
}