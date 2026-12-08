package com.example.proyecto_2_programovil

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyecto_2_programovil.ui.theme.Proyecto_2_PrograMovilTheme
import com.example.proyecto_2_programovil.ui.theme.VerdeOscuro
import com.example.proyecto_2_programovil.ui.theme.Terracota
import com.example.proyecto_2_programovil.ui.theme.Crema
import com.example.proyecto_2_programovil.ui.theme.Dorado
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Proyecto_2_PrograMovilTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Crema
                ) {
                    AppNavegacion()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavegacion() {
    var pantallaActual by remember { mutableStateOf("bienvenida") }
    var lugarIdDetalle by remember { mutableStateOf(1) }
    var lugarMapaInicial by remember { mutableStateOf<String?>(null) }

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    fun abrirDrawer() {
        scope.launch { drawerState.open() }
    }

    BackHandler(enabled = pantallaActual != "bienvenida") {
        if (drawerState.isOpen) {
            scope.launch { drawerState.close() }
        } else {
            when (pantallaActual) {
                "menu" -> pantallaActual = "bienvenida"
                "detalle", "mapa" -> pantallaActual = "turismo"
                else -> pantallaActual = "menu"
            }
        }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = pantallaActual != "bienvenida",
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = VerdeOscuro,
                drawerContentColor = Crema
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Terracota)
                        .padding(20.dp)
                ) {
                    Column {
                        Text("Descubre Santa Rosa", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Crema)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text("La Sultana de Occidente", fontSize = 13.sp, color = Dorado)
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))

                val opcionesMenu = listOf(
                    Triple("Inicio", Icons.Default.Home, "inicio"),
                    Triple("Turismo", Icons.Default.Place, "turismo"),
                    Triple("Eventos", Icons.Default.Event, "eventos"),
                    Triple("Cultura", Icons.Default.MenuBook, "cultura"),
                    Triple("Tradiciones", Icons.Default.Celebration, "tradiciones"),
                    Triple("Gastronomía", Icons.Default.Restaurant, "gastronomia"),
                    Triple("Galería", Icons.Default.PhotoLibrary, "galeria"),
                    Triple("Mapa", Icons.Default.Map, "mapa"),
                    Triple("Favoritos", Icons.Default.Favorite, "favoritos"),
                    Triple("Acerca de", Icons.Default.Info, "creditos")
                )

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    items(opcionesMenu) { (nombre, icono, ruta) ->
                        val esSeleccionado = pantallaActual == ruta
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp)
                                .clickable {
                                    pantallaActual = ruta
                                    scope.launch { drawerState.close() }
                                },
                            shape = RoundedCornerShape(12.dp),
                            color = if (esSeleccionado) Terracota else VerdeOscuro,
                            border = BorderStroke(1.5.dp, Terracota)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = icono,
                                    contentDescription = nombre,
                                    tint = Crema,
                                    modifier = Modifier.size(22.dp)
                                )
                                Spacer(modifier = Modifier.width(14.dp))
                                Text(
                                    text = nombre,
                                    color = Crema,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    ) {
        when (pantallaActual) {
            "bienvenida" -> {
                BienvenidaScreen(
                    onExplorarClick = { pantallaActual = "menu" }
                )
            }
            "menu" -> {
                MenuScreen(
                    onNavegar = { ruta -> pantallaActual = ruta },
                    onAbrirDrawer = { abrirDrawer() }
                )
            }
            "inicio" -> {
                InicioScreen(
                    onVolverMenu = { pantallaActual = "menu" },
                    onNavegar = { ruta -> pantallaActual = ruta },
                    onAbrirDrawer = { abrirDrawer() }
                )
            }
            "turismo" -> {
                TurismoScreen(
                    onVolverMenu = { pantallaActual = "menu" },
                    onNavegar = { ruta -> pantallaActual = ruta },
                    onVerDetalle = { id ->
                        lugarIdDetalle = id
                        pantallaActual = "detalle"
                    },
                    onIrMapa = { nombreLugar ->
                        lugarMapaInicial = nombreLugar
                        pantallaActual = "mapa"
                    },
                    onAbrirDrawer = { abrirDrawer() }
                )
            }
            "detalle" -> {
                DetalleLugarScreen(
                    lugarId = lugarIdDetalle,
                    onVolver = { pantallaActual = "turismo" },
                    onIrMapa = { nombreLugar ->
                        lugarMapaInicial = nombreLugar
                        pantallaActual = "mapa"
                    }
                )
            }
            "recorrido" -> {
                RecorridoScreen(
                    onFinalizar = { pantallaActual = "menu" }
                )
            }
            "eventos" -> {
                EventosScreen(
                    onVolver = { pantallaActual = "menu" }
                )
            }
            "cultura" -> {
                CulturaScreen(
                    onVolver = { pantallaActual = "menu" }
                )
            }
            "tradiciones" -> {
                TradicionesScreen(
                    onVolver = { pantallaActual = "menu" }
                )
            }
            "gastronomia" -> {
                GastronomiaScreen(
                    onVolver = { pantallaActual = "menu" }
                )
            }
            "galeria" -> {
                GaleriaScreen(
                    onVolver = { pantallaActual = "menu" }
                )
            }
            "mapa" -> {
                MapaScreen(
                    lugarInicial = lugarMapaInicial,
                    onVolver = { pantallaActual = "menu" }
                )
            }
            "favoritos" -> {
                FavoritosScreen(
                    onVolver = { pantallaActual = "menu" },
                    onVerDetalle = { id ->
                        lugarIdDetalle = id
                        pantallaActual = "detalle"
                    }
                )
            }
            "creditos" -> {
                CreditosScreen(
                    onVolver = { pantallaActual = "menu" }
                )
            }
            else -> {
                MenuScreen(
                    onNavegar = { ruta -> pantallaActual = ruta },
                    onAbrirDrawer = { abrirDrawer() }
                )
            }
        }
    }
}
