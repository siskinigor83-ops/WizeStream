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
import androidx.compose.material.icons.filled.Shield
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
        shape = RoundedCornerShape(26.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF100B18)),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text("Amnezia WG", style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold, color = Color.White)
                    Text("ULTIMATE  •  Быстрый · Безопасный · Стабильный",
                        style = MaterialTheme.typography.labelSmall, color = Color(0xFFC9A7FF))
                }
                Surface(shape = RoundedCornerShape(14.dp),
                    color = UltimatePurple.copy(alpha = 0.16f),
                    border = BorderStroke(1.dp, UltimatePurple.copy(alpha = 0.45f))) {
                    Icon(Icons.Filled.Shield, contentDescription = "Защита VPN",
                        tint = UltimatePurple, modifier = Modifier.padding(10.dp).size(24.dp))
                }
            }

            // Compact power control: reduced size for a less crowded home screen.
            Box(modifier = Modifier.size(142.dp), contentAlignment = Alignment.Center) {
                Surface(modifier = Modifier.size(142.dp), shape = CircleShape,
                    color = UltimateCyan.copy(alpha = 0.025f),
                    border = BorderStroke(1.dp, UltimateCyan.copy(alpha = 0.22f))) {}
                Surface(modifier = Modifier.size(126.dp), shape = CircleShape,
                    color = UltimatePink.copy(alpha = 0.025f),
                    border = BorderStroke(1.dp, UltimatePink.copy(alpha = 0.25f))) {}
                Surface(
                    modifier = Modifier.size(108.dp).clickable(
                        enabled = connected || tunnelCount > 0, onClick = onToggle),
                    shape = CircleShape,
                    color = accent.copy(alpha = 0.10f),
                    border = BorderStroke(2.dp, accent.copy(alpha = 0.78f)),
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center) {
                        Icon(Icons.Filled.PowerSettingsNew,
                            contentDescription = if (connected) "Отключить VPN" else "Подключить VPN",
                            tint = accent, modifier = Modifier.size(36.dp))
                        Text(if (connected) "ВКЛЮЧЁН" else "ВЫКЛЮЧЕН",
                            color = accent, fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.labelSmall)
                    }
                }
            }

            Text(if (connected) "Защищённое соединение активно"
                else "Нажмите, чтобы подключиться",
                color = Color.White, style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium)

            Text(if (connected) primaryTunnelName ?: "VPN подключён"
                else "VPN не подключён",
                color = Color(0xFFBDB4C9), style = MaterialTheme.typography.bodySmall)

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                color = UltimatePurple.copy(alpha = 0.12f),
                border = BorderStroke(1.dp, UltimatePurple.copy(alpha = 0.42f)),
            ) {
                Row(modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween) {
                    Row(verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(Icons.Filled.Shield, contentDescription = null,
                            tint = if (connected) UltimateGreen else UltimatePurple)
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(if (connected) "Защита активна" else "Ожидание подключения",
                                color = Color.White, fontWeight = FontWeight.SemiBold,
                                style = MaterialTheme.typography.bodyMedium)
                            Text("Состояние VPN",
                                color = Color(0xFFBDB4C9), style = MaterialTheme.typography.labelSmall)
                        }
                    }
                    Text(if (connected) "АКТИВНО" else "ВЫКЛ",
                        color = accent, fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.labelSmall)
                }
            }

            Row(modifier = Modifier.fillMaxWidth().padding(top = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Мои туннели", color = Color(0xFFD8C2FF),
                    style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text("$tunnelCount конф.",
                    color = Color(0xFFBDB4C9), style = MaterialTheme.typography.bodySmall)
            }

            Button(
                onClick = onAddTunnel,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = UltimatePurple),
                shape = RoundedCornerShape(16.dp),
            ) {
                Icon(Icons.Filled.Add, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Добавить туннель")
            }
        }
    }
}
