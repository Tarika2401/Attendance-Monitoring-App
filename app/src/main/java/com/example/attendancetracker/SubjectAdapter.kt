package com.example.attendancetracker

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SubjectAdapter(
    private val subjects: MutableList<Subject>,
    private val onUpdate: () -> Unit
) : RecyclerView.Adapter<SubjectAdapter.SubjectViewHolder>() {

    inner class SubjectViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tvSubjectName)
        val tvPct: TextView = itemView.findViewById(R.id.tvPercentage)
        val tvCounts: TextView = itemView.findViewById(R.id.tvCounts)
        val tvSkips: TextView = itemView.findViewById(R.id.tvSkipsInfo)
        val btnPresent: Button = itemView.findViewById(R.id.btnPresent)
        val btnAbsent: Button = itemView.findViewById(R.id.btnAbsent)
        val btnRemove: Button = itemView.findViewById(R.id.btnRemove)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SubjectViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_subject, parent, false)
        return SubjectViewHolder(view)
    }

    override fun onBindViewHolder(holder: SubjectViewHolder, position: Int) {
        val subject = subjects[position]

        holder.tvName.text = subject.name
        holder.tvPct.text = "${subject.percentage}%"
        holder.tvCounts.text =
            "Present: ${subject.present}  |  Absent: ${subject.absent}  |  Total: ${subject.total}  |  Req: ${subject.required}%"

        when (subject.status) {
            "safe"   -> holder.tvPct.setTextColor(Color.parseColor("#0F6E56"))
            "warn"   -> holder.tvPct.setTextColor(Color.parseColor("#854F0B"))
            "danger" -> holder.tvPct.setTextColor(Color.parseColor("#A32D2D"))
        }

        if (subject.percentage >= subject.required) {
            if (subject.skipsAllowed > 0)
                holder.tvSkips.text = "✓ Can skip ${subject.skipsAllowed} more class(es)"
            else
                holder.tvSkips.text = "⚠ Don't skip any more!"
            holder.tvSkips.setTextColor(Color.parseColor("#0F6E56"))
        } else {
            holder.tvSkips.text =
                "✗ Need ${subject.classesNeeded} more class(es) to reach ${subject.required}%"
            holder.tvSkips.setTextColor(Color.parseColor("#A32D2D"))
        }

        holder.btnPresent.setOnClickListener {
            subject.present++
            notifyItemChanged(position)
            onUpdate()
        }

        holder.btnAbsent.setOnClickListener {
            subject.absent++
            notifyItemChanged(position)
            onUpdate()
        }

        holder.btnRemove.setOnClickListener {
            subjects.removeAt(position)
            notifyItemRemoved(position)
            notifyItemRangeChanged(position, subjects.size)
            onUpdate()
        }
    }

    override fun getItemCount(): Int = subjects.size
}