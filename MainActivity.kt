
package com.kingvpn

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {

    private val gold = Color.rgb(225, 180, 75)
    private val black = Color.rgb(10, 10, 10)

    private lateinit var configInfo: TextView

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(24), dp(28), dp(24), dp(28))
            setBackgroundColor(black)
        }

        val scroll = ScrollView(this).apply {
            fillViewport = true
            isVerticalScrollBarEnabled = false
            addView(root, ScrollView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            ))
        }

        fun spacer(): View {
            return View(this).apply {
                layoutParams = LinearLayout.LayoutParams(
                    1, 0, 1f
                )
            }
        }

        fun text(
            value: String,
            size: Float,
            color: Int,
            bold: Boolean = false
        ) = TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            gravity = Gravity.CENTER
            includeFontPadding = true
            if (bold) typeface = Typeface.DEFAULT_BOLD
        }

        val crown = text("♛", 58f, gold)
        val title = text("KING VPN", 34f, gold, true)
        val subtitle = text("ROYAL PROTECTION", 13f, Color.LTGRAY)

        subtitle.letterSpacing = 0.2f

        val statusCard = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(16), dp(20), dp(16), dp(20))
            background = roundedBackground(
                Color.rgb(25, 22, 16), gold
            )
        }

        statusCard.addView(
            text("VPN НЕ ПОДКЛЮЧЁН", 17f, gold, true)
        )

        statusCard.addView(
            text("Готов к настройке", 13f, Color.LTGRAY),
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                topMargin = dp(8)
            }
        )

        configInfo = text(
            "Конфигурация не импортирована",
            14f,
            Color.LTGRAY
        )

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

        val footer = text(
            "KING VPN • ROYAL ULTRA",
            11f,
            gold
        )

        root.addView(spacer())

        root.addView(crown, itemParams(8))
        root.addView(title, itemParams(4))
        root.addView(subtitle, itemParams(28))
        root.addView(statusCard, itemParams(28))
        root.addView(configInfo, itemParams(24))
        root.addView(connectButton, itemParams(16))
        root.addView(importButton, itemParams(28))
        root.addView(footer, itemParams(12))

        root.addView(spacer())

        setContentView(scroll)

        val saved = getSharedPreferences(
            "kingvpn", MODE_PRIVATE
        ).getString("config", null)

        if (!saved.isNullOrBlank()) {
            configInfo.text = "✓ Конфигурация сохранена"
        }
    }

    private fun itemParams(
        bottomMargin: Int
    ): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        ).apply {
            bottomMargin = dp(bottomMargin)
        }
    }

    private fun roundedBackground(
        color: Int,
        stroke: Int
    ): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            setStroke(dp(2), stroke)
            cornerRadius = dp(24).toFloat()
        }
    }

    private fun makeButton(label: String): TextView {
        return TextView(this).apply {
            text = label
            textSize = 15f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.BLACK)
            gravity = Gravity.CENTER
            includeFontPadding = true
            minHeight = dp(60)
            setPadding(dp(12), dp(12), dp(12), dp(12))
            background = roundedBackground(gold, gold)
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
                val content = contentResolver
                    .openInputStream(uri)
                    ?.bufferedReader()
                    ?.use { it.readText() }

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
