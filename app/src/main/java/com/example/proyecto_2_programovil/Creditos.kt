package com.example.proyecto_2_programovil

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyecto_2_programovil.ui.theme.VerdeOscuro
import com.example.proyecto_2_programovil.ui.theme.Terracota
import com.example.proyecto_2_programovil.ui.theme.Crema
import com.example.proyecto_2_programovil.ui.theme.Blanco

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreditosScreen(onVolver: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Acerca de y Créditos", color = Crema, fontWeight = FontWeight.Bold) },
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
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Terracota),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = Crema,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Descubre Santa Rosa",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Crema
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "La Sultana de Occidente • Historia, cultura y tradición",
                            fontSize = 13.sp,
                            color = Crema.copy(alpha = 0.9f),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Blanco),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(
                            text = "Descripción de la Aplicación",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Terracota
                        )
                        Text(
                            text = "Aplicación turística desarrollada para promover la historia, cultura, tradiciones y atractivos turísticos de Santa Rosa de Copán, Honduras.",
                            fontSize = 14.sp,
                            color = VerdeOscuro
                        )

                        Divider(color = Crema)

                        InfoFila(titulo = "Alumno", valor = "Arnold Gerardo Alberto Alvarado")
                        InfoFila(titulo = "Asignatura", valor = "Programación Móvil")
                        InfoFila(titulo = "Catedrático", valor = "Ing. José Israel")
                        InfoFila(titulo = "Universidad", valor = "Universidad Cristiana Evangélica Nuevo Milenio (UCENM)")
                        InfoFila(titulo = "Año", valor = "2026")
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Blanco),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = "Créditos y Fuentes",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Terracota
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "• Información turística e histórica verificada de Santa Rosa de Copán.\n• Música: Corrido a Santa Rosa de Copán (musicalizado por el ingeniero Enrique Bueso Arias y declarado himno de la ciudad en 1986).\n• Fotografías y recursos multimedia locales.",
                            fontSize = 14.sp,
                            color = VerdeOscuro
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun InfoFila(titulo: String, valor: String) {
    Column {
        Text(text = titulo, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Terracota)
        Spacer(modifier = Modifier.height(2.dp))
        Text(text = valor, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = VerdeOscuro)
    }
}
