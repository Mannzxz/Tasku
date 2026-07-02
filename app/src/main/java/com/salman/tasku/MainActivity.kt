package com.salman.taskku.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.salman.taskku.R

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val btnTambah =
            findViewById<Button>(R.id.btnTambah)

        btnTambah.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AddTaskActivity::class.java
                )
            )

        }

    }
}