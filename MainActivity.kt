
package com.kingvpn

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.*
import android.net.Uri

class MainActivity : Activity() {

    private val gold = Color.rgb(220, 170, 65)
    private val black = Color.rgb(12, 12, 12)

    private lateinit var status: TextView
    private lateinit var configInfo: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 24, 28, 24)
            setBackgroundColor(black)
        }

        val title = TextView(this).apply {
            text = "KING VPN"
            textSize = 38f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(gold)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "ROYAL PROTECTION"
            textSize = 13f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        status = TextView(this).apply {
            text = "● VPN: НЕ ПОДКЛЮЧЁН"
            textSize = 16f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(gold)
            gravity = Gravity.CENTER
            background = cardBackground()
            setPadding(12, 20, 12, 20)
        }

        configInfo = TextView(this).apply {
            text = "Конфигурация не импортирована"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val connectButton = makeButton("ПОДКЛЮЧИТЬ")
        connectButton.setOnClickListener {
            Toast.makeText(
                this,
                "Сначала необходимо подключить Xray",
                Toast.LENGTH_LONG
            ).show()
        }

        val importButton = makeButton("ИМПОРТИРОВАТЬ КОНФИГ")
        importButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE)
                type = "*/*"
            }
            startActivityForResult(intent, 100)
        }

        root.addView(title, params(65))
        root.addView(subtitle, params(40))
        root.addView(status, params(75))
        root.addView(configInfo, params(55))
        root.addView(connectButton, params(70))
        root.addView(importButton, params(70))

        setContentView(root)

        val saved = getSharedPreferences("kingvpn", MODE_PRIVATE)
            .getString("config", null)

        if (!saved.isNullOrBlank()) {
            configInfo.text = "✓ Конфигурация сохранена"
        }
    }

    private fun cardBackground(): GradientDrawable {
        return GradientDrawable().apply {
            setColor(Color.rgb(25, 23, 18))
            setStroke(2, gold)
            cornerRadius = 24f
        }
    }

    private fun makeButton(label: String): Button {
        return Button(this).apply {
            text = label
            textSize = 15f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.BLACK)
            background = GradientDrawable().apply {
                setColor(gold)
                cornerRadius = 28f
            }
        }
    }

    private fun params(height: Int): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            height
        ).apply {
            bottomMargin = 20
        }
    }

    @Deprecated("Deprecated in Android API")
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100 && resultCode == RESULT_OK) {
            val uri: Uri = data?.data ?: return

            try {
                val content = contentResolver.openInputStream(uri)
                    ?.bufferedReader()?.use { it.readText() }

                if (content.isNullOrBlank()) {
                    configInfo.text = "Файл пустой"
                    return
                }

                getSharedPreferences("kingvpn", MODE_PRIVATE)
                    .edit()
                    .putString("config", content)
                    .apply()

                configInfo.text = "✓ Конфигурация импортирована"

            } catch (e: Exception) {
                configInfo.text = "Ошибка чтения файла"
            }
        }
    }
}
