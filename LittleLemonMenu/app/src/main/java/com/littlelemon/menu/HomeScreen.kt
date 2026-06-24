package com.littlelemon.menu

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {
    var searchPhrase by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }

    val sampleMenu = remember { ProductsWarehouse.rawMenu }

    val filteredItems = sampleMenu.filter {
        (selectedCategory == "All" || it.category.equals(selectedCategory, ignoreCase = true)) &&
        (searchPhrase.isBlank() || it.title.contains(searchPhrase, ignoreCase = true))
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Little Lemon", style = MaterialTheme.typography.h4)
            Text("Chicago", style = MaterialTheme.typography.h5)
            Text("We are a family owned Mediterranean restaurant...")
            Spacer(modifier = Modifier.height(10.dp))
            
            TextField(
                value = searchPhrase,
                onValueChange = { searchPhrase = it },
                label = { Text("Search Phrase") },
                modifier = Modifier.fillMaxWidth()
            )
        }

        Row(modifier = Modifier.fillMaxWidth().padding(8.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
            listOf("All", "Food", "Drinks", "Dessert").forEach { category ->
                Button(onClick = { selectedCategory = category }) {
                    Text(category)
                }
            }
        }

        LazyColumn {
            items(filteredItems) { item ->
                Row(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column {
                        Text(item.title, style = MaterialTheme.typography.h6)
                        Text("$${item.price}")
                    }
                }
                Divider()
            }
        }
    }
}
