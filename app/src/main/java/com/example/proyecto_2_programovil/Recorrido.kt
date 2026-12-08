package com.example.proyecto_2_programovil

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.NavigateBefore
import androidx.compose.material.icons.filled.NavigateNext
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyecto_2_programovil.ui.theme.VerdeOscuro
import com.example.proyecto_2_programovil.ui.theme.Terracota
import com.example.proyecto_2_programovil.ui.theme.Crema
import com.example.proyecto_2_programovil.ui.theme.Dorado
import com.example.proyecto_2_programovil.ui.theme.Blanco

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecorridoScreen(onFinalizar: () -> Unit) {
    val context = LocalContext.current
    val lugares = DatosTuristicosRepo.lugares
    var indiceActual by remember { mutableStateOf(0) }
    val lugarActual = lugares[indiceActual]
    val imageResId = context.resources.getIdentifier(lugarActual.imagenRes, "drawable", context.packageName)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Recorrido Turístico Virtual", color = Crema, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onFinalizar) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver", tint = Crema)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = VerdeOscuro)
            )
        },
        containerColor = Crema
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Indicador de Progreso
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                LinearProgressIndicator(
                    progress = { (indiceActual + 1).toFloat() / lugares.size },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = Terracota,
                    trackColor = Blanco
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Lugar ${indiceActual + 1} de ${lugares.size}",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = VerdeOscuro
                )
            }

            // Tarjeta del Lugar Actual
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(vertical = 16.dp),
                colors = CardDefaults.cardColors(containerColor = Blanco),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Terracota),
                        contentAlignment = Alignment.Center
                    ) {
                        if (imageResId != 0) {
                            Image(
                                painter = painterResource(id = imageResId),
                                contentDescription = lugarActual.nombre,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                        } else {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(
                                    imageVector = Icons.Default.Place,
                                    contentDescription = null,
                                    tint = Crema,
                                    modifier = Modifier.size(48.dp)
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = lugarActual.nombre,
                                    color = Crema,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = lugarActual.nombre,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = VerdeOscuro,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = lugarActual.descripcionDetallada,
                        fontSize = 14.sp,
                        color = VerdeOscuro.copy(alpha = 0.8f),
                        textAlign = TextAlign.Center
                    )
                }
            }

            // Botones de Navegación
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = { if (indiceActual > 0) indiceActual-- },
                    enabled = indiceActual > 0,
                    colors = ButtonDefaults.buttonColors(containerColor = Terracota)
                ) {
                    Icon(Icons.Default.NavigateBefore, contentDescription = null)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Anterior")
                }

                if (indiceActual < lugares.size - 1) {
                    Button(
                        onClick = { indiceActual++ },
                        colors = ButtonDefaults.buttonColors(containerColor = VerdeOscuro)
                    ) {
                        Text("Siguiente")
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(Icons.Default.NavigateNext, contentDescription = null)
                    }
                } else {
                    Button(
                        onClick = onFinalizar,
                        colors = ButtonDefaults.buttonColors(containerColor = Dorado)
                    ) {
                        Text("Finalizar", color = VerdeOscuro, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
