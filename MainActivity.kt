package com.pooja.ai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {
    private lateinit var chat: LinearLayout
    private lateinit var entry: EditText
    private var language = "ଓଡ଼ିଆ"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 28, 20, 16)
            setBackgroundColor(Color.rgb(15, 18, 35))
        }
        val title = TextView(this).apply {
            text = "POOJA AI  ✨\nଆପଣଙ୍କ ବ୍ୟକ୍ତିଗତ AI ସହାୟକ"
            textSize = 23f; setTextColor(Color.WHITE); gravity = Gravity.CENTER
        }
        root.addView(title, LinearLayout.LayoutParams(-1, -2))
        val picker = Spinner(this)
        val langs = listOf("ଓଡ଼ିଆ", "हिन्दी", "English")
        picker.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, langs)
        picker.setSelection(0)
        picker.onItemSelectedListener = object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
            override fun onItemSelected(parent: android.widget.AdapterView<*>?, view: android.view.View?, position: Int, id: Long) { language = langs[position] }
        }
        root.addView(picker)
        val scroll = ScrollView(this)
        chat = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(4, 18, 4, 18) }
        scroll.addView(chat)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        addMessage("POOJA AI", "ନମସ୍କାର! ମୁଁ POOJA AI. ଆପଣ ଓଡ଼ିଆ, ହିନ୍ଦୀ କିମ୍ବା English ବାଛିପାରିବେ।")
        val bottom = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        entry = EditText(this).apply { hint = "Type your message…"; setTextColor(Color.WHITE); setHintTextColor(Color.LTGRAY) }
        bottom.addView(entry, LinearLayout.LayoutParams(0, -2, 1f))
        val send = Button(this).apply { text = "Send"; setOnClickListener { sendMessage() } }
        bottom.addView(send)
        root.addView(bottom)
        setContentView(root)
    }

    private fun sendMessage() {
        val text = entry.text.toString().trim()
        if (text.isEmpty()) return
        addMessage("You", text)
        entry.setText("")
        val reply = when (language) {
            "ଓଡ଼ିଆ" -> "ଆପଣଙ୍କ ବାର୍ତ୍ତା ମିଳିଲା। ପ୍ରକୃତ offline AI model ଯୋଡ଼ିବା ପରେ ମୁଁ ବୁଦ୍ଧିମାନ ଉତ୍ତର ଦେଇପାରିବି।"
            "हिन्दी" -> "आपका संदेश मिल गया। असली ऑफलाइन AI मॉडल जोड़ने के बाद मैं बुद्धिमान जवाब दे सकूँगा।"
            else -> "Message received. Connect an on-device AI model to enable real intelligent replies."
        }
        addMessage("POOJA AI", reply)
    }

    private fun addMessage(who: String, message: String) {
        val bubble = TextView(this).apply {
            text = "$who\n$message"; textSize = 16f; setTextColor(Color.WHITE)
            setPadding(16, 12, 16, 12); setBackgroundColor(Color.rgb(39, 45, 70))
        }
        val params = LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = 12 }
        chat.addView(bubble, params)
    }
}
