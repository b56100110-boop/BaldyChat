
package com.baldychat.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val blue = Color.rgb(51, 144, 236)
    private val dark = Color.rgb(23, 33, 43)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.WHITE
        window.navigationBarColor = Color.WHITE
        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR or
            View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR

        showChats()
    }

    private fun showChats() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.WHITE)
        }

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(18, 12, 18, 12)
        }

        val title = TextView(this).apply {
            text = "BaldyChat"
            textSize = 23f
            setTextColor(dark)
            setTypeface(null, 1)
        }

        header.addView(title, LinearLayout.LayoutParams(0, 55, 1f))

        val search = TextView(this).apply {
            text = "⌕"
            textSize = 32f
            setTextColor(blue)
            gravity = Gravity.CENTER
        }

        header.addView(search, LinearLayout.LayoutParams(45, 55))
        root.addView(header)

        val searchBox = EditText(this).apply {
            hint = "Поиск"
            textSize = 16f
            setSingleLine()
            setPadding(16, 8, 16, 8)
            setBackgroundColor(Color.rgb(245, 247, 249))
        }

        val searchParams = LinearLayout.LayoutParams(
            -1, 48
        ).apply {
            setMargins(16, 4, 16, 12)
        }

        root.addView(searchBox, searchParams)

        val scroll = ScrollView(this)
        val chatList = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        val names = listOf(
            "Избранное",
            "Baldyrex",
            "Александр",
            "Друзья",
            "Новости",
            "Рабочая группа",
            "Тестовый чат"
        )

        val messages = listOf(
            "Сохранённые сообщения",
            "Добро пожаловать в BaldyChat!",
            "Привет!",
            "Кто сегодня свободен?",
            "Последние новости",
            "Новое сообщение",
            "Это тестовый диалог"
        )

        names.forEachIndexed { index, name ->
            val item = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(16, 8, 16, 8)
            }

            val avatar = TextView(this).apply {
                text = name.take(1).uppercase()
                textSize = 23f
                setTextColor(Color.WHITE)
                gravity = Gravity.CENTER
                setBackgroundColor(
                    listOf(
                        blue,
                        Color.rgb(120, 90, 190),
                        Color.rgb(40, 160, 130)
                    )[index % 3]
                )
            }

            item.addView(avatar, LinearLayout.LayoutParams(54, 54))

            val info = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(14, 0, 0, 0)
            }

            val chatName = TextView(this).apply {
                text = name
                textSize = 17f
                setTextColor(dark)
                setTypeface(null, 1)
            }

            val message = TextView(this).apply {
                text = messages[index]
                textSize = 14f
                setTextColor(Color.GRAY)
                maxLines = 1
            }

            info.addView(chatName)
            info.addView(message)

            item.addView(
                info,
                LinearLayout.LayoutParams(0, -2, 1f)
            )

            item.setOnClickListener {
                showDialog(name)
            }

            chatList.addView(item)

            val divider = View(this).apply {
                setBackgroundColor(Color.rgb(240, 240, 240))
            }

            val dividerParams = LinearLayout.LayoutParams(-1, 1)
            dividerParams.setMargins(84, 0, 0, 0)
            chatList.addView(divider, dividerParams)
        }

        scroll.addView(chatList)
        root.addView(scroll, LinearLayout.LayoutParams(0, 0, 1f))

        val navigation = LinearLayout(this).apply {
            gravity = Gravity.CENTER
            setPadding(4, 10, 4, 10)
            setBackgroundColor(Color.WHITE)
        }

        listOf("Контакты", "Звонки", "Чаты", "Настройки").forEach {
            val tab = TextView(this).apply {
                text = it
                textSize = 12f
                gravity = Gravity.CENTER
                setTextColor(if (it == "Чаты") blue else Color.GRAY)
            }

            navigation.addView(
                tab,
                LinearLayout.LayoutParams(0, 48, 1f)
            )
        }

        root.addView(navigation)
        setContentView(root)
    }

    private fun showDialog(name: String) {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 20, 20, 20)
        }

        val title = TextView(this).apply {
            text = name
            textSize = 22f
            setTextColor(dark)
        }

        val message = TextView(this).apply {
            text = "Это демонстрационный диалог BaldyChat."
            textSize = 16f
            setPadding(0, 20, 0, 20)
            setTextColor(dark)
        }

        layout.addView(title)
        layout.addView(message)

        AlertDialog.Builder(this)
            .setView(layout)
            .setPositiveButton("Назад", null)
            .show()
    }
}
