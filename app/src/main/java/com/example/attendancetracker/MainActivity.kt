package com.example.attendancetracker

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var etSubjectName: EditText
    private lateinit var btnAdd: Button
    private lateinit var tvOverall: TextView
    private lateinit var tvTotalPresent: TextView
    private lateinit var tvTotalAbsent: TextView

    private val subjects = mutableListOf<Subject>()
    private lateinit var adapter: SubjectAdapter
    private var idCounter = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView     = findViewById(R.id.recyclerView)
        etSubjectName    = findViewById(R.id.etSubjectName)
        btnAdd           = findViewById(R.id.btnAdd)
        tvOverall        = findViewById(R.id.tvOverall)
        tvTotalPresent   = findViewById(R.id.tvTotalPresent)
        tvTotalAbsent    = findViewById(R.id.tvTotalAbsent)

        adapter = SubjectAdapter(subjects) { updateStats() }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        subjects.add(Subject(idCounter++, "Mathematics"))
        subjects.add(Subject(idCounter++, "Physics"))
        subjects.add(Subject(idCounter++, "Data Structures"))
        adapter.notifyDataSetChanged()
        updateStats()

        btnAdd.setOnClickListener {
            val name = etSubjectName.text.toString().trim()
            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter a subject name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            subjects.add(Subject(idCounter++, name))
            adapter.notifyItemInserted(subjects.size - 1)
            etSubjectName.text.clear()
            updateStats()
            Toast.makeText(this, "$name added!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateStats() {
        val totalPresent = subjects.sumOf { it.present }
        val totalAbsent  = subjects.sumOf { it.absent }
        val totalClasses = totalPresent + totalAbsent
        val overall      = if (totalClasses == 0) 100
        else ((totalPresent.toFloat() / totalClasses) * 100).toInt()

        tvOverall.text      = "Overall\n$overall%"
        tvTotalPresent.text = "Present\n$totalPresent"
        tvTotalAbsent.text  = "Absent\n$totalAbsent"
    }
}