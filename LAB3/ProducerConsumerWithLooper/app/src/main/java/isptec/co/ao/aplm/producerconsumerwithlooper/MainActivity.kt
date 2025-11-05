package isptec.co.ao.aplm.producerconsumerwithlooper

import android.os.*
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private var handler: Handler? = null

    // Thread consumidora
    private inner class Consumer : Thread() {
        override fun run() {
            // Cria uma fila de mensagens (Looper)
            Looper.prepare()

            // Associa o handler a este Looper
            handler = object : Handler(Looper.myLooper()!!) {
                override fun handleMessage(msg: Message) {
                    val number = msg.what
                    if (number % 2 == 0) {
                        Log.d("Consumer", "$number é divisível por 2")
                    } else {
                        Log.d("Consumer", "$number não é divisível por 2")
                    }
                }
            }

            // Inicia o loop de mensagens
            Looper.loop()
        }
    }

    // Thread produtora
    private inner class Producer(private val nameProducer: String) : Thread() {
        override fun run() {
            val random = Random(System.currentTimeMillis())
            while (true) {
                val number = random.nextInt(100)
                Log.d("Producer $nameProducer", number.toString())

                // Envia o número para o consumidor via handler
                handler?.sendEmptyMessage(number)

                try {
                    sleep(500)
                } catch (e: InterruptedException) {
                    e.printStackTrace()
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // layout é apenas ilustrativo
        setContentView(R.layout.activity_main)

        // Inicia a thread consumidora
        val consumer = Consumer()
        consumer.start()

        // Aguarda um pouco até o Looper ser iniciado
        Thread.sleep(1000)

        // Inicia as threads produtoras
        Producer("A").start()
        Producer("B").start()
    }
}
