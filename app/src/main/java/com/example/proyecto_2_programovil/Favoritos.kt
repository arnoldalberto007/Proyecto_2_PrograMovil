package com.example.proyecto_2_programovil

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyecto_2_programovil.ui.theme.VerdeOscuro
import com.example.proyecto_2_programovil.ui.theme.Terracota
import com.example.proyecto_2_programovil.ui.theme.Crema
import com.example.proyecto_2_programovil.ui.theme.Blanco

object GestorFavoritos {
    private const val PREF_NAME = "descubre_santa_rosa_prefs"
    private const val KEY_FAVORITOS = "lugares_favoritos"

    private fun getPrefs(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    }

    fun obtenerFavoritos(context: Context): Set<Int> {
        val prefs = getPrefs(context)
        val idsStr = prefs.getStringSet(KEY_FAVORITOS, emptySet()) ?: emptySet()
        return idsStr.mapNotNull { it.toIntOrNull() }.toSet()
    }

    fun toggleFavorito(context: Context, idLugar: Int): Boolean {
        val prefs = getPrefs(context)
        val actual = obtenerFavoritos(context).toMutableSet()
        val nuevoEstado: Boolean
        if (actual.contains(idLugar)) {
            actual.remove(idLugar)
            nuevoEstado = false
        } else {
            actual.add(idLugar)
            nuevoEstado = true
        }
        val setStr = actual.map { it.toString() }.toSet()
        prefs.edit().putStringSet(KEY_FAVORITOS, setStr).apply()
        return nuevoEstado
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritosScreen(onVolver: () -> Unit, onVerDetalle: (Int) -> Unit) {
    val context = LocalContext.current
    var favoritosIds by remember { mutableStateOf(GestorFavoritos.obtenerFavoritos(context)) }

    val lugaresFavoritos = DatosTuristicosRepo.lugares.filter { favoritosIds.contains(it.id) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Lugares Favoritos", color = Crema, fontWeight = FontWeight.Bold) },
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(16.dp)
        ) {
            if (lugaresFavoritos.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No tienes lugares favoritos guardados.\nAgrega lugares desde la sección Turismo.",
                        color = VerdeOscuro.copy(alpha = 0.7f),
                        fontSize = 16.sp,
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(lugaresFavoritos) { lugar ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp)),
                            colors = CardDefaults.cardColors(containerColor = Blanco),
                            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                        ) {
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
                                        favoritosIds = GestorFavoritos.obtenerFavoritos(context)
                                    }) {
                                        Icon(
                                            imageVector = Icons.Default.Favorite,
                                            contentDescription = "Quitar favorito",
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
