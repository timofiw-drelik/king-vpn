
package com.kingvpn

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private var connected = false
    private lateinit var status: TextView
    private lateinit var button: Button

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

        status = TextView(this).apply {
            text = "Статус: отключён"
            textSize = 18f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        button = Button(this).apply {
            text = "ПОДКЛЮЧИТЬ"
            setOnClickListener {
                connected = !connected
                status.text = if (connected)
                    "Статус: режим включён"
                else
                    "Статус: отключён"

                text = if (connected)
                    "ОТКЛЮЧИТЬ"
                else
                    "ПОДКЛЮЧИТЬ"
            }
        }

        val info = TextView(this).apply {
            text = "AmneziaWG configuration\nVPN engine: not installed"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(button)
        layout.addView(info)

        setContentView(layout)
    }
}
