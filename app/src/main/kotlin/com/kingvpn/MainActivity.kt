
package com.kingvpn

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private var connected = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.rgb(12, 17, 30))
        }

        val title = TextView(this).apply {
            text = "KING VPN"
            textSize = 34f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "Статус: отключён"
            textSize = 18f
            setTextColor(Color.LTGRAY)
        }

        val button = Button(this).apply {
            text = "ПОДКЛЮЧИТЬ"
            setOnClickListener {
                connected = !connected
                status.text = if (connected)
                    "Демонстрационный режим"
                else
                    "Статус: отключён"
                text = if (connected) "ОТКЛЮЧИТЬ" else "ПОДКЛЮЧИТЬ"
            }
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(button)
        setContentView(layout)
    }
}
