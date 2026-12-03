package com.cyril.todogemini

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/** Les 4 niveaux de priorité, dans l'ordre d'affichage. */
enum class Priorite(val libelle: String) {
    RAPIDEMENT("🔴 Rapidement"),
    AUJOURDHUI("🟠 Aujourd'hui"),
    CETTE_SEMAINE("🟡 Cette semaine"),
    PLUS_TARD("⚪ Plus tard"),
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    EcranAccueil()
                }
            }
        }
    }
}

@Composable
fun EcranAccueil() {
    Column(modifier = Modifier.statusBarsPadding().padding(24.dp)) {
        Text("To-do Gemini", style = MaterialTheme.typography.headlineMedium)
        Text(
            "Squelette OK. Prochaine étape : connexion à Google Tasks.",
            modifier = Modifier.padding(top = 8.dp, bottom = 24.dp),
        )
        Priorite.entries.forEach { p ->
            Text(p.libelle, style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(vertical = 8.dp))
        }
    }
}
