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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

private val Sky = Color(0xFFF1F7FF)
private val Navy = Color(0xFF123C83)
private val cards = listOf(
    LearningCard("বাংলা বর্ণমালা","অ আ ই ঈ","📚",Color(0xFFFF477E),"bangla"),
    LearningCard("English Alphabet","A B C D","🔤",Color(0xFF2878E8),"english"),
    LearningCard("সংখ্যা শেখা","১ ২ ৩ ৪","🔢",Color(0xFF20A64A),"numbers"),
    LearningCard("প্রাণী ও পাখি","ছবি দেখে শিখি","🦁",Color(0xFFFF941F),"animals"),
    LearningCard("গল্প ও ছড়া","মজার গল্প","🎵",Color(0xFF8B42D8),"stories"),
    LearningCard("আরবি হরফ","ا ب ت ث","🕌",Color(0xFF168B68),"arabic"),
    LearningCard("দোয়া ও ছোট সূরা","শুনি ও শিখি","🤲",Color(0xFF0B927E),"dua"),
    LearningCard("নামাজ ও অজু","ধাপে ধাপে শিখি","🌙",Color(0xFF2878B8),"prayer"),
    LearningCard("নৈতিক শিক্ষা","ভালো মানুষ হই","❤️",Color(0xFFE65B75),"manners"),
    LearningCard("ইসলামিক গল্প","শিক্ষণীয় কাহিনি","📖",Color(0xFF6C55C8),"islamicStories"),
    LearningCard("ছবি আঁকি","রং করি","🎨",Color(0xFFE78A20),"drawing"),
    LearningCard("মজার কুইজ","খেলে খেলে শিখি","🏆",Color(0xFF2878E8),"quiz"),
    LearningCard("আমার অগ্রগতি","কতটুকু শিখলাম","⭐",Color(0xFF20A64A),"progress")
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
                    Text("🌈", fontSize = 38.sp)
                    Spacer(Modifier.width(8.dp))
                    Column(Modifier.weight(1f)) {
                        Text("শিশুর পাঠশালা", fontSize = 29.sp, fontWeight = FontWeight.ExtraBold, color = Navy)
                        Text("শেখা হোক আনন্দে", color = Color(0xFF168B48), fontWeight = FontWeight.Bold)
                    }
                    Icon(Icons.Default.MenuBook, contentDescription = "শিক্ষা", tint = Navy, modifier = Modifier.size(32.dp))
                }
                Spacer(Modifier.height(16.dp))
                Card(shape = RoundedCornerShape(30.dp), elevation = CardDefaults.cardElevation(14.dp)) {
                    Box(Modifier.fillMaxWidth().background(Brush.linearGradient(listOf(Color(0xFF16B9F2), Color(0xFF1764C8)))).padding(20.dp)) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                            Text("☁️       ☀️", fontSize = 30.sp)
                            Text("চলো, আজ নতুন কিছু শিখি!", fontSize = 23.sp, fontWeight = FontWeight.ExtraBold, color = Color.White, textAlign = TextAlign.Center)
                            Text("দেখি • শুনি • শিখি • আনন্দ করি", color = Color.White)
                            Text("🧒🏻   📚   ✏️", fontSize = 48.sp)
                        }
                    }
                }
                Spacer(Modifier.height(18.dp))
                Text("আমার শেখার জগৎ", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = Navy)
                Text("যে বিষয় শিখতে চাও, সেটিতে চাপ দাও", fontSize = 13.sp, color = Color.DarkGray)
                Spacer(Modifier.height(12.dp))
                LazyVerticalGrid(columns = GridCells.Fixed(2), modifier = Modifier.height(1000.dp), verticalArrangement = Arrangement.spacedBy(12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(cards) { card ->
                        Card(Modifier.fillMaxWidth().height(154.dp).clickable { selected = card }, shape = RoundedCornerShape(26.dp), elevation = CardDefaults.cardElevation(12.dp)) {
                            Box(Modifier.fillMaxSize().background(Brush.linearGradient(listOf(card.color, card.color.copy(alpha=0.72f)))).padding(12.dp)) {
                                Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                                    Text(card.emoji, fontSize = 48.sp)
                                    Text(card.title, color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 17.sp, textAlign = TextAlign.Center)
                                    Text(card.subtitle, color = Color.White, fontSize = 12.sp, textAlign = TextAlign.Center)
                                }
                            }
                        }
                    }
                }
                Spacer(Modifier.height(14.dp))
                Text("⭐ শেখার অগ্রগতি: ${learned}টি বিষয়", color = Navy, fontWeight = FontWeight.Bold)
                Text("শিশুর হাসিতেই আনন্দ, শেখাতেই ভবিষ্যৎ ❤️", color = Color(0xFF168B48), modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
            }
        } else {
            LearningScreen(card = selected!!, speak = speak, onBack = { selected = null }, onDone = { learned += 1; onLearned(learned) })
        }
    }
}

