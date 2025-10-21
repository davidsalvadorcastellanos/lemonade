package com.example.codelab_limonada_dsc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LemonadeApp()
        }
    }
}

@Composable
fun LemonadeApp() {
    var step by remember { mutableStateOf(1) }
    var squeezeCount by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when (step) {
            1 -> {
                LemonStep(
                    text = "Toca el árbol para elegir un limón",
                    image = R.drawable.lemon_tree
                ) {
                    step = 2
                    squeezeCount = (2..4).random()
                }
            }
            2 -> {
                LemonStep(
                    text = "Exprime el limón",
                    image = R.drawable.lemon_squeeze
                ) {
                    squeezeCount--
                    if (squeezeCount == 0) step = 3
                }
            }
            3 -> {
                LemonStep(
                    text = "Bebe tu limonada",
                    image = R.drawable.lemon_drink
                ) {
                    step = 4
                }
            }
            4 -> {
                LemonStep(
                    text = "Vaso vacío, toca para reiniciar",
                    image = R.drawable.lemon_restart
                ) {
                    step = 1
                }
            }
        }
    }
}

@Composable
fun LemonStep(text: String, image: Int, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = image),
            contentDescription = text,
            modifier = Modifier
                .size(200.dp)
                .clickable { onClick() }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(text)
    }
}

@Preview
@Composable
fun LemonadePreview() {
    LemonadeApp()
}
