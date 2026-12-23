
package com.freeclaudecode.android

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val prefs by lazy { getSharedPreferences("fcc", MODE_PRIVATE) }
    private lateinit var root: LinearLayout
    private lateinit var web: WebView
    private lateinit var address: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showConnectScreen()
    }

    private fun showConnectScreen() {
        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 36, 28, 24)
            setBackgroundColor(Color.rgb(18, 20, 29))
        }

        val title = TextView(this).apply {
            text = "Free Claude Code"
            textSize = 26f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val hint = TextView(this).apply {
            text = "اتصل بخادمك الآمن لفتح واجهة Free Claude Code.\nأدخل رابط Render بعد نجاح النشر."
            textSize = 16f
            setTextColor(Color.LTGRAY)
            setPadding(0, 24, 0, 20)
        }

        address = EditText(this).apply {
            this.hint = "https://your-service.onrender.com"
            setSingleLine(true)
            setTextColor(Color.WHITE)
            setHintTextColor(Color.GRAY)
            setText(prefs.getString("url", "") ?: "")
        }

        val open = Button(this).apply {
            text = "اتصال بالخادم"
            setOnClickListener {
                connect(address.text.toString().trim())
            }
        }

        root.addView(title, matchWrap())
        root.addView(hint, matchWrap())
        root.addView(address, matchWrap())
        root.addView(open, matchWrap())

        setContentView(root)
    }

    private fun connect(raw: String) {
        val url = raw.trim().trimEnd('/')

        if (!url.startsWith("https://")) {
            Toast.makeText(
                this,
                "استخدم رابط HTTPS صالحاً",
                Toast.LENGTH_LONG
            ).show()
            return
        }

        prefs.edit().putString("url", url).apply()
        showWeb(url)
    }

    private fun showWeb(url: String) {
        web = WebView(this).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.javaScriptCanOpenWindowsAutomatically = false
            webViewClient = WebViewClient()
            webChromeClient = WebChromeClient()
            setBackgroundColor(Color.WHITE)
            loadUrl(url)
        }

        setContentView(web)
    }

    override fun onBackPressed() {
        if (::web.isInitialized && web.canGoBack()) {
            web.goBack()
        } else {
            showConnectScreen()
        }
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT,
        LinearLayout.LayoutParams.WRAP_CONTENT
    ).apply {
        bottomMargin = 16
    }
}
