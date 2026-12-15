package com.upys.smartband

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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

private val Ink = Color(0xFF101318)
private val Panel = Color(0xFF1B222B)
private val Accent = Color(0xFFFF8A36)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { UpysApp() }
    }
}

@Composable
fun UpysApp() {
    var tab by remember { mutableStateOf(0) }
    MaterialTheme(colorScheme = darkColorScheme(primary = Accent, background = Ink, surface = Panel)) {
        Scaffold(containerColor = Ink, bottomBar = {
            NavigationBar(containerColor = Panel) {
                NavigationBarItem(selected = tab == 0, onClick = { tab = 0 }, icon = { Icon(Icons.Default.Dashboard, null) }, label = { Text("Beranda") })
                NavigationBarItem(selected = tab == 1, onClick = { tab = 1 }, icon = { Icon(Icons.Default.Navigation, null) }, label = { Text("Navigasi") })
                NavigationBarItem(selected = tab == 2, onClick = { tab = 2 }, icon = { Icon(Icons.Default.Watch, null) }, label = { Text("Perangkat") })
                NavigationBarItem(selected = tab == 3, onClick = { tab = 3 }, icon = { Icon(Icons.Default.Tune, null) }, label = { Text("Fitur") })
            }
        }) { padding ->
            when (tab) {
                0 -> HomeScreen(Modifier.padding(padding))
                1 -> NavigationScreen(Modifier.padding(padding))
                2 -> DeviceScreen(Modifier.padding(padding))
                else -> FeaturesScreen(Modifier.padding(padding))
            }
        }
    }
}

@Composable private fun Header(title: String, subtitle: String) {
    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
        Text(title, fontSize = 27.sp, fontWeight = FontWeight.Bold, color = Color.White)
        Text(subtitle, color = Color.LightGray, fontSize = 13.sp)
    }
}

@Composable private fun Tile(title: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = Accent, modifier = Modifier.size(28.dp))
            Spacer(Modifier.width(14.dp))
            Column { Text(title, color = Color.LightGray, fontSize = 12.sp); Text(value, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 17.sp) }
        }
    }
}

@Composable private fun HomeScreen(modifier: Modifier = Modifier) {
    LazyColumn(modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item { Header("upy's smartband", "Companion untuk REDMI Watch 6 Active") }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF2A3039)), shape = RoundedCornerShape(22.dp)) {
                Column(Modifier.padding(20.dp)) {
                    Text("PERANGKAT UTAMA", color = Accent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Text("REDMI Watch 6 Active", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text("Koneksi dikelola bersama Mi Fitness", color = Color.LightGray, fontSize = 13.sp)
                    Spacer(Modifier.height(12.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) { Icon(Icons.Default.Bluetooth, null, tint = Accent); Spacer(Modifier.width(8.dp)); Text("Status koneksi akan ditampilkan setelah integrasi", color = Color.LightGray, fontSize = 12.sp) }
                }
            }
        }
        item { Tile("Navigasi berkendara", "Siap dikonfigurasi", Icons.Default.Navigation) }
        item { Tile("Notifikasi", "Akses notifikasi belum diaktifkan", Icons.Default.Notifications) }
        item { Tile("Kesehatan & aktivitas", "Modul tahap berikutnya", Icons.Default.Favorite) }
        item { Text("Versi 0.1.0 • Android 16", color = Color.Gray, fontSize = 11.sp) }
    }
}

@Composable private fun NavigationScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    Column(modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Header("Navigation Companion", "Teruskan petunjuk Google Maps ke notifikasi jam")
        Tile("Sumber navigasi", "Google Maps di ponsel", Icons.Default.Map)
        Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Aktifkan akses notifikasi", color = Color.White, fontWeight = FontWeight.Bold)
                Text("Agar aplikasi dapat membaca petunjuk navigasi dari notifikasi Google Maps, aktifkan akses notifikasi untuk upy's smartband. Data notifikasi diproses lokal di perangkat.", color = Color.LightGray, fontSize = 13.sp)
                Button(onClick = { context.startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)) }, colors = ButtonDefaults.buttonColors(containerColor = Accent)) { Text("Buka pengaturan", color = Ink) }
            }
        }
        Text("Catatan: pada tahap awal, Mi Fitness tetap menjadi penghubung jam. Penerusan notifikasi bergantung pada dukungan mirroring notifikasi jam dan pengaturan Mi Fitness.", color = Color.Gray, fontSize = 12.sp)
    }
}

@Composable private fun DeviceScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Header("Perangkat", "Pengelolaan koneksi dan kompatibilitas")
        Tile("Model", "REDMI Watch 6 Active", Icons.Default.Watch)
        Tile("Firmware", "3.230.201", Icons.Default.Memory)
        Tile("Metode koneksi", "Bersama Mi Fitness", Icons.Default.Bluetooth)
        Text("Pemindaian BLE dan identifikasi protokol khusus jam akan ditambahkan setelah pengujian perangkat. Aplikasi ini tidak akan mengubah firmware jam.", color = Color.Gray, fontSize = 12.sp)
    }
}

@Composable private fun FeaturesScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Header("Semua fitur", "Roadmap pengembangan")
        listOf("Navigation Companion", "Pusat notifikasi", "Statistik kesehatan", "Aktivitas & langkah", "Kontrol musik", "Temukan ponsel", "Pengingat & alarm", "Pemantau baterai", "Pengelola watch face (format didukung)").forEach { name ->
            Row(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp)).padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.CheckCircleOutline, null, tint = Accent)
                Spacer(Modifier.width(12.dp)); Text(name, color = Color.White)
                Spacer(Modifier.weight(1f)); Text("Rencana", color = Color.Gray, fontSize = 11.sp)
            }
        }
    }
}
