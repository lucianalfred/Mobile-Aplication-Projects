package isptec.co.ao.aplm.threadingexercicio1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.util.Log

class MainActivity : AppCompatActivity() {

    private lateinit var tvCounter: TextView
    private lateinit var btnStart: Button
    private lateinit var btnStop: Button

    private var workerThread: Thread? = null
    @Volatile private var running = false
    private var counter = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        tvCounter = findViewById(R.id.tvCounter)
        btnStart = findViewById(R.id.btnStart)
        btnStop = findViewById(R.id.btnStop)

        btnStart.setOnClickListener { startCounting()}
        btnStop.setOnClickListener { stopCounting()}
    }

    private fun startCounting(){
        if (running)
            return

        counter = 0
        running = true
        workerThread = Thread{
            while (running){
                counter++
                Log.d("Contador", "Valor: $counter")

                runOnUiThread {
                    tvCounter.text = "Contador: $counter"
                }

                try{
                    Thread.sleep(1000)
                }catch (e: InterruptedException){
                    running = false
                }
            }
        }

        workerThread?.start()
    }

    private fun stopCounting(){
        running = false
        workerThread?.interrupt()
        workerThread = null
    }
}