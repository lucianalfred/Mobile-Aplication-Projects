package isptec.co.mynotepad

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class ListNotesActivity : AppCompatActivity() {

    private val notes = mutableListOf<Note>()
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list_notes)

        val btnNewNote = findViewById<Button>(R.id.btnNewNote)
        val listView = findViewById<ListView>(R.id.listViewNotes)

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, notes.map { it.title })
        listView.adapter = adapter

        btnNewNote.setOnClickListener {
            val intent = Intent(this, CreateNoteActivity::class.java)
            startActivityForResult(intent, 1)
        }

        listView.setOnItemClickListener { _, _, position, _ ->
            val note = notes[position]
            val intent = Intent(this, ReadNoteActivity::class.java)
            intent.putExtra("title", note.title)
            intent.putExtra("content", note.content)
            startActivity(intent)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 1 && resultCode == Activity.RESULT_OK) {
            val title = data?.getStringExtra("title") ?: return
            val content = data.getStringExtra("content") ?: ""
            notes.add(Note(title, content))
            adapter.clear()
            adapter.addAll(notes.map { it.title })
            adapter.notifyDataSetChanged()
        }
    }
}
