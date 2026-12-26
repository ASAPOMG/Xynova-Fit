package com.gael.xynova.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(

    primary = XynovaBlue,
    secondary = XynovaDarkBlue,
    tertiary = XynovaLightBlue,

    background = XynovaBlack,
    surface = XynovaBlack,

    onPrimary = XynovaWhite,
    onSecondary = XynovaWhite,
    onTertiary = XynovaWhite,

    onBackground = XynovaWhite,
    onSurface = XynovaWhite

)

private val LightColorScheme = lightColorScheme(

    primary = XynovaBlue,
    secondary = XynovaDarkBlue,
    tertiary = XynovaLightBlue,

    background = XynovaBackground,
    surface = XynovaSurface,

    onPrimary = XynovaWhite,
    onSecondary = XynovaWhite,
    onTertiary = XynovaWhite,

    onBackground = XynovaText,
    onSurface = XynovaText

)

@Composable
fun XynovaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {

    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )

}