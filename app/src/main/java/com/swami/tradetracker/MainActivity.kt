package com.swami.tradetracker

import android.app.Activity
import android.content.ContentValues
import android.content.Context
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.print.PrintAttributes
import android.print.PrintManager
import android.provider.MediaStore
import android.webkit.JavascriptInterface
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import java.io.File

class MainActivity : Activity() {

    private lateinit var web: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.parseColor("#E8731A")
        web = WebView(this)
        setContentView(web)
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true   // keeps trades saved (localStorage)
        web.webViewClient = WebViewClient()
        web.addJavascriptInterface(Bridge(), "Android")
        web.loadUrl("file:///android_asset/index.html")
    }

    private fun toast(msg: String) =
        runOnUiThread { Toast.makeText(this, msg, Toast.LENGTH_LONG).show() }

    inner class Bridge {
        // Called from the web page: Download CSV
        @JavascriptInterface
        fun saveCsv(name: String, text: String) {
            try {
                val msg: String
                if (Build.VERSION.SDK_INT >= 29) {
                    val values = ContentValues().apply {
                        put(MediaStore.Downloads.DISPLAY_NAME, name)
                        put(MediaStore.Downloads.MIME_TYPE, "text/csv")
                        put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS)
                    }
                    val uri = contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values)!!
                    contentResolver.openOutputStream(uri)!!.use { it.write(text.toByteArray()) }
                    msg = "Saved in Downloads: $name"
                } else {
                    val dir = getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS)!!
                    val file = File(dir, name)
                    file.writeText(text)
                    msg = "Saved: ${file.absolutePath}"
                }
                toast(msg)
            } catch (e: Exception) {
                toast("Could not save file: ${e.message}")
            }
        }

        // Called from the web page: Download PDF (choose "Save as PDF" in the print screen)
        @JavascriptInterface
        fun printPage() {
            runOnUiThread {
                val pm = getSystemService(Context.PRINT_SERVICE) as PrintManager
                pm.print("Trade Report", web.createPrintDocumentAdapter("Trade Report"),
                    PrintAttributes.Builder().build())
            }
        }
    }
}
