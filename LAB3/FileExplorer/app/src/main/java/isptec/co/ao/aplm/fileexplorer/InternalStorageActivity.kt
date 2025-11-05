package isptec.co.ao.aplm.fileexplorer

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import java.io.*

class InternalStorageActivity : AppCompatActivity() {

    private val fileName = "data.txt"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_internal_storage)

        val editText = findViewById<EditText>(R.id.editText)
        val btnWrite = findViewById<Button>(R.id.btnWrite)
        val btnRead = findViewById<Button>(R.id.btnRead)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        btnWrite.setOnClickListener {
            val text = editText.text.toString()
            if (text.isNotEmpty()) {
                openFileOutput(fileName, MODE_PRIVATE).use {
                    it.write(text.toByteArray())
                }
                txtResult.text = "Texto gravado com sucesso!"
            } else {
                txtResult.text = "Nada para gravar!"
            }
        }

        btnRead.setOnClickListener {
            try {
                val fileInput = openFileInput(fileName)
                val text = fileInput.bufferedReader().use { it.readText() }
                txtResult.text = text
            } catch (e: FileNotFoundException) {
                txtResult.text = "Nenhum ficheiro encontrado!"
            }
        }
    }
}
