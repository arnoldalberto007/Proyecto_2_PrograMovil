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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyecto_2_programovil.ui.theme.VerdeOscuro
import com.example.proyecto_2_programovil.ui.theme.Terracota
import com.example.proyecto_2_programovil.ui.theme.Crema
import com.example.proyecto_2_programovil.ui.theme.Blanco

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TradicionesScreen(onVolver: () -> Unit) {
    val tradiciones = DatosTuristicosRepo.tradicionesList

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tradiciones y Costumbres", color = Crema, fontWeight = FontWeight.Bold) },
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
                    text = "Costumbres que Identifican al Pueblo Santarrocense",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Terracota,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
            }

            items(tradiciones) { trad ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp)),
                    colors = CardDefaults.cardColors(containerColor = Blanco),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = trad.titulo,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = VerdeOscuro
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = trad.descripcion,
                            fontSize = 14.sp,
                            color = VerdeOscuro.copy(alpha = 0.85f)
                        )
                    }
                }
            }
        }
    }
}
