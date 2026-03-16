package com.aulasandroid.calculadoraimc

import androidx.compose.ui.graphics.Color

fun calcularImc(altura: Double, peso: Double): Double{

    var alturaMetros = altura / 100

    var resultado: Double = peso/(alturaMetros * alturaMetros)

    return resultado

}

fun definirCategoria(imc: Double): String {
   return when {
        imc in 0.0 .. 18.4 -> "Abaixo do peso"
       imc in 18.5 .. 24.9 -> "Peso ideal"
       imc in 25.0 .. 29.9 -> "Levemente acima do peso"
       imc in 30.0 .. 34.9 -> "Obesidade grau I"
       imc in 35.0 .. 39.9 -> "Obesidade grau II"
       else -> "Obesidade grau III"
    }
}

fun definirCorCategoria(imc: Double): Color {
    return when {
        imc in 0.0 .. 18.4 -> Color(134, 246, 0, 234)
        imc in 18.5 .. 24.9 -> Color(68, 169, 41, 234)
        imc in 25.0 .. 29.9 -> Color(43, 77, 3, 234)
        imc in 30.0 .. 34.9 -> Color (255, 137, 3, 234)
        imc in 35.0 .. 39.9 ->  Color (220, 110, 36, 234)
        else -> Color(255, 0, 51, 234)
    }
}