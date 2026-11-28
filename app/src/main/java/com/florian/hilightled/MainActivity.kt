package com.florian.hilightled

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import rikka.shizuku.Shizuku

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        LedBridge.bind(this)
        setContent {
            MaterialTheme {
                Screen()
            }
        }
    }

    @Composable
    fun Screen() {
        var pkg by remember { mutableStateOf("com.whatsapp") }
        var colorHex by remember { mutableStateOf("00FF00") }
        var saved by remember { mutableStateOf(Prefs.all(this@MainActivity)) }

        Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("HiLight LED", style = MaterialTheme.typography.headlineMedium)

            Button(onClick = {
                if (Shizuku.pingBinder()) {
                    Shizuku.requestPermission(1)
                    LedBridge.bind(this@MainActivity)
                }
            }) { Text("1. Autoriser Shizuku") }

            Button(onClick = {
                startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
            }) { Text("2. Accès aux notifications") }

            OutlinedTextField(
                value = pkg, onValueChange = { pkg = it },
                label = { Text("Identifiant de l'appli") }
            )
            OutlinedTextField(
                value = colorHex, onValueChange = { colorHex = it },
                label = { Text("Couleur (6 caractères, ex : FF0000)") }
            )

            Button(onClick = {
                val c = colorHex.toLongOrNull(16)?.toInt() ?: return@Button
                Prefs.setColor(this@MainActivity, pkg, c or 0xFF000000.toInt())
                saved = Prefs.all(this@MainActivity)
            }) { Text("Enregistrer") }

            Button(onClick = {
                val c = colorHex.toLongOrNull(16)?.toInt() ?: return@Button
                LedBridge.setColor(c or 0xFF000000.toInt())
            }) { Text("Tester la LED") }

            Button(onClick = { LedBridge.off() }) { Text("Éteindre") }

            saved.forEach { (k, v) ->
                Text("$k : ${Integer.toHexString(v)}")
            }
        }
    }
}