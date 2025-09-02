package com.pjsoft.newsapp
import androidx.annotation.experimental.Experimental
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoticiasScreen(modifier: Modifier = Modifier) {
    var search by remember { mutableStateOf("") }
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Noticias", "Eventos", "Clima")

    Scaffold(
        topBar = {
            Column(modifier.padding(16.dp)) {
                TopAppBar(
                    title = {
                        TextField(
                            value = search,
                            onValueChange = { search = it },
                            placeholder = { Text("Buscar") },
                            leadingIcon = {
                                Icon(Icons.Default.Home, contentDescription = null)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color.Transparent),
                            singleLine = true,
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent
                            )
                        )
                    },
                    modifier = Modifier.height(80.dp)
                )
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    tabs.forEachIndexed { i, tab ->
                        val selected = i == selectedTab
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .padding(end = 24.dp)
                                .clickable(enabled = i == 0) { selectedTab = i }
                        ) {
                            Text(
                                text = tab,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                                color = if (selected) Color.Black else Color.LightGray,
                                fontSize = 22.sp,
                            )
                            if (selected) {
                                Box(
                                    Modifier
                                        .height(3.dp)
                                        .width(40.dp)
                                        .background(Color(0xFF6C63FF), RoundedCornerShape(2.dp))
                                )
                            }
                        }
                    }
                }
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding).padding(16.dp)) {
            Text("Últimas noticias", fontWeight = FontWeight.Bold, fontSize = 22.sp)
            Spacer(Modifier.height(12.dp))
            LazyRow {
                items(3) { idx ->
                    NewsCard(
                        title = "Ejemplo de noticia $idx",
                        date = "febrero 08 – 2024",
                        modifier = Modifier
                            .width(220.dp)
                            .height(120.dp)
                            .padding(end = 12.dp)
                    )
                }
            }
            Spacer(Modifier.height(24.dp))
            Text("Alrededor del mundo", fontWeight = FontWeight.Bold, fontSize = 22.sp)
            Spacer(Modifier.height(12.dp))
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.height(320.dp),
                contentPadding = PaddingValues(4.dp)
            ) {
                items(4) { idx ->
                    NewsGridCard(
                        title = "Noticia $idx",
                        modifier = Modifier
                            .padding(8.dp)
                            .height(140.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun NewsCard(title: String, date: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(24.dp))
            .background(Color(0xFF6C63FF))
            .padding(16.dp)
    ) {
        Column {
            Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(Modifier.height(8.dp))
            Text(date, color = Color.White, fontSize = 14.sp)
        }
    }
}

@Composable
fun NewsGridCard(title: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFFD3D3D3)),
        contentAlignment = Alignment.BottomStart
    ) {
        // Espacio reservado para imagen
        Box(
            Modifier
                .fillMaxSize()
                .background(Color.Gray)
        )
        Text(
            title,
            modifier = Modifier
                .padding(12.dp),
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )
    }
}
