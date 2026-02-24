package com.example.sistemadeinventario.ui.dashboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.sistemadeinventario.R

@Composable
fun DashboardScreen(navController: NavController) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF87CEEB) // Sky Blue
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            // Left Panel
            Box(modifier = Modifier
                .weight(1f)
                .fillMaxHeight()) {
                Column(
                    modifier = Modifier
                        .fillMaxHeight()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.logo),
                        contentDescription = "Logo de la empresa",
                        modifier = Modifier
                            .size(150.dp)
                            .clip(RoundedCornerShape(percent = 50))
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Usuario: oscarbahamon@gmail.com")
                    Spacer(modifier = Modifier.height(32.dp))
                    val buttonShape = RoundedCornerShape(percent = 50)
                    Button(
                        onClick = { /* TODO */ },
                        shape = buttonShape,
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
                    ) {
                        Text("Agregar productos", color = Color.White)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = { /* TODO */ },
                        shape = buttonShape,
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
                    ) {
                        Text("Stock bajo", color = Color.White)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = { /* TODO */ },
                        shape = buttonShape,
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
                    ) {
                        Text("Categorias", color = Color.White)
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Button(
                        onClick = { navController.navigate("login") },
                        shape = buttonShape,
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                        modifier = Modifier.padding(bottom = 16.dp)
                    ) {
                        Text("Cerrar sesión", color = Color.White)
                    }
                }
            }

            // Right Panel
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .weight(2f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                val cardColors = CardDefaults.cardColors(containerColor = Color.White)
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    colors = cardColors
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Productos", color = Color.Black)
                    }
                }
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    colors = cardColors
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Stock bajo", color = Color.Black)
                    }
                }
            }
        }
    }
}
