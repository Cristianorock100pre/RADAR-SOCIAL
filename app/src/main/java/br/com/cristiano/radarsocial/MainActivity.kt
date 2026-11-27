package br.com.cristiano.radarsocial

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { RadarSocialApp() }
    }
}

private val RadarBackground = Color(0xFF101820)
private val RadarSurface = Color(0xFF1B2935)
private val RadarAccent = Color(0xFF29D3A2)

@Composable
fun RadarSocialApp() {
    var radarActive by remember { mutableStateOf(false) }
    val demoProfiles = listOf(
        DemoProfile("Alex", "Música • Tecnologia", "Perfil demonstrativo"),
        DemoProfile("Sam", "Cinema • Jogos", "Perfil demonstrativo"),
        DemoProfile("Lia", "Arte • Fotografia", "Perfil demonstrativo")
    )

    MaterialTheme(colorScheme = darkColorScheme(
        background = RadarBackground,
        surface = RadarSurface,
        primary = RadarAccent,
        onPrimary = Color(0xFF06251D),
        onBackground = Color.White,
        onSurface = Color.White
    )) {
        Surface(modifier = Modifier.fillMaxSize(), color = RadarBackground) {
            Column(
                modifier = Modifier.fillMaxSize().padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("RADAR SOCIAL", color = RadarAccent, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                Text("Conexões começam com respeito.", fontSize = 25.sp, fontWeight = FontWeight.Bold)
                Text(
                    "Veja participantes que escolheram aparecer neste local ou evento.",
                    color = Color.LightGray
                )

                Card(
                    colors = CardDefaults.cardColors(containerColor = RadarSurface),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Seu radar", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Text(
                            if (radarActive) "Você está visível neste ambiente." else "Você está invisível. Só aparece quando decidir participar.",
                            color = Color.LightGray
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(onClick = { radarActive = !radarActive }) {
                                Text(if (radarActive) "Sair do radar" else "Ativar radar")
                            }
                            OutlinedButton(onClick = { radarActive = false }) {
                                Text("Modo invisível")
                            }
                        }
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Pessoas no ambiente", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.weight(1f))
                    Text("DEMO", color = RadarAccent, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }

                Text(
                    "Perfis fictícios para demonstração. Nenhuma pessoa real está sendo rastreada.",
                    color = Color.LightGray,
                    fontSize = 12.sp
                )

                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(demoProfiles) { profile ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = RadarSurface),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(Modifier.padding(16.dp)) {
                                Text(profile.name, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                                Text(profile.interests, color = RadarAccent)
                                Text(profile.note, color = Color.LightGray, fontSize = 12.sp)
                            }
                        }
                    }
                }
                Text(
                    "Privacidade em primeiro lugar • Presença voluntária • Sem localização exata",
                    color = Color.Gray,
                    fontSize = 11.sp
                )
            }
        }
    }
}

private data class DemoProfile(
    val name: String,
    val interests: String,
    val note: String
)
