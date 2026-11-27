package com.nexlauncher

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private val bg = Color.rgb(8, 10, 22)
    private val blue = Color.rgb(50, 135, 255)
    private val purple = Color.rgb(160, 80, 255)
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg

        val scroll = ScrollView(this).apply { setBackgroundColor(bg) }
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(24), dp(30), dp(24), dp(28))
        }
        scroll.addView(page)
        setContentView(scroll)

        page.addView(label("NEX", 42, Color.WHITE, true))
        page.addView(label("LAUNCHER", 16, purple, true))
        page.addView(space(8))
        page.addView(label("MINECRAFT JAVA EDITION", 12, Color.LTGRAY, true))
        page.addView(space(28))

        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(20), dp(24), dp(20), dp(24))
            background = rounded(Color.rgb(18, 22, 43), 22, blue)
        }
        page.addView(card, LinearLayout.LayoutParams(-1, dp(230)))
        card.addView(label("READY FOR YOUR NEXT WORLD?", 14, Color.WHITE, true))
        card.addView(space(12))
        card.addView(label("Choose a game version, configure memory,\nthen launch your installed game runtime.", 13, Color.LTGRAY, false))
        card.addView(space(22))
        val play = button("PLAY  ▶")
        card.addView(play, LinearLayout.LayoutParams(-1, dp(54)))
        play.setOnClickListener {
            status.text = "Game runtime is not included yet. Connect a compatible Java runtime and licensed Minecraft game files to enable play."
        }

        page.addView(space(24))
        page.addView(sectionTitle("GAME VERSION"))
        val versions = Spinner(this).apply {
            adapter = ArrayAdapter(this@MainActivity, android.R.layout.simple_spinner_dropdown_item,
                listOf("Select version", "1.21.1", "1.20.1", "1.19.2", "1.16.5"))
            setPadding(dp(12), dp(8), dp(12), dp(8))
        }
        page.addView(versions, LinearLayout.LayoutParams(-1, dp(52)))
        page.addView(space(18))

        page.addView(sectionTitle("MEMORY ALLOCATION"))
        val memory = Spinner(this).apply {
            adapter = ArrayAdapter(this@MainActivity, android.R.layout.simple_spinner_dropdown_item,
                listOf("1024 MB (recommended)", "1536 MB", "2048 MB"))
        }
        page.addView(memory, LinearLayout.LayoutParams(-1, dp(52)))
        page.addView(space(20))

        page.addView(sectionTitle("STATUS"))
        status = label("Launcher interface installed. Java runtime and Minecraft files are not bundled.", 13, Color.LTGRAY, false)
        status.setPadding(dp(14), dp(14), dp(14), dp(14))
        status.background = rounded(Color.rgb(18, 22, 43), 14, purple)
        page.addView(status, LinearLayout.LayoutParams(-1, -2))
        page.addView(space(20))
        page.addView(label("NEX LAUNCHER  •  ANDROID", 10, Color.GRAY, true))
    }

    private fun sectionTitle(s: String) = label(s, 12, blue, true).apply {
        gravity = Gravity.START
        setPadding(0, 0, 0, dp(8))
    }

    private fun label(text: String, size: Int, color: Int, bold: Boolean): TextView =
        TextView(this).apply {
            this.text = text
            textSize = size.toFloat()
            setTextColor(color)
            gravity = Gravity.CENTER
            if (bold) typeface = Typeface.create("sans-serif", Typeface.BOLD)
        }

    private fun button(text: String): TextView = label(text, 16, Color.WHITE, true).apply {
        background = GradientDrawable(
            GradientDrawable.Orientation.LEFT_RIGHT, intArrayOf(blue, purple)
        ).apply { cornerRadius = dp(16).toFloat() }
        isClickable = true
        isFocusable = true
    }

    private fun rounded(color: Int, radius: Int, stroke: Int): GradientDrawable =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
            setStroke(dp(1), stroke)
        }

    private fun space(h: Int) = View(this).apply {
        layoutParams = LinearLayout.LayoutParams(1, dp(h))
    }

    private fun dp(v: Int): Int = (v * resources.displayMetrics.density).toInt()
}
