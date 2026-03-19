package com.keji.minimaltest

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val textView = TextView(this)
        textView.text = "✅ Minimal Android Test\n\n" +
                       "GitHub Actions环境测试\n" +
                       "构建时间: ${System.currentTimeMillis()}"
        
        textView.textSize = 20f
        textView.setPadding(50, 50, 50, 50)
        
        setContentView(textView)
    }
}