package com.example.expensetracker

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var etAmount: EditText
    lateinit var etCategory: EditText
    lateinit var btnAdd: Button
    lateinit var tvTotal: TextView
    lateinit var listView: ListView

    var expenseList = ArrayList<String>()
    var total = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etAmount = findViewById(R.id.etAmount)
        etCategory = findViewById(R.id.etCategory)
        btnAdd = findViewById(R.id.btnAdd)
        tvTotal = findViewById(R.id.tvTotal)
        listView = findViewById(R.id.listView)

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, expenseList)
        listView.adapter = adapter

        btnAdd.setOnClickListener {

            val amountText = etAmount.text.toString()
            val category = etCategory.text.toString()

            // EMPTY CHECK
            if (amountText.isEmpty() || category.isEmpty()) {
                Toast.makeText(this, "Enter all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val amount = amountText.toDouble()

            // NEGATIVE / ZERO CHECK
            if (amount <= 0) {
                Toast.makeText(this, "Enter valid amount", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            total += amount
            tvTotal.text = "Total: ₹$total"

            // DATE ADD
            val date = java.text.SimpleDateFormat("dd/MM/yyyy").format(java.util.Date())
            val item = "$category - ₹$amount ($date)"

            expenseList.add(item)
            adapter.notifyDataSetChanged()

            etAmount.text.clear()
            etCategory.text.clear()
        }
        listView.setOnItemClickListener { parent, view, position, id ->

            val item = expenseList[position]

            try {
                val amountText = item.substringAfter("₹").substringBefore(" ")
                val amount = amountText.toDouble()

                total -= amount
                tvTotal.text = "Total: ₹$total"

                expenseList.removeAt(position)
                adapter.notifyDataSetChanged()

            } catch (e: Exception) {
                Toast.makeText(this, "Error deleting item", Toast.LENGTH_SHORT).show()
            }
        }

    }
}
