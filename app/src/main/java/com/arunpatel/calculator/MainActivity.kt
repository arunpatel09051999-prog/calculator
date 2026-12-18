
package com.arunpatel.calculator

import android.app.Activity
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            val webView = WebView(this)
            webView.settings.javaScriptEnabled = true
            webView.settings.domStorageEnabled = true
            webView.settings.allowFileAccess = true
            webView.webViewClient = WebViewClient()

            setContentView(webView)
            webView.loadUrl("file:///android_asset/index.html")

        } catch (e: Exception) {
            val error = TextView(this)
            error.text = "APP ERROR:\n${e.javaClass.name}\n${e.message}"
            setContentView(error)
        }
    }
}
