package com.example.proyecto_2_programovil

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyecto_2_programovil.ui.theme.VerdeOscuro
import com.example.proyecto_2_programovil.ui.theme.Terracota
import com.example.proyecto_2_programovil.ui.theme.Crema
import com.example.proyecto_2_programovil.ui.theme.Dorado
import com.example.proyecto_2_programovil.ui.theme.Blanco

@Composable
fun BotonTipoBox(
    modifier: Modifier = Modifier,
    titulo: String,
    icono: ImageVector,
    colorFondo: Color = Terracota,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .height(80.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(colorFondo)
            .clickable(onClick = onClick)
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icono,
                contentDescription = titulo,
                tint = Crema,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = titulo,
                color = Crema,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InicioScreen(
    onVolverMenu: () -> Unit,
    onNavegar: (String) -> Unit,
    onAbrirDrawer: (() -> Unit)? = null
) {
    Scaffold(
        topBar = {
            TopAppBarConMenu(
                titulo = "Inicio - Descubre Santa Rosa",
                onVolver = onVolverMenu,
                onAbrirDrawer = onAbrirDrawer,
                onNavegar = onNavegar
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
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    colors = CardDefaults.cardColors(containerColor = VerdeOscuro),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        contentAlignment = Alignment.BottomStart
                    ) {
                        Column {
                            Text(
                                text = "¡Bienvenidos a la Sultana de Occidente!",
                                color = Dorado,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Santa Rosa de Copán, Honduras",
                                color = Crema,
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }

            item {
                Text(
                    text = "Acceso Rápido",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = VerdeOscuro,
                    modifier = Modifier.padding(vertical = 2.dp)
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    BotonTipoBox(
                        modifier = Modifier.weight(1f),
                        titulo = "Turismo",
                        icono = Icons.Default.Place,
                        colorFondo = Terracota,
                        onClick = { onNavegar("turismo") }
                    )
                    BotonTipoBox(
                        modifier = Modifier.weight(1f),
                        titulo = "Recorrido",
                        icono = Icons.Default.DirectionsWalk,
                        colorFondo = VerdeOscuro,
                        onClick = { onNavegar("recorrido") }
                    )
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    BotonTipoBox(
                        modifier = Modifier.weight(1f),
                        titulo = "Eventos",
                        icono = Icons.Default.Event,
                        colorFondo = VerdeOscuro,
                        onClick = { onNavegar("eventos") }
                    )
                    BotonTipoBox(
                        modifier = Modifier.weight(1f),
                        titulo = "Mapa",
                        icono = Icons.Default.Map,
                        colorFondo = Terracota,
                        onClick = { onNavegar("mapa") }
                    )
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
                            text = "Breve Historia y Tradición",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Terracota
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Santa Rosa de Copán es una ciudad colonial llena de historia, famosa por su arquitectura bien conservada, su aromático café de altura, la producción de puros de tabaco de clase mundial y su cálida hospitalidad.",
                            fontSize = 14.sp,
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
                            text = "Importancia Histórica y Cultural",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Terracota
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Fue declarada Monumento Nacional en 1991. Su centro histórico destaca por sus calles empedradas, casas de adobe y tejas rojas que reflejan el esplendor de la época colonial y republicana de Honduras.",
                            fontSize = 14.sp,
                            color = VerdeOscuro
                        )
                    }
                }
            }
        }
    }
}
