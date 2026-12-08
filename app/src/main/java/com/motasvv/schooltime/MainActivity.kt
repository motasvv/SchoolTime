
package com.motasvv.schooltime

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val days = listOf(
        "Пн", "Вт", "Ср", "Чт", "Пт", "Сб"
    )

    private var selectedDay = 0
    private var selectedWeek = 1

    private lateinit var content: LinearLayout
    private lateinit var dayButtons: LinearLayout
    private lateinit var weekButtons: LinearLayout

    private val lessons = listOf(
        "Математика",
        "Русский язык",
        "Физика",
        "История",
        "География",
        "Английский язык"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 32, 20, 24)
            setBackgroundColor(Color.rgb(15, 17, 25))
        }

        val scroll = ScrollView(this)
        scroll.addView(root)

        val title = TextView(this).apply {
            text = "SchoolTime"
            textSize = 30f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
        }
        root.addView(title)

        val subtitle = TextView(this).apply {
            text = "Твоё школьное расписание"
            textSize = 15f
            setTextColor(Color.LTGRAY)
            setPadding(0, 5, 0, 25)
        }
        root.addView(subtitle)

        weekButtons = LinearLayout(this)
        weekButtons.orientation = LinearLayout.HORIZONTAL
        root.addView(weekButtons)

        dayButtons = LinearLayout(this)
        dayButtons.orientation = LinearLayout.HORIZONTAL
        dayButtons.gravity = Gravity.CENTER
        dayButtons.setPadding(0, 20, 0, 20)
        root.addView(dayButtons)

        content = LinearLayout(this)
        content.orientation = LinearLayout.VERTICAL
        root.addView(content)

        render()
        setContentView(scroll)
    }

    private fun makeButton(
        text: String,
        selected: Boolean,
        action: () -> Unit
    ): TextView {
        return TextView(this).apply {
            this.text = text
            textSize = 14f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setPadding(15, 12, 15, 12)

            background = GradientDrawable().apply {
                cornerRadius = 18f
                setColor(
                    if (selected) Color.rgb(115, 75, 235)
                    else Color.rgb(35, 39, 52)
                )
            }

            setOnClickListener { action() }
        }
    }

    private fun render() {
        weekButtons.removeAllViews()
        dayButtons.removeAllViews()
        content.removeAllViews()

        for (week in 1..2) {
            val button = makeButton(
                "$week неделя",
                selectedWeek == week
            ) {
                selectedWeek = week
                render()
            }

            val params = LinearLayout.LayoutParams(
                0, -2, 1f
            )
            params.setMargins(4, 0, 4, 0)
            weekButtons.addView(button, params)
        }

        for (i in days.indices) {
            val button = makeButton(
                days[i],
                selectedDay == i
            ) {
                selectedDay = i
                render()
            }

            val params = LinearLayout.LayoutParams(
                0, -2, 1f
            )
            params.setMargins(2, 0, 2, 0)
            dayButtons.addView(button, params)
        }

        val heading = TextView(this).apply {
            text = "${days[selectedDay]} • ${selectedWeek}-я неделя"
            textSize = 21f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
            setPadding(0, 10, 0, 20)
        }
        content.addView(heading)

        if (selectedDay == 0) {
            lessons.forEachIndexed { index, lesson ->
                addLesson(index + 1, lesson)
            }
        } else {
            val empty = TextView(this).apply {
                text = "Расписание этого дня пока не добавлено."
                textSize = 16f
                setTextColor(Color.LTGRAY)
                setPadding(0, 20, 0, 20)
            }
            content.addView(empty)
        }

        val note = TextView(this).apply {
            text = "Демонстрационное расписание. Данные уроков пока не загружены."
            textSize = 12f
            setTextColor(Color.GRAY)
            setPadding(0, 25, 0, 10)
        }
        content.addView(note)
    }

    private fun addLesson(number: Int, name: String) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 14, 18, 14)

            background = GradientDrawable().apply {
                cornerRadius = 20f
                setColor(Color.rgb(29, 33, 47))
            }
        }

        val title = TextView(this).apply {
            text = "$number. $name"
            textSize = 17f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
        }

        val time = TextView(this).apply {
            text = "Время уточняется"
            textSize = 13f
            setTextColor(Color.rgb(160, 160, 180))
            setPadding(0, 7, 0, 0)
        }

        card.addView(title)
        card.addView(time)

        val params = LinearLayout.LayoutParams(
            -1, -2
        )
        params.setMargins(0, 0, 0, 12)

        content.addView(card, params)
    }
}
