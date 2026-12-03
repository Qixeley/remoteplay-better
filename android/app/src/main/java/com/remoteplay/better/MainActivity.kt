package com.remoteplay.better

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.remoteplay.better.ui.theme.RemotePlayTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RemotePlayTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    PairingScreen()
                }
            }
        }
    }
}

@Composable
fun PairingScreen() {
    var code by remember { mutableStateOf(generateCode()) }

    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("RemotePlay", fontSize = 36.sp, fontWeight = FontWeight.SemiBold)
        Text("Better", color = MaterialTheme.colorScheme.primary, fontSize = 18.sp)
        Spacer(Modifier.height(32.dp))
        Text("Pairing code", color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(code, fontSize = 48.sp, fontWeight = FontWeight.Bold, letterSpacing = 8.sp)
        Spacer(Modifier.height(24.dp))
        Button(onClick = { /* start capture + signaling */ }) {
            Text("Start sharing")
        }
        Spacer(Modifier.height(16.dp))
        TextButton(onClick = { code = generateCode() }) {
            Text("New code")
        }
    }
}

private fun generateCode(): String = (100000..999999).random().toString()
