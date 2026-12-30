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
import androidx.compose.foundation.clickable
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
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF100B18)),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                "AmneziaWG Ultimate",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = Color.White,
            )
            Text(
                if (connected) "Защищённое соединение активно" else "Ваше соединение под контролем",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFBDB4C9),
            )

            // Lightweight static rings: no continuous animation or blur on low-memory devices.
            Box(
                modifier = Modifier.size(156.dp),
                contentAlignment = Alignment.Center,
            ) {
                Surface(
                    modifier = Modifier.size(156.dp),
                    shape = CircleShape,
                    color = UltimateCyan.copy(alpha = 0.025f),
                    border = BorderStroke(1.dp, UltimateCyan.copy(alpha = 0.22f)),
                ) {}
                Surface(
                    modifier = Modifier.size(140.dp),
                    shape = CircleShape,
                    color = UltimatePink.copy(alpha = 0.025f),
                    border = BorderStroke(1.dp, UltimatePink.copy(alpha = 0.25f)),
                ) {}
                Surface(
                    modifier = Modifier.size(120.dp).clickable(enabled = connected || tunnelCount > 0, onClick = onToggle),
                    shape = CircleShape,
                    color = accent.copy(alpha = 0.10f),
                    border = BorderStroke(2.dp, accent.copy(alpha = 0.78f)),
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                    ) {
                        Icon(
                            Icons.Filled.PowerSettingsNew,
                            contentDescription = if (connected) "Отключить VPN" else "Подключить VPN",
                            tint = accent,
                            modifier = Modifier.size(40.dp),
                        )
                        Text(
                            if (connected) "ВКЛЮЧЁН" else "ВЫКЛЮЧЕН",
                            color = accent,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.labelLarge,
                        )
                    }
                }
            }

            Text(
                when {
                    connected -> primaryTunnelName ?: "VPN подключён"
                    tunnelCount == 0 -> "Добавьте конфигурацию, чтобы начать"
                    else -> "Нажмите на кнопку, чтобы подключиться"
                },
                color = Color.White,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
            )

            Text(
                if (tunnelCount == 0) "Нет сохранённых конфигураций"
                else "Конфигураций: $tunnelCount",
                color = Color(0xFFAAA0B8),
                style = MaterialTheme.typography.labelMedium,
            )

            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Button(
                    onClick = onAddTunnel,
                    colors = ButtonDefaults.buttonColors(containerColor = UltimatePurple),
                    shape = RoundedCornerShape(16.dp),
                ) {
                    Icon(Icons.Filled.Add, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text("Добавить конфигурацию")
                }
            }
        }
    }
}
