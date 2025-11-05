package isptec.co.ao.aplm.fileexplorer

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnInternal = findViewById<Button>(R.id.btnInternalStorage)
        val btnExternal = findViewById<Button>(R.id.btnExternalStorage)

        btnInternal.setOnClickListener {
            startActivity(Intent(this, InternalStorageActivity::class.java))
        }

        btnExternal.setOnClickListener {
            startActivity(Intent(this, ExternalStorageActivity::class.java))
        }
    }
}
