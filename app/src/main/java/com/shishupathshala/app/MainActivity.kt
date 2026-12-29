package com.shishupathshala.app

import android.os.Bundle
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

private val Sky = Color(0xFFE8F8FF)
private val Navy = Color(0xFF123C83)
private val cards = listOf(
    LearningCard("বাংলা বর্ণমালা", "অ আ ই ঈ", "📚", Color(0xFFFF477E), "bangla"),
    LearningCard("English Alphabet", "A B C D", "🔤", Color(0xFF2878E8), "english"),
    LearningCard("সংখ্যা শেখা", "১ ২ ৩ ৪", "🔢", Color(0xFF20A64A), "numbers"),
    LearningCard("ছড়া ও গল্প", "মজার গল্প", "🎵", Color(0xFF8B42D8), "stories"),
    LearningCard("প্রাণী ও পাখি", "ছবি দেখে শিখি", "🐯", Color(0xFFFF941F), "animals"),
    LearningCard("ইসলামিক ও নৈতিক শিক্ষা", "দোয়া, আদব ও ভালো কাজ", "🕌", Color(0xFF079A83), "islamic"),
    LearningCard("শুনে শেখা", "উচ্চারণ শুনি", "🎧", Color(0xFF00A9A0), "listen"),
    LearningCard("ছোট্ট কুইজ", "খেলে খেলে শিখি", "🏆", Color(0xFF2878E8), "quiz"),
    LearningCard("আমার অগ্রগতি", "কতটুকু শিখলাম", "⭐", Color(0xFF20A64A), "progress")
)
data class LearningCard(val title:String,val subtitle:String,val emoji:String,val color:Color,val key:String)

class MainActivity : ComponentActivity() {
    private var tts: TextToSpeech? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tts = TextToSpeech(this) { status -> if (status == TextToSpeech.SUCCESS) tts?.language = Locale("bn", "BD") }
        val prefs = getSharedPreferences("shishu_progress", MODE_PRIVATE)
        setContent { MaterialTheme { ShishuApp(
            speak = { text -> tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "shishu") },
            saved = prefs.getInt("learned", 0),
            onLearned = { prefs.edit().putInt("learned", it).apply() }
        ) } }
    }
    override fun onDestroy() { tts?.shutdown(); super.onDestroy() }
}

@Composable
fun ShishuApp(speak:(String)->Unit, saved:Int, onLearned:(Int)->Unit) {
    var selected by remember { mutableStateOf<LearningCard?>(null) }
    var learned by remember { mutableIntStateOf(saved) }
    Surface(Modifier.fillMaxSize(), color = Sky) {
        if (selected == null) {
            Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("📘", fontSize = 34.sp)
                    Spacer(Modifier.width(8.dp))
                    Column(Modifier.weight(1f)) {
                        Text("শিশু পাঠশালা", fontSize = 27.sp, fontWeight = FontWeight.ExtraBold, color = Navy)
                        Text("শেখো, বড় হও, এগিয়ে যাও", color = Color(0xFF168B48), fontWeight = FontWeight.Bold)
                    }
                    Icon(Icons.Default.Settings, contentDescription = "Settings", tint = Navy)
                }
                Spacer(Modifier.height(16.dp))
                Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF43C8F4)), shape = RoundedCornerShape(26.dp)) {
                    Column(Modifier.fillMaxWidth().padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("🌈  ☁️  🌳", fontSize = 25.sp)
                        Text("চলো, আজ নতুন কিছু শিখি!", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White, textAlign = TextAlign.Center)
                        Text("বাংলা • English • সংখ্যা • ইসলামিক শিক্ষা", color = Color.White, textAlign = TextAlign.Center)
                        Text("👶🏻  📖  ✏️", fontSize = 38.sp)
                    }
                }
                Spacer(Modifier.height(16.dp))
                Text("আমার শেখার জগৎ", fontSize = 21.sp, fontWeight = FontWeight.Bold, color = Navy)
                Spacer(Modifier.height(10.dp))
                LazyVerticalGrid(columns = GridCells.Fixed(2), modifier = Modifier.height(510.dp), verticalArrangement = Arrangement.spacedBy(10.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(cards) { card ->
                        Card(Modifier.fillMaxWidth().height(102.dp).clickable { selected = card }, colors = CardDefaults.cardColors(containerColor = card.color), shape = RoundedCornerShape(20.dp)) {
                            Row(Modifier.fillMaxSize().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                Text(card.emoji, fontSize = 29.sp)
                                Spacer(Modifier.width(8.dp))
                                Column {
                                    Text(card.title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                    Text(card.subtitle, color = Color.White, fontSize = 11.sp)
                                }
                            }
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))
                Text("⭐ শেখার অগ্রগতি: ${learned}টি বিষয়", color = Navy, fontWeight = FontWeight.Bold)
                Text("শিশুর হাসিতেই আনন্দ, শেখাতেই ভবিষ্যৎ ❤️", color = Color(0xFF168B48), modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
            }
        } else {
            LearningScreen(card = selected!!, speak = speak, onBack = { selected = null }, onDone = { learned += 1; onLearned(learned) })
        }
    }
}

