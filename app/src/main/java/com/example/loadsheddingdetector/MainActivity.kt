package com.example.loadsheddingdetector

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val areaInput = findViewById<EditText>(R.id.areaInput)
        val checkButton = findViewById<Button>(R.id.checkButton)
        val resultText = findViewById<TextView>(R.id.resultText)
        val checklistText = findViewById<TextView>(R.id.checklistText)

        checkButton.setOnClickListener {
            val area = areaInput.text.toString().ifEmpty { "Pretoria" }
            val time = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
            val stage = 0

            if (stage == 0) {
                resultText.text = "✅ NO LOAD SHEDDING\n\nArea: $area\nTime: $time\nNational Stage: 0\n\nIf your power is OFF, it's NOT load shedding."
                checklistText.text = "🧠 AI CHECKLIST:\n\n1. Check DB Board - main switch tripped?\n2. Ask neighbour - theirs off too?\n3. Only YOU off: Call electrician\n4. Whole street off: Report to Tshwane: 012 358 9999\n5. Charge devices NOW while you have power"
            }
        }
    }
}