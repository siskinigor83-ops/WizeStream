package com.zaneschepke.wireguardautotunnel.ui.screens.tunnels.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.PowerSettingsNew
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private val UltimatePurple = Color(0xFF9B6DFF)
private val UltimateGreen = Color(0xFF22C55E)
private val UltimateCyan = Color(0xFF22D3EE)
private val UltimatePink = Color(0xFFE879F9)
private val UltimateOrange = Color(0xFFFB923C)

@Composable
fun DashboardHero(
    tunnelCount: Int,
    connected: Boolean,
    primaryTunnelName: String?,
    onToggle: () -> Unit,
    onAddTunnel: () -> Unit,
) {
    val accent = if (connected) UltimateGreen else UltimatePurple
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF100B18)),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                if (connected) "Защищённое соединение" else "AmneziaWG Ultimate",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = Color.White,
            )

            // Static concentric rings: premium orb appearance without blur or animation cost.
            Box(
                modifier = Modifier.size(172.dp),
                contentAlignment = Alignment.Center,
            ) {
                Surface(
                    modifier = Modifier.size(172.dp),
                    shape = CircleShape,
                    color = UltimateCyan.copy(alpha = 0.025f),
                    border = BorderStroke(1.dp, UltimateCyan.copy(alpha = 0.20f)),
                ) {}
                Surface(
                    modifier = Modifier.size(154.dp),
                    shape = CircleShape,
                    color = UltimatePink.copy(alpha = 0.025f),
                    border = BorderStroke(1.dp, UltimatePink.copy(alpha = 0.24f)),
                ) {}
                Surface(
                    modifier = Modifier.size(136.dp),
                    shape = CircleShape,
                    color = accent.copy(alpha = 0.10f),
                    border = BorderStroke(2.dp, accent.copy(alpha = 0.72f)),
                    onClick = onToggle,
                    enabled = connected || tunnelCount > 0,
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                    ) {
                        Icon(
                            Icons.Filled.PowerSettingsNew,
                            contentDescription = if (connected) "Отключить VPN" else "Подключить VPN",
                            tint = accent,
                            modifier = Modifier.size(46.dp),
                        )
                        Text(
                            if (connected) "ВКЛ" else "ВЫКЛ",
                            color = accent,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
            }

            Text(
                when {
                    connected -> primaryTunnelName ?: "VPN подключён"
                    tunnelCount == 0 -> "Добавьте конфигурацию для начала"
                    else -> "Нажмите, чтобы подключиться"
                },
                color = Color(0xFFBDB4C9),
                style = MaterialTheme.typography.bodyMedium,
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    color = UltimateCyan.copy(alpha = 0.12f),
                    shape = RoundedCornerShape(50),
                ) {
                    Text(
                        "Туннели: $tunnelCount",
                        color = UltimateCyan,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                    )
                }
                Spacer(Modifier.width(10.dp))
                Button(
                    onClick = onAddTunnel,
                    colors = ButtonDefaults.buttonColors(containerColor = UltimatePurple),
                ) {
                    Icon(Icons.Filled.Add, contentDescription = null)
                    Spacer(Modifier.width(4.dp))
                    Text("Добавить")
                }
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("●", color = UltimatePink)
                Text("Ultimate", color = UltimatePink, style = MaterialTheme.typography.labelSmall)
                Text("●", color = UltimateOrange)
                Text("Secure", color = UltimateOrange, style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}
