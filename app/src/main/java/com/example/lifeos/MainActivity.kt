package com.example.lifeos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF10101B)
private val Panel = Color(0xFF1D1B2C)
private val Violet = Color(0xFF9B7BFF)
private val Cyan = Color(0xFF55D6D0)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LifeOSApp() }
    }
}

@Composable
fun LifeOSApp() {
    var tasks by remember { mutableStateOf(listOf("مرور برنامه امروز", "۲۰ دقیقه مطالعه", "کمی استراحت")) }
    var newTask by remember { mutableStateOf("") }
    var completed by remember { mutableStateOf(setOf<String>()) }
    MaterialTheme(colorScheme = darkColorScheme(background = Night, surface = Panel, primary = Violet, secondary = Cyan)) {
        Column(modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF201A38), Night))).padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("LIFEOS", color = Violet, fontSize = 13.sp, fontWeight = FontWeight.Bold, letterSpacing = 3.sp)
                    Text("داشبورد زندگی تو", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
                }
                Surface(shape = RoundedCornerShape(16.dp), color = Panel) { Icon(Icons.Default.Star, null, tint = Cyan, modifier = Modifier.padding(14.dp).size(25.dp)) }
            }
            Spacer(Modifier.height(22.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard("کارها", "${tasks.size}", Modifier.weight(1f))
                StatCard("انجام‌شده", "${completed.size}", Modifier.weight(1f))
                StatCard("پیشرفت", if (tasks.isEmpty()) "0%" else "${completed.size * 100 / tasks.size}%", Modifier.weight(1f))
            }
            Spacer(Modifier.height(26.dp))
            Text("کارهای امروز", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(value = newTask, onValueChange = { newTask = it }, modifier = Modifier.weight(1f), placeholder = { Text("یک کار جدید بنویس...") }, singleLine = true, colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, focusedBorderColor = Violet, unfocusedBorderColor = Color(0xFF514A68)))
                IconButton(onClick = { if (newTask.isNotBlank()) { tasks = tasks + newTask.trim(); newTask = "" } }) { Icon(Icons.Default.Add, contentDescription = "افزودن", tint = Cyan) }
            }
            Spacer(Modifier.height(12.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(tasks) { task ->
                    Surface(color = Panel, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                        Row(Modifier.padding(horizontal = 14.dp, vertical = 13.dp), verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(checked = task in completed, onCheckedChange = { checked -> completed = if (checked) completed + task else completed - task }, colors = CheckboxDefaults.colors(checkedColor = Violet))
                            Text(task, color = if (task in completed) Color.LightGray else Color.White, modifier = Modifier.weight(1f))
                            if (task in completed) Icon(Icons.Default.CheckCircle, null, tint = Cyan)
                        }
                    }
                }
            }
            Spacer(Modifier.weight(1f))
            Text("قدم‌های کوچک، تغییرهای بزرگ.", color = Color(0xFFAAA4C0), modifier = Modifier.align(Alignment.CenterHorizontally), fontSize = 13.sp)
        }
    }
}

@Composable
fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(modifier = modifier, color = Panel, shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.padding(14.dp)) {
            Text(label, color = Color(0xFFAAA4C0), fontSize = 12.sp)
            Spacer(Modifier.height(6.dp))
            Text(value, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }
    }
}
