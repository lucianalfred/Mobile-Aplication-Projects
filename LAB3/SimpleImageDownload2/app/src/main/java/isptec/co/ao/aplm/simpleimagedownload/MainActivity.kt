package isptec.co.ao.aplm.simpleimagedownload

import android.os.Bundle
import android.widget.TextView
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.graphics.BitmapFactory
import android.os.*
import android.util.Log
import android.view.View
import java.net.URL
import android.os.Handler
import android.os.Looper
import android.os.Message
class MainActivity : AppCompatActivity(), Handler.Callback {

    companion object {
        const val KEY_HANDLER_MSG = "status"
        private const val IMAGE_SOURCE =  "https://pngimg.com/uploads/android_logo/android_logo_PNG12.png"
    }

    private lateinit var handler: Handler
    private lateinit var imageDownloader: Runnable

    private lateinit var btnDownloadFile:Button
    private lateinit var btnDownloadFileAsync: Button
    private lateinit var statusTextView: TextView
    private lateinit var imageView: ImageView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        btnDownloadFile = findViewById(R.id.btnDownloadFile)
        btnDownloadFileAsync = findViewById(R.id.btnDownloadFileAsync)
        imageView = findViewById(R.id.image_view)
        statusTextView = findViewById(R.id.status)


        handler = Handler(Looper.getMainLooper(), this)
        imageDownloader = Runnable {
            downloadImage(IMAGE_SOURCE)
        }
        btnDownloadFile.setOnClickListener {
            Thread(imageDownloader, "DownloadThread").start()
            statusTextView.text = getString(R.string.download_started)
        }

        btnDownloadFileAsync.setOnClickListener {
            Thread(imageDownloader).start()
        }
    }

    private fun downloadImage(urlStr: String) {
        try {
            val imageUrl = URL(urlStr)
            val image = BitmapFactory.decodeStream(imageUrl.openStream())

            if (image != null) {
                Log.i("DL", getString(R.string.download_success))
                sendMessage("Download concluído com sucesso!")
                updateImage(image)
            } else {
                Log.i("DL", getString(R.string.download_failed_stream))
                sendMessage("Falha ao ler o stream de imagem.")
            }
        } catch (e: Exception) {
            Log.i("DL", getString(R.string.download_failed))
            e.printStackTrace()
            sendMessage("Erro no download: ${e.message}")
        }
    }

    // Envia mensagens da worker thread para a UI thread
    private fun sendMessage(text: String) {
        val msg = Message.obtain()
        val bundle = Bundle()
        bundle.putString(KEY_HANDLER_MSG, text)
        msg.data = bundle
        handler.sendMessage(msg)
    }
    private fun updateImage(bitmap: android.graphics.Bitmap) {
        runOnUiThread {
            imageView.setImageBitmap(bitmap)
        }
    }
    override fun handleMessage(msg: Message): Boolean {
        val status = msg.data.getString(KEY_HANDLER_MSG)
        statusTextView.text = status
        return true
    }
}

