package com.example.proyecto_2_programovil

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyecto_2_programovil.ui.theme.VerdeOscuro
import com.example.proyecto_2_programovil.ui.theme.Terracota
import com.example.proyecto_2_programovil.ui.theme.Crema
import com.example.proyecto_2_programovil.ui.theme.Blanco

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CulturaScreen(onVolver: () -> Unit) {
    val culturaItems = DatosTuristicosRepo.culturaList

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Cultura e Identidad", color = Crema, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver", tint = Crema)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = VerdeOscuro)
            )
        },
        containerColor = Crema
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "El Patrimonio Cultural de Santa Rosa",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Terracota,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
            }

            items(culturaItems) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp)),
                    colors = CardDefaults.cardColors(containerColor = Blanco),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = item.titulo,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = VerdeOscuro
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = item.contenido,
                            fontSize = 14.sp,
                            color = VerdeOscuro.copy(alpha = 0.85f)
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = item.detalle,
                            fontSize = 13.sp,
                            fontStyle = FontStyle.Italic,
                            color = Terracota
                        )
                    }
                }
            }
        }
    }
}
