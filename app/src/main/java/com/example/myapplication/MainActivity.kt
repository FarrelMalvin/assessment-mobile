package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication.ui.theme.MyApplicationTheme
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Icon



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "And",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier
            .fillMaxSize(), // ambil seluruh layar
        contentAlignment = Alignment.Center // isi Box diposisikan di tengah
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally // isi Column rata tengah horizontal
        ) {
            Icon(
                imageVector = Icons.Default.AccountCircle, // icon profile bawaan
                contentDescription = "Profile Icon",
                tint = Color.Gray,
                modifier = Modifier.size(80.dp) // ukuran icon
            )
            Spacer(modifier = Modifier.height(16.dp)) // jarak antara icon & teks
            Text(
                text = "Hello $name!",
                fontSize = 20.sp,
                color = Color.Black,
                modifier = modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp, vertical = 30.dp)

            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("And")
    }
}