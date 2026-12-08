package com.example.proyecto_2_programovil

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyecto_2_programovil.ui.theme.VerdeOscuro
import com.example.proyecto_2_programovil.ui.theme.Terracota
import com.example.proyecto_2_programovil.ui.theme.Crema
import com.example.proyecto_2_programovil.ui.theme.Dorado
import com.example.proyecto_2_programovil.ui.theme.Blanco

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleLugarScreen(
    lugarId: Int,
    onVolver: () -> Unit,
    onIrMapa: (String) -> Unit
) {
    val context = LocalContext.current
    val lugar = DatosTuristicosRepo.lugares.find { it.id == lugarId } ?: DatosTuristicosRepo.lugares.first()
    val imageResId = context.resources.getIdentifier(lugar.imagenRes, "drawable", context.packageName)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(lugar.nombre, color = Crema, fontWeight = FontWeight.Bold) },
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                // Imagen o Encabezado
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    colors = CardDefaults.cardColors(containerColor = Terracota)
                ) {
                    if (imageResId != 0) {
                        Image(
                            painter = painterResource(id = imageResId),
                            contentDescription = lugar.nombre,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(
                                    imageVector = Icons.Default.Place,
                                    contentDescription = null,
                                    tint = Crema,
                                    modifier = Modifier.size(56.dp)
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = lugar.nombre,
                                    color = Crema,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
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
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Descripción Detallada",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Terracota
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = lugar.descripcionDetallada,
                            fontSize = 15.sp,
                            color = VerdeOscuro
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
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Historia",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Terracota
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = lugar.historia,
                            fontSize = 15.sp,
                            color = VerdeOscuro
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
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Recomendaciones para Visitar",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Terracota
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = lugar.recomendaciones,
                            fontSize = 15.sp,
                            color = VerdeOscuro
                        )
                    }
                }
            }

            item {
                Button(
                    onClick = { onIrMapa(lugar.nombre) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Dorado),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.Place, contentDescription = null, tint = VerdeOscuro)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Cómo llegar a ${lugar.nombre}", color = VerdeOscuro, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
