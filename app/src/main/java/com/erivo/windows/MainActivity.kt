package com.erivo.windows

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.View
import android.view.Gravity
import android.view.WindowManager
import android.view.inputmethod.EditorInfo
import android.webkit.CookieManager
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var desktop: WebView
    private lateinit var urlBox: EditText
    private lateinit var status: TextView
    private lateinit var keyboardPanel: LinearLayout
    private val prefs by lazy { getSharedPreferences("erivo", MODE_PRIVATE) }
    private val defaultUrl = "https://silver-adventure-7v6gxw4w4jpjc4jp-6080.app.github.dev/vnc.html"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(10, 14, 25)
        window.navigationBarColor = Color.rgb(10, 14, 25)
        window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE)
        buildScreen()
    }

    private fun buildScreen() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(10, 8, 10, 6)
            setBackgroundColor(Color.rgb(10, 14, 25))
        }
        root.addView(TextView(this).apply {
            text = "ERIVO WINDOWS  •  CLOUD DESKTOP"
            textSize = 16f
            setTextColor(Color.WHITE)
            setPadding(4, 8, 4, 10)
        })
        val connectRow = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        urlBox = EditText(this).apply {
            setSingleLine(true)
            textSize = 12f
            setTextColor(Color.WHITE)
            setHintTextColor(Color.LTGRAY)
            hint = "Private Codespace desktop link"
            setText(prefs.getString("url", defaultUrl))
            imeOptions = EditorInfo.IME_ACTION_GO
            setBackgroundColor(Color.rgb(28, 36, 54))
        }
        connectRow.addView(urlBox, LinearLayout.LayoutParams(0, 48, 1f))
        connectRow.addView(button("Connect") { connectDesktop() }, LinearLayout.LayoutParams(-2, 48))
        root.addView(connectRow)
        status = TextView(this).apply {
            text = "Connecting to your private desktop…"
            textSize = 11f
            setTextColor(Color.rgb(150, 190, 220))
            setPadding(4, 5, 4, 5)
        }
        root.addView(status)
        desktop = WebView(this).apply {
            setBackgroundColor(Color.BLACK)
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.useWideViewPort = true
            settings.loadWithOverviewMode = true
            settings.builtInZoomControls = true
            settings.displayZoomControls = false
            webChromeClient = WebChromeClient()
            webViewClient = object : WebViewClient() {
                override fun onPageStarted(view: WebView?, url: String?, favicon: android.graphics.Bitmap?) {
                    status.text = "Opening Cloud Desktop…"
                }
                override fun onPageFinished(view: WebView?, url: String?) {
                    status.text = "Loaded. Sign in to GitHub if asked, then tap Connect in noVNC."
                    CookieManager.getInstance().flush()
                }
            }
        }
        CookieManager.getInstance().setAcceptCookie(true)
        CookieManager.getInstance().setAcceptThirdPartyCookies(desktop, true)
        root.addView(desktop, LinearLayout.LayoutParams(-1, 0, 1f))

        val toolbar = LinearLayout(this).apply { gravity = Gravity.CENTER }
        listOf("Keyboard", "Ctrl", "Alt", "Shift", "Esc", "Full").forEach { label ->
            toolbar.addView(button(label) {
                if (label == "Keyboard") keyboardPanel.visibility =
                    if (keyboardPanel.visibility == View.VISIBLE) View.GONE else View.VISIBLE
                else if (label == "Full") fullscreen()
                else sendKey(label)
            }, LinearLayout.LayoutParams(0, 42, 1f).apply { setMargins(2, 3, 2, 3) })
        }
        root.addView(toolbar)
        val extra = LinearLayout(this).apply { gravity = Gravity.CENTER }
        listOf("Tab", "Enter", "Backspace", "↑", "↓", "Reconnect").forEach { label ->
            extra.addView(button(label) {
                if (label == "Reconnect") connectDesktop() else sendKey(label)
            }, LinearLayout.LayoutParams(0, 40, 1f).apply { setMargins(2, 1, 2, 2) })
        }
        root.addView(extra)
        keyboardPanel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            visibility = View.GONE
        }
        val rows = listOf(
            listOf("1","2","3","4","5","6","7","8","9","0"),
            listOf("Q","W","E","R","T","Y","U","I","O","P"),
            listOf("A","S","D","F","G","H","J","K","L"),
            listOf("Z","X","C","V","B","N","M","Space")
        )
        rows.forEach { row ->
            val line = LinearLayout(this).apply { gravity = Gravity.CENTER }
            row.forEach { key ->
                line.addView(button(key) { sendKey(key) },
                    LinearLayout.LayoutParams(0, 36, if (key == "Space") 2f else 1f).apply { setMargins(2, 1, 2, 1) })
            }
            keyboardPanel.addView(line)
        }
        root.addView(keyboardPanel)
        setContentView(root)
        urlBox.setOnEditorActionListener { _, action, _ ->
            if (action == EditorInfo.IME_ACTION_GO) { connectDesktop(); true } else false
        }
        connectDesktop()
    }

    private fun button(label: String, action: () -> Unit) = Button(this).apply {
        text = label
        textSize = 10f
        isAllCaps = false
        setTextColor(Color.WHITE)
        setBackgroundColor(Color.rgb(34, 52, 78))
        setOnClickListener { action() }
    }

    private fun connectDesktop() {
        var target = urlBox.text.toString().trim()
        if (target.isEmpty()) { urlBox.error = "Enter the private desktop URL"; return }
        if (!target.startsWith("https://")) target = "https://" + target
        if (!target.endsWith("/vnc.html") && !target.endsWith("/")) target += "/vnc.html"
        prefs.edit().putString("url", target).apply()
        status.text = "Connecting…"
        desktop.loadUrl(target)
    }

    private fun sendKey(key: String) {
        val value = when (key) {
            "Space" -> " "
            "↑" -> "ArrowUp"
            "↓" -> "ArrowDown"
            "Esc" -> "Escape"
            else -> key
        }
        val safe = value.replace("\\", "\\\\").replace("'", "\\'")
        val script = "(function(){var k='" + safe + "';var c=k.length===1?k.toUpperCase():k;" +
            "var n=({Enter:13,Tab:9,Backspace:8,Escape:27,ArrowUp:38,ArrowDown:40,' ':32}[k]||0);" +
            "['keydown','keypress','keyup'].forEach(function(t){var e=new KeyboardEvent(t,{key:k,code:c,keyCode:n,which:n,bubbles:true,cancelable:true});document.dispatchEvent(e);document.activeElement.dispatchEvent(e);});})();"
        desktop.evaluateJavascript(script, null)
    }

    @Suppress("DEPRECATION")
    private fun fullscreen() {
        val hidden = (window.decorView.systemUiVisibility and View.SYSTEM_UI_FLAG_FULLSCREEN) != 0
        window.decorView.systemUiVisibility = if (hidden) View.SYSTEM_UI_FLAG_VISIBLE else
            View.SYSTEM_UI_FLAG_FULLSCREEN or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
    }

    @Suppress("DEPRECATION")
    override fun onBackPressed() {
        if (::desktop.isInitialized && desktop.canGoBack()) desktop.goBack() else super.onBackPressed()
    }

    override fun onDestroy() {
        if (::desktop.isInitialized) desktop.destroy()
        super.onDestroy()
    }
}