private fun lessonItems(key:String):List<String> = when(key) {
    "bangla" -> listOf("অ — অজগর","আ — আম","ই — ইলিশ","ঈ — ঈগল","উ — উট","ঊ — ঊষা")
    "english" -> listOf("A — Apple 🍎","B — Ball ⚽","C — Cat 🐱","D — Dog 🐶","E — Elephant 🐘")
    "numbers" -> listOf("১ — এক","২ — দুই","৩ — তিন","৪ — চার","৫ — পাঁচ","৬ — ছয়")
    "animals" -> listOf("🦁 — সিংহ","🐘 — হাতি","🐦 — পাখি","🐱 — বিড়াল","🐟 — মাছ","🐰 — খরগোশ")
    "stories" -> listOf("ছোট্ট পাখি প্রতিদিন নতুন কিছু শিখত।","সৎ থাকা একটি মহৎ গুণ।","বন্ধুকে সাহায্য করলে আনন্দ বাড়ে।")
    "arabic" -> listOf("ا — আলিফ","ب — বা","ت — তা","ث — ছা","ج — জিম","ح — হা")
    "dua" -> listOf("খাওয়ার আগে: بِسْمِ اللَّهِ","খাওয়ার পরে: الْحَمْدُ لِلَّهِ","সালাম: السَّلَامُ عَلَيْكُمْ","ঘুমের আগে আল্লাহর কাছে নিরাপত্তা চাই।","ছোট সূরা শেখা: সূরা ইখলাস, ফালাক, নাস")
    "prayer" -> listOf("১. অজুর আগে নিয়ত করি","২. দুই হাত ধুই","৩. কুলি করি ও নাকে পানি দিই","৪. মুখ ও হাত ধুই","৫. মাথা মাসেহ করি ও পা ধুই","নামাজের নিয়ম বড়দের সঙ্গে অনুশীলন করি।")
    "manners" -> listOf("সত্য কথা বলি।","মা-বাবাকে সম্মান করি।","বড়দের সালাম দিই।","ছোটদের স্নেহ করি।","কারও কষ্টের কারণ হই না।","পরিষ্কার-পরিচ্ছন্ন থাকি।","সবার সঙ্গে ভাগ করে খাই।")
    "islamicStories" -> listOf("নবী-রাসুলদের জীবনের ভালো শিক্ষা শুনি।","দয়া ও ক্ষমা সুন্দর গুণ।","প্রতিবেশীর সঙ্গে ভালো ব্যবহার করি।","প্রতিদিন একটি ভালো কাজ করি।")
    "drawing" -> listOf("🌞 সূর্য আঁকি","🌳 গাছ আঁকি","🏠 বাড়ি আঁকি","🌷 ফুলে রং করি")
    "quiz" -> listOf("অ দিয়ে কোন শব্দ? — অজগর","A দিয়ে কোন শব্দ? — Apple","২ এর পর কোন সংখ্যা? — ৩","সত্য বলা কি ভালো কাজ? — হ্যাঁ","সালামের জবাব কীভাবে দিই? — ওয়া আলাইকুমুস সালাম")
    else -> listOf("তুমি অনেক কিছু শিখেছ!","আরও শিখতে একটি বিষয় বেছে নাও।")
}

@Composable
fun LearningScreen(card:LearningCard, speak:(String)->Unit, onBack:()->Unit, onDone:()->Unit) {
    val content = lessonItems(card.key)
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("‹  ফিরে যাই", color = Navy, fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.clickable { onBack() }.padding(vertical = 8.dp))
        }
        Spacer(Modifier.height(12.dp))
        Card(shape = RoundedCornerShape(26.dp), elevation = CardDefaults.cardElevation(8.dp)) {
            Box(Modifier.fillMaxWidth().background(Brush.linearGradient(listOf(card.color, card.color.copy(alpha=0.7f)))).padding(22.dp)) {
                Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(card.emoji, fontSize = 68.sp)
                    Text(card.title, fontSize = 27.sp, fontWeight = FontWeight.ExtraBold, color = Color.White, textAlign = TextAlign.Center)
                    Text("দেখি, শুনি, শিখি!", color = Color.White, fontSize = 16.sp)
                }
            }
        }
        Spacer(Modifier.height(18.dp))
        Text("আজকের পাঠ", fontSize = 21.sp, fontWeight = FontWeight.ExtraBold, color = Navy)
        Spacer(Modifier.height(10.dp))
        content.forEachIndexed { index, item ->
            Card(Modifier.fillMaxWidth().padding(bottom = 11.dp).clickable { speak(item) }, colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(20.dp), elevation = CardDefaults.cardElevation(4.dp)) {
                Row(Modifier.fillMaxWidth().padding(17.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("${index+1}", color = card.color, fontWeight = FontWeight.ExtraBold, fontSize = 20.sp)
                    Spacer(Modifier.width(14.dp))
                    Text(item, Modifier.weight(1f), fontSize = 19.sp, fontWeight = FontWeight.Bold, color = Navy)
                    IconButton(onClick = { speak(item) }) { Icon(Icons.Default.VolumeUp, contentDescription = "শুনুন", tint = card.color) }
                }
            }
        }
        Button(onClick = onDone, modifier = Modifier.fillMaxWidth().height(54.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF168B48)), shape = RoundedCornerShape(18.dp)) {
            Text("আজকের শেখা সম্পন্ন ✓", fontSize = 17.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(20.dp))
    }
}
