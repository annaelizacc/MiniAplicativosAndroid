package com.example.miniaplicativosandroid


import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
// Inicializa a variável controladora de tela
            var telaAtual by remember { mutableStateOf(Tela.MENU) }
// Analisa o estado atual e desenha a tela correspondente
            when (telaAtual) {
                Tela.MENU -> TelaMenu(onNavegar = { destino -> telaAtual = destino })
                Tela.CONTADOR -> TelaContador(onVoltar = { telaAtual = Tela.MENU })
                Tela.CONVERSOR -> TelaConversor(onVoltar = { telaAtual = Tela.MENU })
                Tela.DADO -> TelaDado(onVoltar = { telaAtual = Tela.MENU })
            }
        }
    }
}

@Composable
fun TelaMenu(onNavegar: (Tela) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC)) // Fundo cinza azulado claro
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Hub de Exercícios Compose",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E3A8A)
        )
        Spacer(modifier = Modifier.height(32.dp))
// Botão para o App 1
        Button(
            onClick = { onNavegar(Tela.CONTADOR) },
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text("1. Contador de Cliques")
        }
        Spacer(modifier = Modifier.height(12.dp))
// Botão para o App 2
        Button(
            onClick = { onNavegar(Tela.CONVERSOR) },
            modifier = Modifier.fillMaxWidth(0.8f),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0284C7))
        ) {
            Text("2. Conversor de Temperatura")
        }
        Spacer(modifier = Modifier.height(12.dp))
// Botão para o App 3
        Button(
            onClick = { onNavegar(Tela.DADO) },
            modifier = Modifier.fillMaxWidth(0.8f),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF059669))
        ) {
            Text("3. Dado Virtual")
        }
    }
}

@Composable
fun TelaContador(onVoltar: () -> Unit) {
    var cliques by remember { mutableStateOf(0) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Contador de Cliques", fontSize = 20.sp, fontWeight =
            FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Cliques: $cliques", fontSize = 36.sp, color = Color(0xFF3B82F6))
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = { cliques++ }) {
            Text("Incrementar (+1)")
        }
        Spacer(modifier = Modifier.height(48.dp))
// Botão de navegação reversa
        OutlinedButton(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}

@Composable
fun TelaConversor(onVoltar: () -> Unit) {
    var inputCelsius by remember { mutableStateOf("") }
    var resultadoFahrenheit by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Conversor de Temperatura",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0284C7)
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = inputCelsius,
            onValueChange = { inputCelsius = it },
            label = { Text("Temperatura em °C") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(0.8f)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val celsius = inputCelsius.toDoubleOrNull()
                if (celsius != null) {
                    val fahrenheit = (celsius * 1.8) + 32
                    resultadoFahrenheit = String.format("%.1f °F", fahrenheit)
                } else {
                    resultadoFahrenheit = "Digite um valor válido!"
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0284C7)),
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text("Converter para Fahrenheit")
        }

        Spacer(modifier = Modifier.height(32.dp))

        if (resultadoFahrenheit.isNotEmpty()) {
            Text(
                text = resultadoFahrenheit,
                fontSize = 28.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF1E293B)
            )
        }

        Spacer(modifier = Modifier.height(48.dp))

        OutlinedButton(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}

@Composable
fun TelaDado(onVoltar: () -> Unit) {
    // Estado que armazena o número atual do dado (0 indica estado inicial)
    var numeroSorteado by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center // Corrigido aqui!
    ) {
        // Requisito 1: Texto indicativo de cabeçalho
        Text(
            text = "Dado Virtual",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF059669)
        )

        Spacer(modifier = Modifier.height(48.dp))

        // Requisito 2: Componente Text centralizado com fonte grande (72.sp)
        Text(
            text = if (numeroSorteado == 0) "Toque para jogar" else numeroSorteado.toString(),
            fontSize = if (numeroSorteado == 0) 24.sp else 72.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF059669)
        )

        // Desafio Extra (Opcional): Estrutura de decisão para o número 6
        if (numeroSorteado == 6) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "🎉 Sorte Grande! Você tirou o número máximo!",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFD97706)
            )
        }

        Spacer(modifier = Modifier.height(48.dp))

        // Requisito 3: Botão "Rolar Dado" utilizando a expressão (1..6).random()
        Button(
            onClick = { numeroSorteado = (1..6).random() },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF059669)),
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text("Rolar Dado")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Requisito 4: Botão para retornar ao menu chamando onVoltar()
        OutlinedButton(
            onClick = onVoltar,
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text("Voltar ao Menu")
        }
    }
}