package com.example.proyecto_2_programovil

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
import com.example.proyecto_2_programovil.ui.theme.Blanco

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TurismoScreen(
    onVolverMenu: () -> Unit,
    onNavegar: (String) -> Unit = {},
    onVerDetalle: (Int) -> Unit,
    onIrMapa: (String) -> Unit,
    onAbrirDrawer: (() -> Unit)? = null
) {
    val context = LocalContext.current
    var searchQuery by remember { mutableStateOf("") }
    var favoritosState by remember { mutableStateOf(GestorFavoritos.obtenerFavoritos(context)) }

    val lugaresFiltrados = remember(searchQuery) {
        if (searchQuery.isBlank()) {
            DatosTuristicosRepo.lugares
        } else {
            DatosTuristicosRepo.lugares.filter {
                it.nombre.contains(searchQuery, ignoreCase = true) ||
                        it.descripcionCorta.contains(searchQuery, ignoreCase = true)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBarConMenu(
                titulo = "Turismo - Santa Rosa",
                onVolver = onVolverMenu,
                onAbrirDrawer = onAbrirDrawer,
                onNavegar = onNavegar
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
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Buscar lugar turístico...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = VerdeOscuro) },
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = VerdeOscuro,
                    unfocusedBorderColor = Terracota,
                    focusedContainerColor = Blanco,
                    unfocusedContainerColor = Blanco
                ),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(lugaresFiltrados) { lugar ->
                    val esFav = favoritosState.contains(lugar.id)
                    val imageResId = context.resources.getIdentifier(lugar.imagenRes, "drawable", context.packageName)

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp)),
                        colors = CardDefaults.cardColors(containerColor = Blanco),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column {
                            if (imageResId != 0) {
                                Image(
                                    painter = painterResource(id = imageResId),
                                    contentDescription = lugar.nombre,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(160.dp),
                                    contentScale = ContentScale.Crop
                                )
                            } else {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(140.dp)
                                        .background(Terracota),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Icon(
                                            imageVector = Icons.Default.Place,
                                            contentDescription = null,
                                            tint = Crema,
                                            modifier = Modifier.size(40.dp)
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = lugar.nombre,
                                            color = Crema,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }

                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = lugar.nombre,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = VerdeOscuro,
                                        modifier = Modifier.weight(1f)
                                    )
                                    IconButton(onClick = {
                                        GestorFavoritos.toggleFavorito(context, lugar.id)
                                        favoritosState = GestorFavoritos.obtenerFavoritos(context)
                                    }) {
                                        Icon(
                                            imageVector = if (esFav) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                            contentDescription = "Favorito",
                                            tint = Terracota
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = lugar.descripcionCorta,
                                    fontSize = 14.sp,
                                    color = VerdeOscuro.copy(alpha = 0.8f)
                                )

                                Spacer(modifier = Modifier.height(12.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.End
                                ) {
                                    OutlinedButton(
                                        onClick = { onIrMapa(lugar.ubicacionQuery.ifBlank { lugar.nombre }) },
                                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Terracota)
                                    ) {
                                        Icon(Icons.Default.Place, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Cómo llegar")
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Button(
                                        onClick = { onVerDetalle(lugar.id) },
                                        colors = ButtonDefaults.buttonColors(containerColor = VerdeOscuro)
                                    ) {
                                        Text("Ver más", color = Crema)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
