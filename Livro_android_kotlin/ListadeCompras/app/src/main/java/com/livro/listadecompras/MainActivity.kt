package com.livro.listadecompras


import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.livro.listadecompras.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //setContentView(R.layout.activity_main)
        /*ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }*/

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val produtos = mutableListOf("Arroz", "Feijao")

        val produtosAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            produtos
        )

        binding.listViewProdutos.adapter = produtosAdapter

        binding.btnInserir.setOnClickListener {
            val produto = binding.txtProduto.text.toString()
            if (produto.isNotEmpty())
            {
                produtosAdapter.add(produto)
                produtosAdapter.notifyDataSetChanged()
                binding.txtProduto.text.clear()
            }
            else
            {
                binding.txtProduto.error = "Digite um produto!"
            }

        }

        binding.listViewProdutos.setOnItemLongClickListener{adapterView, view, position, id ->
            val item = produtosAdapter.getItem(position)
            if (item != null){
                produtosAdapter.remove(item)
            }
            true
        }
    }
}