package isptec.co.ao.aplm.fileexplorer


import android.os.Bundle
import android.os.Environment
import androidx.appcompat.app.AppCompatActivity
import android.widget.*
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream

class ExternalStorageActivity : AppCompatActivity() {

    private val fileName = "external_data.txt"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_internal_storage) // mesmo layout

        val editText = findViewById<EditText>(R.id.editText)
        val btnWrite = findViewById<Button>(R.id.btnWrite)
        val btnRead = findViewById<Button>(R.id.btnRead)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        val externalDir = getExternalFilesDir(null)
        val file = File(externalDir, fileName)

        btnWrite.setOnClickListener {
            val text = editText.text.toString()
            if (text.isNotEmpty()) {
                FileOutputStream(file).use {
                    it.write(text.toByteArray())
                }
                txtResult.text = "Gravado em armazenamento externo!"
            } else {
                txtResult.text = "Nada para gravar!"
            }
        }

        btnRead.setOnClickListener {
            if (file.exists()) {
                val text = FileInputStream(file).bufferedReader().use { it.readText() }
                txtResult.text = text
            } else {
                txtResult.text = "Ficheiro não encontrado!"
            }
        }
    }
}
