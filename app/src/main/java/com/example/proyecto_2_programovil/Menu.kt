package com.example.proyecto_2_programovil

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyecto_2_programovil.ui.theme.VerdeOscuro
import com.example.proyecto_2_programovil.ui.theme.Terracota
import com.example.proyecto_2_programovil.ui.theme.Crema
import com.example.proyecto_2_programovil.ui.theme.Dorado
import com.example.proyecto_2_programovil.ui.theme.Blanco

data class OpcionMenu(
    val titulo: String,
    val icono: ImageVector,
    val ruta: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarConMenu(
    titulo: String,
    onVolver: (() -> Unit)? = null,
    onAbrirDrawer: (() -> Unit)? = null,
    onNavegar: (String) -> Unit
) {
    var menuExpandido by remember { mutableStateOf(false) }

    TopAppBar(
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = titulo,
                    color = Crema,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f, fill = false)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Box(
                    modifier = Modifier
                        .width(1.5.dp)
                        .height(18.dp)
                        .background(Crema.copy(alpha = 0.6f))
                )
            }
        },
        navigationIcon = {
            if (onVolver != null) {
                IconButton(onClick = onVolver) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Volver", tint = Crema)
                }
            } else if (onAbrirDrawer != null) {
                IconButton(onClick = onAbrirDrawer) {
                    Icon(Icons.Default.Menu, contentDescription = "Menú Deslizable", tint = Crema)
                }
            }
        },
        actions = {
            // Botón Inicio (Icono + Texto "Inicio")
            TextButton(
                onClick = { onNavegar("inicio") },
                contentPadding = PaddingValues(horizontal = 2.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = null,
                    tint = Crema,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(2.dp))
                Text(
                    text = "Inicio",
                    color = Crema,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Separador vertical
            Box(
                modifier = Modifier
                    .width(1.5.dp)
                    .height(18.dp)
                    .background(Crema.copy(alpha = 0.6f))
            )

            // Botón Lugares (Icono GPS + Texto "Lugares")
            TextButton(
                onClick = { onNavegar("turismo") },
                contentPadding = PaddingValues(horizontal = 2.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Place,
                    contentDescription = null,
                    tint = Crema,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(2.dp))
                Text(
                    text = "Lugares",
                    color = Crema,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Separador vertical
            Box(
                modifier = Modifier
                    .width(1.5.dp)
                    .height(18.dp)
                    .background(Crema.copy(alpha = 0.6f))
            )

            // Botón directo a Favoritos
            IconButton(
                onClick = { onNavegar("favoritos") },
                modifier = Modifier.size(30.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "Favoritos",
                    tint = Crema,
                    modifier = Modifier.size(16.dp)
                )
            }

            // Separador vertical
            Box(
                modifier = Modifier
                    .width(1.5.dp)
                    .height(18.dp)
                    .background(Crema.copy(alpha = 0.6f))
            )

            // Botón del Menú Desplegable con todas las opciones
            IconButton(
                onClick = { menuExpandido = true },
                modifier = Modifier.size(30.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = "Todas las opciones",
                    tint = Crema,
                    modifier = Modifier.size(16.dp)
                )
            }

            DropdownMenu(
                expanded = menuExpandido,
                onDismissRequest = { menuExpandido = false },
                modifier = Modifier
                    .background(VerdeOscuro)
                    .padding(vertical = 4.dp)
            ) {
                val opciones = listOf(
                    "Inicio" to "inicio",
                    "Turismo (Lugares)" to "turismo",
                    "Eventos" to "eventos",
                    "Cultura" to "cultura",
                    "Tradiciones" to "tradiciones",
                    "Gastronomía" to "gastronomia",
                    "Galería" to "galeria",
                    "Mapa" to "mapa",
                    "Favoritos" to "favoritos",
                    "Acerca de" to "creditos"
                )

                opciones.forEach { (nombre, ruta) ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                            .clickable {
                                menuExpandido = false
                                onNavegar(ruta)
                            },
                        shape = RoundedCornerShape(8.dp),
                        color = VerdeOscuro,
                        border = BorderStroke(1.5.dp, Terracota)
                    ) {
                        Box(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = nombre,
                                color = Crema,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = VerdeOscuro)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(
    onNavegar: (String) -> Unit,
    onAbrirDrawer: (() -> Unit)? = null
) {
    val context = LocalContext.current
    val panoramaResId = context.resources.getIdentifier("santa_rosa_panorama", "drawable", context.packageName)

    val opciones = listOf(
        OpcionMenu("Inicio", Icons.Default.Home, "inicio"),
        OpcionMenu("Turismo", Icons.Default.Place, "turismo"),
        OpcionMenu("Eventos", Icons.Default.Event, "eventos"),
        OpcionMenu("Cultura", Icons.Default.MenuBook, "cultura"),
        OpcionMenu("Tradiciones", Icons.Default.Celebration, "tradiciones"),
        OpcionMenu("Gastronomía", Icons.Default.Restaurant, "gastronomia"),
        OpcionMenu("Galería", Icons.Default.PhotoLibrary, "galeria"),
        OpcionMenu("Mapa", Icons.Default.Map, "mapa"),
        OpcionMenu("Favoritos", Icons.Default.Favorite, "favoritos"),
        OpcionMenu("Acerca de", Icons.Default.Info, "creditos")
    )

    Scaffold(
        topBar = {
            TopAppBarConMenu(
                titulo = "Descubre Santa Rosa",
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
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = VerdeOscuro),
                border = BorderStroke(2.dp, Dorado),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "Descubre Santa Rosa",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Crema
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Historia, cultura y tradición",
                        fontSize = 13.sp,
                        color = Dorado
                    )
                    if (panoramaResId != 0) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Image(
                            painter = painterResource(id = panoramaResId),
                            contentDescription = "Santa Rosa Panorama",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(170.dp)
                                .clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(opciones) { opcion ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onNavegar(opcion.ruta) },
                        colors = CardDefaults.cardColors(containerColor = Blanco),
                        border = BorderStroke(2.dp, Terracota),
                        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = opcion.icono,
                                contentDescription = opcion.titulo,
                                tint = Terracota,
                                modifier = Modifier.size(32.dp)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = opcion.titulo,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = VerdeOscuro,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }
    }
}
