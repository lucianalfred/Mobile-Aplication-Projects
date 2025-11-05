package isptec.co.mynotepad

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ReadNoteActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_read_note)

        val txtTitle = findViewById<TextView>(R.id.txtTitle)
        val txtContent = findViewById<TextView>(R.id.txtContent)

        txtTitle.text = intent.getStringExtra("title")
        txtContent.text = intent.getStringExtra("content")
    }
}
