package com.bengsfort.webviewtest

import android.annotation.SuppressLint
import android.content.res.AssetManager
import android.os.Bundle
import android.util.Log
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private class Client(private val assetManager: AssetManager) : WebViewClient () {
        override fun shouldInterceptRequest(
            view: WebView?,
            request: WebResourceRequest?
        ): WebResourceResponse? {
            Log.d("WEB CLIENT", "Should intercept request? " + request?.url?.path.toString())

            if (request?.url?.host?.contains("bengsfort.dev") != true) {
                return null
            }

            if (request.url?.path.toString() == "/") {
                return WebResourceResponse("text/html", "utf-8", assetManager.open("index.html"))
            }

            when (request.url?.path.toString()) {
                "/" -> return WebResourceResponse("text/html", "utf-8", assetManager.open("index.html"))
                "/main.js" -> return WebResourceResponse("text/javascript", "utf-8", assetManager.open("main.js"))
                "/worker.js" -> return WebResourceResponse("text/javascript", "utf-8", assetManager.open("worker.js"))
            }

            return null
        }
    }

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        WebView.setWebContentsDebuggingEnabled(true)
        val webView = findViewById<WebView>(R.id.webview)
        val client = Client(this.assets)

        webView.settings.javaScriptEnabled = true
        webView.webViewClient = client

        webView.loadUrl("https://bengsfort.dev/")

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}