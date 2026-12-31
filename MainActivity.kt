
package com.msc.wallet

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(28, 40, 28, 40)
        layout.setBackgroundColor(Color.rgb(15, 25, 45))

        fun addText(text: String, size: Float, color: Int) {
            val view = TextView(this)
            view.text = text
            view.textSize = size
            view.setTextColor(color)
            view.gravity = Gravity.CENTER
            view.setPadding(8, 18, 8, 18)
            layout.addView(view)
        }

        addText("MSC WALLET", 30f, Color.WHITE)
        addText("Polygon Digital Wallet", 16f, Color.LTGRAY)
        addText("Total Supply: 100,000,000 MSC", 18f, Color.WHITE)
        addText("Network: Polygon Amoy (Testnet)", 15f, Color.GREEN)
        addText("Wallet: Not connected", 16f, Color.YELLOW)
        addText("Your balance: 0 MSC", 22f, Color.WHITE)
        addText("Receive  |  Send", 18f, Color.CYAN)

        setContentView(layout)
    }
}

