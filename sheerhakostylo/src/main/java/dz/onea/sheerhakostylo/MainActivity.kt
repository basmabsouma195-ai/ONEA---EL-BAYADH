package dz.onea.sheerhakostylo

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val navy = Color.rgb(9, 25, 55)
        val blue = Color.rgb(35, 105, 220)
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 36, 28, 36)
            setBackgroundColor(navy)
        }

        val mark = TextView(this).apply {
            text = "S"
            textSize = 58f
            typeface = Typeface.create("sans-serif", Typeface.BOLD)
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setBackgroundColor(blue)
            layoutParams = LinearLayout.LayoutParams(148, 148)
        }
        val title = TextView(this).apply {
            text = "SheerHako Stylo"
            textSize = 27f
            typeface = Typeface.create("sans-serif", Typeface.BOLD)
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 26, 0, 10)
        }
        val subtitle = TextView(this).apply {
            text = "Standalone display demo"
            textSize = 15f
            setTextColor(Color.rgb(190, 207, 231))
            gravity = Gravity.CENTER
        }
        val notice = TextView(this).apply {
            text = "DEMO ONLY\n\nIndependent demonstration app. Not affiliated with or endorsed by SheerID. It does not verify student status, collect documents, or bypass verification."
            textSize = 14f
            setTextColor(Color.rgb(220, 229, 242))
            gravity = Gravity.CENTER
            setPadding(12, 30, 12, 0)
        }
        page.addView(mark)
        page.addView(title)
        page.addView(subtitle)
        page.addView(notice)
        setContentView(page)
    }
}
