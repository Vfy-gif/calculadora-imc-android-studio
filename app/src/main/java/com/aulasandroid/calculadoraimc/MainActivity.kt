package com.aulasandroid.calculadoraimc

import android.R.attr.fontWeight
import android.R.attr.name
import android.R.attr.onClick
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aulasandroid.calculadoraimc.ui.theme.CalculadoraIMCTheme
import kotlinx.serialization.StringFormat
import kotlin.math.log

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculadoraIMCTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CalculadoraIMCScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CalculadoraIMCScreen(modifier: Modifier = Modifier) {


    var altura by remember {
        mutableStateOf("")
    }

    var peso by remember {
        mutableStateOf("")
    }

    var result by remember {
        mutableStateOf("0.0")
    }
    var classificacao = ""

    var background = when {
        classificacao == "Abaixo do peso" -> Color(134, 246, 0, 234)
        classificacao == "Peso ideal" -> Color(68, 169, 41, 234)
        classificacao == "Levemente acima do peso" -> Color(43, 77, 3, 234)
        classificacao == "Obesidade grau I" -> Color (255, 137, 3, 234)
        classificacao=="Obesidade grau II" -> Color (220, 110, 36, 234)
        classificacao == "Obesidade grau III" -> Color(255, 0, 51, 234)
        else -> Color(68, 169, 41, 234)
    }



    Column(modifier = modifier.fillMaxSize()) {

        //      -- header
        Column(modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .background(color = colorResource(R.color.cor_app)),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.bmi),
                contentDescription = "IMC Logo",
                modifier = Modifier
                    .size(80.dp)
                    .padding(vertical = 16.dp)
            )

            Text(
                text = "Calculadora de IMC",
                fontSize = 24.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            //      -- form
            Card(
                modifier = Modifier
                    //   .fillMaxWidth()
                 //   .height(300.dp)
                    .size(300.dp)
                    .offset(y = (-30).dp)
                ,
                elevation = CardDefaults.cardElevation(4.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(
                        text = "Seus dados",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorResource(R.color.cor_app)
                    )

                    OutlinedTextField(
                        value = altura,
                        onValueChange = { if(altura.length < 3) altura = it},
                        placeholder = {
                            Text("Altura")
                        },
                        colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = colorResource(R.color.cor_app), focusedBorderColor = colorResource(R.color.cor_app)),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(15.dp),
                        keyboardOptions = KeyboardOptions( keyboardType = KeyboardType.Number)
                    )

                    OutlinedTextField(
                        value = peso,
                        onValueChange = { if(peso.length < 3) peso = it},
                        placeholder = {
                            Text("Peso")
                        },
                        colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = colorResource(R.color.cor_app), focusedBorderColor = colorResource(R.color.cor_app)),
                        modifier = Modifier.fillMaxWidth()
                        ,
                        shape = RoundedCornerShape(15.dp),
                        keyboardOptions = KeyboardOptions( keyboardType = KeyboardType.Number)
                    )

                    Button(
                        onClick = {
                            if(altura.toDouble() > 3) {
                                var altura_tratada = altura.toDouble()

                                altura = "${altura_tratada/100.0}"
                            }

                            var returnfuncao = CalcularImc(altura.toDouble(), peso.toDouble())

                            classificacao = returnfuncao[1]

                            result = ""

                            result = returnfuncao[0]

                        },
                        colors = ButtonDefaults.buttonColors(colorResource(R.color.cor_app)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("CALCULAR")
                    }

                }

            }

            //      -- result

            Card (
                colors = CardDefaults.cardColors(background),
                elevation = CardDefaults.cardElevation(4.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .padding(horizontal = 30.dp)
                ,
            ) {
                Box( modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = "${result}", fontSize = 22.sp, color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }


    }
}


fun CalcularImc(altura: Double, peso: Double): Array<String>{

    var imc: Double = peso/(altura*altura)

    var classificacao: String = ""

    when (imc) {
        in 0.0 .. 18.5 -> classificacao = "Abaixo do peso"
        in 18.6 .. 24.9 -> classificacao = "Peso ideal"
        in 25.0 .. 29.9 -> classificacao = "Levemente acima do peso"
        in 30.0 .. 34.99 -> classificacao = "Obesidade grau I"
        in 35.0 .. 39.99 -> classificacao = "Obesidade grau II"
        else -> classificacao = "Obesidade grau III"
    }
170
    return arrayOf("${String.format("%.2f",imc)} $classificacao", classificacao)

}