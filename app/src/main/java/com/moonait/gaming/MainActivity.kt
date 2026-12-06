package com.moonait.gaming

import android.content.Intent
import android.content.pm.ApplicationInfo
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Midnight = Color(0xFF080D19)
private val Panel = Color(0xFF121D30)
private val Blue = Color(0xFF75A5FF)
private val Muted = Color(0xFF91A3C1)

data class GameApp(
    val label: String,
    val packageName: String,
    val isGameCategory: Boolean
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MoonaitApp() }
    }
}

@Composable
fun MoonaitApp() {
    val context = LocalContext.current
    var selectedTab by remember { mutableStateOf("Início") }
    var apps by remember { mutableStateOf(emptyList<GameApp>()) }
    var selected by remember { mutableStateOf<GameApp?>(null) }

    fun scanApps() {
        val pm = context.packageManager
        val intent = Intent(Intent.ACTION_MAIN, null).addCategory(Intent.CATEGORY_LAUNCHER)
        apps = pm.queryIntentActivities(intent, 0)
            .mapNotNull { resolve ->
                val info = resolve.activityInfo.applicationInfo
                if (info.packageName == context.packageName) null
                else GameApp(
                    label = resolve.loadLabel(pm).toString(),
                    packageName = info.packageName,
                    isGameCategory = info.category == ApplicationInfo.CATEGORY_GAME
                )
            }
            .distinctBy { it.packageName }
            .sortedBy { it.label.lowercase() }
    }

    LaunchedEffect(Unit) { scanApps() }

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = Midnight,
            surface = Panel,
            primary = Blue,
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        Scaffold(
            containerColor = Midnight,
            bottomBar = {
                NavigationBar(containerColor = Panel, contentColor = Blue) {
                    listOf("Início", "Biblioteca", "Coleções", "Config.").forEach { tab ->
                        NavigationBarItem(
                            selected = selectedTab == tab,
                            onClick = { selectedTab = tab },
                            icon = {
                                Icon(
                                    when (tab) {
                                        "Início" -> Icons.Default.Home
                                        "Biblioteca" -> Icons.Default.VideogameAsset
                                        "Coleções" -> Icons.Default.Collections
                                        else -> Icons.Default.Settings
                                    }, contentDescription = tab
                                )
                            },
                            label = { Text(tab, fontSize = 10.sp) }
                        )
                    }
                }
            }
        ) { padding ->
            Column(
                Modifier.fillMaxSize().padding(padding)
                    .background(Midnight).padding(horizontal = 18.dp)
            ) {
                Spacer(Modifier.height(18.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("MOONAIT", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Black)
                        Text("G A M I N G", color = Blue, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                    Surface(color = Panel, shape = RoundedCornerShape(50)) {
                        Text("BUILD 001", color = Muted, modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp), fontSize = 10.sp)
                    }
                }
                Spacer(Modifier.height(22.dp))

                when (selectedTab) {
                    "Início" -> {
                        Text("BEM-VINDO DE VOLTA", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(10.dp))
                        Surface(color = Panel, shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(20.dp)) {
                                Text("SUA COLEÇÃO.\nSEU CONSOLE.", color = Color.White, fontSize = 27.sp, lineHeight = 32.sp, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(8.dp))
                                Text("Um lugar para todos os seus jogos.", color = Muted, fontSize = 13.sp)
                                Spacer(Modifier.height(18.dp))
                                Button(onClick = { selectedTab = "Biblioteca" }) {
                                    Text("Abrir biblioteca")
                                    Spacer(Modifier.width(8.dp))
                                    Icon(Icons.Default.ArrowForward, null)
                                }
                            }
                        }
                        Spacer(Modifier.height(22.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("JOGOS DETECTADOS", color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                            Text("${apps.size}", color = Blue, fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.height(8.dp))
                        Text("A biblioteca inicial já consegue listar aplicativos que podem ser abertos. A classificação e as capas personalizadas virão nas próximas etapas.", color = Muted, fontSize = 12.sp, lineHeight = 18.sp)
                    }
                    "Biblioteca" -> {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("SUA BIBLIOTECA", color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                            IconButton(onClick = { scanApps() }) { Icon(Icons.Default.Refresh, "Atualizar", tint = Blue) }
                        }
                        Text("${apps.size} aplicativos iniciáveis encontrados", color = Muted, fontSize = 12.sp)
                        Spacer(Modifier.height(10.dp))
                        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(apps) { app ->
                                Surface(
                                    color = if (selected?.packageName == app.packageName) Color(0xFF20375B) else Panel,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier.fillMaxWidth().clickable { selected = app }
                                ) {
                                    Row(Modifier.padding(13.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            if (app.isGameCategory) Icons.Default.SportsEsports else Icons.Default.Apps,
                                            contentDescription = null, tint = Blue, modifier = Modifier.size(27.dp)
                                        )
                                        Spacer(Modifier.width(12.dp))
                                        Column(Modifier.weight(1f)) {
                                            Text(app.label, color = Color.White, fontWeight = FontWeight.SemiBold)
                                            Text(if (app.isGameCategory) "CATEGORIA ANDROID: JOGO" else "APLICATIVO INICIÁVEL", color = Muted, fontSize = 9.sp)
                                        }
                                        if (selected?.packageName == app.packageName) Icon(Icons.Default.CheckCircle, null, tint = Blue)
                                    }
                                }
                            }
                        }
                        selected?.let { game ->
                            Spacer(Modifier.height(8.dp))
                            Button(
                                onClick = {
                                    context.packageManager.getLaunchIntentForPackage(game.packageName)?.let(context::startActivity)
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(Icons.Default.PlayArrow, null)
                                Spacer(Modifier.width(6.dp))
                                Text("INICIAR ${game.label.uppercase()}")
                            }
                        }
                    }
                    "Coleções" -> {
                        Text("SUAS PLATAFORMAS", color = Color.White, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(12.dp))
                        listOf("Native Ports", "PC Ports", "Emulação", "Android").forEach { name ->
                            Surface(color = Panel, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth().padding(bottom = 9.dp)) {
                                Row(Modifier.padding(17.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Folder, null, tint = Blue)
                                    Spacer(Modifier.width(12.dp))
                                    Text(name, color = Color.White, fontWeight = FontWeight.SemiBold)
                                }
                            }
                        }
                    }
                    else -> {
                        Text("CONFIGURAÇÕES", color = Color.White, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(12.dp))
                        Text("Moonait Gaming · versão 0.1.0", color = Muted)
                        Text("Tema Midnight Blue", color = Muted)
                        Text("Biblioteca local no dispositivo", color = Muted)
                    }
                }
            }
        }
    }
}
