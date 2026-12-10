package com.example.compose_counter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Scaffold { innerPadding ->
                    CounterScreen(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun CounterScreen(modifier: Modifier = Modifier) {
    var count by remember { mutableStateOf(0) }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Hello World – Jetpack Compose", fontSize = 24.sp)
        Text("Cao Le Phuc Thinh")
        Text("24090024")
        Spacer(Modifier.height(32.dp))
        Text("$count", fontSize = 56.sp)
        Spacer(Modifier.height(24.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            // Ngăn số âm: không giảm xuống dưới 0. Nhấn giữ: giảm 10.
            CounterButton(
                text = "−",
                onClick = { count = maxOf(0, count - 1) },
                onLongClick = { count = maxOf(0, count - 10) }
            )
            CounterButton(text = "Reset", onClick = { count = 0 })
            // Nhấn giữ: tăng 10.
            CounterButton(
                text = "+",
                onClick = { count++ },
                onLongClick = { count += 10 }
            )
        }
        Spacer(Modifier.height(16.dp))
        Text("Nhấn giữ − / + để giảm / tăng 10", fontSize = 12.sp)
    }
}

// Button của Material3 không hỗ trợ nhấn giữ, nên dùng Surface + combinedClickable.
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CounterButton(
    text: String,
    onClick: () -> Unit,
    onLongClick: (() -> Unit)? = null
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary,
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .combinedClickable(onClick = onClick, onLongClick = onLongClick)
    ) {
        Text(
            text,
            fontSize = 18.sp,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 10.dp)
        )
    }
}