package com.example.recyclerviewdemo

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var etFruitName: EditText
    private lateinit var btnAdd: Button
    private lateinit var tvItemCount: TextView
    private lateinit var adapter: FruitAdapter

    private val fruitList = mutableListOf(
        Fruit("Apple", "🍎"),
        Fruit("Banana", "🍌"),
        Fruit("Mango", "🥭")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        etFruitName = findViewById(R.id.etFruitName)
        btnAdd = findViewById(R.id.btnAdd)
        tvItemCount = findViewById(R.id.tvItemCount)

        adapter = FruitAdapter(
            fruitList,
            { fruit -> Toast.makeText(this, "Clicked: ${fruit.name}", Toast.LENGTH_SHORT).show() },
            { position -> deleteItem(position) }
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        updateCount()

        btnAdd.setOnClickListener {
            val name = etFruitName.text.toString()
            if (name.isEmpty()) {
                etFruitName.error = "Enter fruit"
                return@setOnClickListener
            }

            adapter.addFruit(Fruit(name, "🍉"))
            etFruitName.setText("")
            updateCount()
        }
    }

    private fun deleteItem(position: Int) {
        adapter.removeFruit(position)
        updateCount()
    }

    private fun updateCount() {
        tvItemCount.text = "${fruitList.size} items"
    }
}