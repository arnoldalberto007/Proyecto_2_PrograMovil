package com.example.proyecto_2_programovil.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = VerdeOscuro,
    onPrimary = Blanco,
    secondary = Terracota,
    onSecondary = Blanco,
    tertiary = Dorado,
    background = VerdeOscuro,
    surface = Cafe,
    onBackground = Crema,
    onSurface = Crema
)

private val LightColorScheme = lightColorScheme(
    primary = VerdeOscuro,
    onPrimary = Blanco,
    secondary = Terracota,
    onSecondary = Blanco,
    tertiary = Dorado,
    background = Crema,
    surface = Blanco,
    onBackground = VerdeOscuro,
    onSurface = VerdeOscuro
)

@Composable
fun Proyecto_2_PrograMovilTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Keep false by default to showcase our colonial palette!
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
