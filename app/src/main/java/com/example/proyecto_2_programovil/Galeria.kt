package com.example.proyecto_2_programovil

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Image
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
import com.example.proyecto_2_programovil.ui.theme.Blanco

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GaleriaScreen(onVolver: () -> Unit) {
    val context = LocalContext.current
    val itemsGaleria = DatosTuristicosRepo.galeriaList
    var itemSeleccionado by remember { mutableStateOf<GaleriaItem?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Galería Fotográfica", color = Crema, fontWeight = FontWeight.Bold) },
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
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(16.dp)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Text(
                    text = "Explora las fotografías de Santa Rosa de Copán",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Terracota,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(itemsGaleria) { item ->
                        val imageResId = context.resources.getIdentifier(item.imagenRes, "drawable", context.packageName)

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(170.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .clickable { itemSeleccionado = item },
                            colors = CardDefaults.cardColors(containerColor = Blanco),
                            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                        ) {
                            Column(
                                modifier = Modifier.fillMaxSize()
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .weight(1f)
                                        .background(Terracota.copy(alpha = 0.2f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (imageResId != 0) {
                                        Image(
                                            painter = painterResource(id = imageResId),
                                            contentDescription = item.titulo,
                                            modifier = Modifier.fillMaxSize(),
                                            contentScale = ContentScale.Crop
                                        )
                                    } else {
                                        Icon(
                                            imageVector = Icons.Default.Image,
                                            contentDescription = null,
                                            tint = Terracota,
                                            modifier = Modifier.size(36.dp)
                                        )
                                    }
                                }

                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(8.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = item.titulo,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = VerdeOscuro,
                                        maxLines = 1,
                                        textAlign = TextAlign.Center
                                    )
                                    Text(
                                        text = item.categoria,
                                        fontSize = 11.sp,
                                        color = Terracota,
                                        maxLines = 1
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Vista en Pantalla Completa si hay un elemento seleccionado
            if (itemSeleccionado != null) {
                val selectedResId = context.resources.getIdentifier(itemSeleccionado!!.imagenRes, "drawable", context.packageName)

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(VerdeOscuro.copy(alpha = 0.95f))
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(360.dp)
                                .clip(RoundedCornerShape(20.dp)),
                            colors = CardDefaults.cardColors(containerColor = Blanco)
                        ) {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .weight(1f)
                                        .background(Terracota.copy(alpha = 0.2f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (selectedResId != 0) {
                                        Image(
                                            painter = painterResource(id = selectedResId),
                                            contentDescription = itemSeleccionado!!.titulo,
                                            modifier = Modifier.fillMaxSize(),
                                            contentScale = ContentScale.Crop
                                        )
                                    } else {
                                        Icon(
                                            imageVector = Icons.Default.Image,
                                            contentDescription = null,
                                            tint = Terracota,
                                            modifier = Modifier.size(72.dp)
                                        )
                                    }
                                }

                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = itemSeleccionado!!.titulo,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = VerdeOscuro
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = itemSeleccionado!!.descripcion,
                                        fontSize = 13.sp,
                                        color = VerdeOscuro.copy(alpha = 0.8f),
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        Button(
                            onClick = { itemSeleccionado = null },
                            colors = ButtonDefaults.buttonColors(containerColor = Terracota)
                        ) {
                            Icon(Icons.Default.Close, contentDescription = null, tint = Crema)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Cerrar", color = Crema, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