@Composable
fun LearningScreen(card:LearningCard, speak:(String)->Unit, onBack:()->Unit, onDone:()->Unit) {
    val content = when(card.key) {
        "bangla" -> listOf("অ — অজগর","আ — আম","ই — ইলিশ","ঈ — ঈগল","উ — উট")
        "english" -> listOf("A — Apple","B — Ball","C — Cat","D — Dog","E — Elephant")
        "numbers" -> listOf("১ — এক","২ — দুই","৩ — তিন","৪ — চার","৫ — পাঁচ","6 — Six","7 — Seven")
        "animals" -> listOf("🐯 — বাঘ","🐘 — হাতি","🐦 — পাখি","🐱 — বিড়াল","🐟 — মাছ")
        "stories" -> listOf("এক ছিল ছোট্ট পাখি। সে প্রতিদিন নতুন কিছু শিখত।","সৎ থাকব, সবাইকে ভালোবাসব।")
        "islamic" -> listOf(
            "بِسْمِ اللَّهِ — বিসমিল্লাহ: ভালো কাজের শুরুতে আল্লাহর নাম নিই",
            "السَّلَامُ عَلَيْكُمْ — আসসালামু আলাইকুম: সালাম দেওয়া",
            "سُبْحَانَ اللَّهِ — সুবহানাল্লাহ",
            "নামাজ: প্রতিদিন পাঁচ ওয়াক্ত নামাজ আদায় করি",
            "অজু: নামাজের আগে নিয়ম মেনে অজু করি",
            "মা-বাবাকে সম্মান করি এবং কথা শুনি",
            "সত্য কথা বলি, মিথ্যা বলি না",
            "অন্যকে সাহায্য করি, কাউকে কষ্ট দিই না",
            "খাবারের আগে বিসমিল্লাহ বলি, শেষে আলহামদুলিল্লাহ বলি"
        )
        "listen" -> listOf("অ — অজগর","A — Apple","১ — এক","আম — Mango")
        "quiz" -> listOf("অ দিয়ে অজগর","A দিয়ে Apple","২ এর পর ৩","ভালো কাজ করলে কী বলব? — আলহামদুলিল্লাহ")
        else -> listOf("বাংলা বর্ণমালা","English Alphabet","সংখ্যা","ছড়া ও গল্প")
    }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp)) {
        Text("‹  ফিরে যাই", color = Navy, fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.clickable { onBack() }.padding(vertical = 8.dp))
        Text(card.emoji, fontSize = 48.sp)
        Text(card.title, fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, color = Navy)
        Text("দেখি, শুনি, শিখি!", color = Color(0xFF168B48))
        Spacer(Modifier.height(18.dp))
        content.forEach { item ->
            Card(Modifier.fillMaxWidth().padding(bottom = 10.dp).clickable { speak(item) }, colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(18.dp)) {
                Row(Modifier.fillMaxWidth().padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(item, Modifier.weight(1f), fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Navy)
                    IconButton(onClick = { speak(item) }) { Icon(Icons.Default.VolumeUp, contentDescription = "শুনুন", tint = Color(0xFF168B48)) }
                }
            }
        }
        Button(onClick = onDone, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF168B48))) { Text("আজকের শেখা সম্পন্ন ✓") }
    }
}
