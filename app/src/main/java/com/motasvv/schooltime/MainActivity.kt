
package com.motasvv.schooltime

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 32, 24, 24)
            setBackgroundColor(Color.rgb(15, 17, 25))
        }

        fun addText(
            text: String,
            size: Float,
            color: Int
        ) {
            val view = TextView(this).apply {
                this.text = text
                textSize = size
                setTextColor(color)
                setPadding(0, 12, 0, 12)
            }
            root.addView(view)
        }

        addText("SchoolTime", 30f, Color.WHITE)
        addText("Моё расписание", 20f, Color.LTGRAY)
        addText("ПОНЕДЕЛЬНИК", 16f, Color.CYAN)

        addText("1. Математика", 18f, Color.WHITE)
        addText("2. Русский язык", 18f, Color.WHITE)
        addText("3. Физика", 18f, Color.WHITE)
        addText("4. История", 18f, Color.WHITE)
        addText("5. География", 18f, Color.WHITE)
        addText("6. Английский язык", 18f, Color.WHITE)

        addText("Расписание пока демонстрационное", 13f, Color.GRAY)

        setContentView(root)
    }
}
