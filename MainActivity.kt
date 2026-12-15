
package com.kingvpn

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*
import android.net.Uri

class MainActivity : Activity() {

    private val gold = Color.rgb(225, 180, 75)
    private val black = Color.rgb(10, 10, 10)

    private lateinit var configInfo: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 35, 28, 35)
            setBackgroundColor(black)
        }

        val scroll = ScrollView(this).apply {
            fillViewport = true
            isVerticalScrollBarEnabled = false
            addView(root)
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
            letterSpacing = 2f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val crown = TextView(this).apply {
            text = "♛"
            textSize = 65f
            setTextColor(gold)
            gravity = Gravity.CENTER
        }

        val statusCard = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            background = roundedBackground(
                Color.rgb(25, 22, 16), gold
            )
            setPadding(18, 22, 18, 22)
        }

        val status = TextView(this).apply {
            text = "VPN НЕ ПОДКЛЮЧЁН"
            textSize = 17f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(gold)
            gravity = Gravity.CENTER
        }

        val statusDescription = TextView(this).apply {
            text = "Готов к настройке"
            textSize = 13f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        statusCard.addView(status)
        statusCard.addView(statusDescription, marginParams(38))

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
                "Xray ещё не подключён",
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

        val footer = TextView(this).apply {
            text = "KING VPN • ROYAL ULTRA"
            textSize = 11f
            letterSpacing = 1.5f
            setTextColor(gold)
            gravity = Gravity.CENTER
        }

        root.addView(crown, marginParams(85))
        root.addView(title, marginParams(55))
        root.addView(subtitle, marginParams(55))
        root.addView(statusCard, marginParams(100))
        root.addView(configInfo, marginParams(65))
        root.addView(connectButton, marginParams(75))
        root.addView(importButton, marginParams(75))
        root.addView(footer, marginParams(60))

        setContentView(scroll)

        val saved = getSharedPreferences("kingvpn", MODE_PRIVATE)
            .getString("config", null)

        if (!saved.isNullOrBlank()) {
            configInfo.text = "✓ Конфигурация сохранена"
        }
    }

    private fun roundedBackground(
        color: Int,
        stroke: Int
    ): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            setStroke(2, stroke)
            cornerRadius = 28f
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

    private fun marginParams(height: Int): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            height
        ).apply {
            bottomMargin = 18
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
