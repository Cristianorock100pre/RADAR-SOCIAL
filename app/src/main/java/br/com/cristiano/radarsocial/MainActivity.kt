package br.com.cristiano.radarsocial

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.cos
import kotlin.math.sin

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { RadarSocialApp() }
    }
}

private val RadarBackground = Color(0xFF101820)
private val RadarSurface = Color(0xFF1B2935)
private val RadarAccent = Color(0xFF29D3A2)
private val RadarMuted = Color(0xFF78909C)

@Composable
fun RadarSocialApp() {
    var radarActive by remember { mutableStateOf(false) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = RadarBackground,
            surface = RadarSurface,
            primary = RadarAccent,
            onPrimary = Color(0xFF06251D),
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = RadarBackground) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    "RADAR SOCIAL",
                    color = RadarAccent,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Encontre conexões ao seu redor.",
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    "O radar só deve mostrar pessoas que fizeram check-in e autorizaram aparecer.",
                    color = Color.LightGray
                )

                Card(
                    colors = CardDefaults.cardColors(containerColor = RadarSurface),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("RADAR AO VIVO", fontWeight = FontWeight.Bold, color = Color.White)
                                Text(
                                    if (radarActive) "Varredura visual ativada" else "Radar em pausa",
                                    color = if (radarActive) RadarAccent else Color.LightGray,
                                    fontSize = 12.sp
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .background(
                                        if (radarActive) RadarAccent else RadarMuted,
                                        CircleShape
                                    )
                            )
                        }

                        RadarDisplay(
                            active = radarActive,
                            modifier = Modifier.fillMaxWidth().height(270.dp)
                        )

                        Text(
                            if (radarActive) "Modo demonstração: pontos ilustrativos, sem pessoas reais conectadas."
                            else "Ative o radar para visualizar a animação demonstrativa.",
                            color = Color.LightGray,
                            fontSize = 12.sp
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = { radarActive = !radarActive },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(if (radarActive) "Pausar radar" else "Ligar radar")
                            }
                            OutlinedButton(
                                onClick = { radarActive = false },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Ficar invisível")
                            }
                        }
                    }
                }

                Card(
                    colors = CardDefaults.cardColors(containerColor = RadarSurface),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("Como aparecer no radar", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text("1. Entre em um local ou evento participante.", color = Color.LightGray)
                        Text("2. Faça check-in pelo QR Code ou código do local.", color = Color.LightGray)
                        Text("3. Escolha aparecer no radar. Você pode sair quando quiser.", color = Color.LightGray)
                    }
                }

                Text(
                    "PRÓXIMA ETAPA: check-in por QR Code e conexão com servidor para receber participantes reais com consentimento.",
                    color = RadarAccent,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    "Privacidade: sem rastreamento de não participantes, sem localização exata e com opção de invisibilidade.",
                    color = Color.Gray,
                    fontSize = 11.sp
                )
                Spacer(Modifier.height(8.dp))
            }
        }
    }
}

@Composable
private fun RadarDisplay(active: Boolean, modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "radar-scan")
    val angle by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "scan-angle"
    )

    Canvas(modifier = modifier) {
        val diameter = size.minDimension * 0.94f
        val radius = diameter / 2f
        val center = Offset(size.width / 2f, size.height / 2f)
        val ringColor = RadarAccent.copy(alpha = if (active) 0.48f else 0.20f)

        for (fraction in listOf(0.25f, 0.50f, 0.75f, 1f)) {
            drawCircle(
                color = ringColor,
                radius = radius * fraction,
                center = center,
                style = androidx.compose.ui.graphics.drawscope.Stroke(width = 1.4.dp.toPx())
            )
        }

        drawLine(
            color = ringColor,
            start = Offset(center.x - radius, center.y),
            end = Offset(center.x + radius, center.y),
            strokeWidth = 1.dp.toPx()
        )
        drawLine(
            color = ringColor,
            start = Offset(center.x, center.y - radius),
            end = Offset(center.x, center.y + radius),
            strokeWidth = 1.dp.toPx()
        )

        if (active) {
            val radians = Math.toRadians(angle.toDouble())
            val end = Offset(
                x = center.x + cos(radians).toFloat() * radius,
                y = center.y + sin(radians).toFloat() * radius
            )
            drawLine(
                color = RadarAccent,
                start = center,
                end = end,
                strokeWidth = 3.dp.toPx(),
                cap = StrokeCap.Round
            )

            // Marcadores fictícios para demonstrar a aparência do radar.
            val demoPoints = listOf(
                Offset(0.28f, -0.34f),
                Offset(-0.52f, 0.12f),
                Offset(0.48f, 0.48f)
            )
            demoPoints.forEach { point ->
                val marker = Offset(
                    center.x + point.x * radius,
                    center.y + point.y * radius
                )
                drawCircle(
                    color = RadarAccent.copy(alpha = 0.20f),
                    radius = 12.dp.toPx(),
                    center = marker
                )
                drawCircle(
                    color = RadarAccent,
                    radius = 5.dp.toPx(),
                    center = marker
                )
            }
        }

        drawCircle(
            color = if (active) RadarAccent else RadarMuted,
            radius = 5.dp.toPx(),
            center = center
        )
    }
}
