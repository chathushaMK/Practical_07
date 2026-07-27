package com.example.practicle07

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.CancellationException

class MainActivity : AppCompatActivity() {


    private lateinit var txtStatus: TextView

    // Store coroutine job
    private var taskJob: Job? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)


        txtStatus = findViewById(R.id.txtStatus)


        // Start long running coroutine
        taskJob = CoroutineScope(Dispatchers.Main).launch {

            try {

                txtStatus.text = "Task Running..."

                // Simulate long task (10 seconds)
                delay(10000)


                // Runs if task completes normally
                txtStatus.text = "Task Completed"


                Toast.makeText(
                    applicationContext,
                    "Task Completed",
                    Toast.LENGTH_LONG
                ).show()

            } catch (e: CancellationException) {
                // Runs when coroutine is cancelled
                txtStatus.text = "Task Cancelled"


                Toast.makeText(
                    applicationContext,
                    "Task Cancelled",
                    Toast.LENGTH_LONG
                ).show()


            }
        }
    }


    override fun onDestroy() {
        super.onDestroy()

        // Cancel coroutine when Activity closes
        taskJob?.cancel()
    }
}