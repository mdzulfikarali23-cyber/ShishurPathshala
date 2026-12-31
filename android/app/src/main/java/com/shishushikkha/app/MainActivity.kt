package com.shishushikkha.app

import android.app.Activity
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.WebChromeClient
import android.webkit.JavascriptInterface
import android.speech.tts.TextToSpeech
import java.util.Locale

class MainActivity : Activity() {
    private lateinit var web: WebView
    private var tts: TextToSpeech? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tts = TextToSpeech(this) { status -> if (status == TextToSpeech.SUCCESS) tts?.language = Locale("bn", "BD") }
        web = WebView(this)
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.webViewClient = WebViewClient()
        web.webChromeClient = WebChromeClient()
        web.addJavascriptInterface(SpeechBridge(), "AndroidSpeech")
        web.loadUrl("file:///android_asset/index.html")
        setContentView(web)
    }
    inner class SpeechBridge {
        @JavascriptInterface fun speak(message: String, language: String) {
            runOnUiThread {
                tts?.language = if (language.startsWith("ar")) Locale("ar") else Locale("bn", "BD")
                tts?.speak(message, TextToSpeech.QUEUE_FLUSH, null, "shishu")
            }
        }
    }
    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        if (::web.isInitialized && web.canGoBack()) web.goBack() else super.onBackPressed()
    }
    override fun onDestroy() { tts?.stop(); tts?.shutdown(); if (::web.isInitialized) web.destroy(); super.onDestroy() }
}
