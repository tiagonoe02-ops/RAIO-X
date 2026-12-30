package com.raiox.network.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.raiox.network.ui.theme.Dim
import com.raiox.network.ui.theme.GridLine
import com.raiox.network.ui.theme.Panel
import com.raiox.network.ui.theme.TextPrimary
import com.raiox.network.ui.theme.Void
import com.raiox.network.ui.theme.XrayAmber
import com.raiox.network.ui.theme.XrayCyan
import com.raiox.network.ui.theme.XrayGreen

private data class Destination(val route: String, val label: String)

private val destinations = listOf(
    Destination("home", "INÍCIO"),
    Destination("feixe", "FEIXE"),
    Destination("payload", "PAYLOAD"),
    Destination("dns", "DNS"),
    Destination("reports", "RELATÓRIOS")
)

@Composable
fun RaioXApp(viewModel: DashboardViewModel = hiltViewModel()) {
    val navController = rememberNavController()
    val demo by viewModel.demoMode.collectAsStateWithLifecycle()
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route ?: "home"

    Scaffold(
        containerColor = Void,
        bottomBar = {
            NavigationBar(containerColor = Panel) {
                destinations.forEach { destination ->
                    NavigationBarItem(
                        selected = currentRoute == destination.route,
                        onClick = {
                            navController.navigate(destination.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {},
                        label = {
                            Text(destination.label, fontSize = 9.sp)
                        }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(padding)
        ) {
            composable("home") {
                DashboardScreen(
                    demoMode = demo,
                    onDemoChanged = viewModel::setDemoMode,
                    onAddDemoRecord = viewModel::addDemoRecord,
                    onOpenModule = { navController.navigate(it) }
                )
            }
            composable("feixe") { ModuleScreen("FEIXE", "Diagnóstico TCP", "Scanner controlado de portas e latência. A implementação de medição real será adicionada na Fase 2.") }
            composable("payload") { ModuleScreen("FEIXE.PAYLOAD", "Análise de payload", "Módulo central: padrões, integridade, compressão e visualização hexadecimal. Implementação na Fase 3.") }
            composable("dns") { ModuleScreen("DENSIDADE", "Diagnóstico DNS", "Comparação entre resolvedor do sistema e DNS over HTTPS. Implementação na Fase 2.") }
            composable("reports") { ModuleScreen("RADIOGRAFIA", "Relatórios", "Histórico, baseline, exportação JSON e PDF. Implementação nas fases seguintes.") }
        }
    }
}

@Composable
private fun DashboardScreen(
    demoMode: Boolean,
    onDemoChanged: (Boolean) -> Unit,
    onAddDemoRecord: () -> Unit,
    onOpenModule: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(Void, Panel, Void))
            )
            .padding(horizontal = 18.dp),
        contentPadding = PaddingValues(top = 22.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                text = "R A I O - X",
                color = XrayGreen,
                style = MaterialTheme.typography.headlineMedium,
                letterSpacing = 5.sp
            )
            Text(
                text = "RADIOGRAFIA DE REDES MÓVEIS",
                color = XrayCyan,
                style = MaterialTheme.typography.labelSmall,
                letterSpacing = 2.sp
            )
            Spacer(Modifier.height(12.dp))
            Text(
                text = "NETWORK DIAGNOSTICS // PORTABLE STATION",
                color = Dim,
                style = MaterialTheme.typography.labelSmall
            )
        }

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Panel),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, GridLine, RoundedCornerShape(14.dp))
            ) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("SISTEMA", color = XrayCyan, style = MaterialTheme.typography.labelLarge)
                    Text("ESTAÇÃO PRONTA", color = XrayGreen, style = MaterialTheme.typography.titleLarge)
                    Text("Fundação instalada. Os módulos serão ativados progressivamente.", color = TextPrimary)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("MODO DEMONSTRAÇÃO", color = XrayAmber, modifier = Modifier.weight(1f))
                        Switch(checked = demoMode, onCheckedChange = onDemoChanged)
                    }
                    if (demoMode) {
                        Text("MOCK DATA ATIVO — valores simulados, não são medições reais.", color = XrayAmber, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }

        item {
            Text("MÓDULOS DE DIAGNÓSTICO", color = XrayGreen, style = MaterialTheme.typography.titleMedium)
        }

        items(
            listOf(
                Triple("FEIXE", "TCP / PORT SCANNER", "feixe"),
                Triple("FEIXE.PAYLOAD", "PAYLOAD / HEX / INTEGRITY", "payload"),
                Triple("DENSIDADE", "DNS / DoH ANALYSIS", "dns"),
                Triple("RADIOGRAFIA", "REPORTS / BASELINE", "reports")
            )
        ) { module ->
            ModuleCard(module.first, module.second) { onOpenModule(module.third) }
        }

        item {
            Button(
                onClick = onAddDemoRecord,
                colors = ButtonDefaults.buttonColors(containerColor = XrayGreen, contentColor = Void),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("CRIAR REGISTO DEMONSTRATIVO")
            }
        }

        item {
            Text(
                "RAIO-X // BUILD 0.1.0 // PHASE 1",
                color = Dim,
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}

@Composable
private fun ModuleCard(title: String, subtitle: String, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        colors = CardDefaults.cardColors(containerColor = Panel),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, GridLine, RoundedCornerShape(12.dp))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier
                    .size(9.dp)
                    .background(XrayGreen, RoundedCornerShape(50))
            )
            Column(Modifier.padding(start = 13.dp).weight(1f)) {
                Text(title, color = XrayGreen, style = MaterialTheme.typography.titleMedium)
                Text(subtitle, color = Dim, style = MaterialTheme.typography.labelSmall)
            }
            Text("›", color = XrayCyan, style = MaterialTheme.typography.headlineMedium)
        }
    }
}

@Composable
private fun ModuleScreen(title: String, subtitle: String, description: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Void)
            .padding(22.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("RAIO-X // MODULE", color = Dim, style = MaterialTheme.typography.labelSmall)
        Text(title, color = XrayGreen, style = MaterialTheme.typography.headlineMedium)
        Text(subtitle, color = XrayCyan, style = MaterialTheme.typography.titleMedium)
        Card(colors = CardDefaults.cardColors(containerColor = Panel)) {
            Text(description, color = TextPrimary, modifier = Modifier.padding(18.dp))
        }
        Text("STATUS: FOUNDATION READY", color = XrayAmber, style = MaterialTheme.typography.labelMedium)
    }
}
