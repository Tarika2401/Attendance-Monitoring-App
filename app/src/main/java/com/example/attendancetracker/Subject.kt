package com.example.attendancetracker

data class Subject(
    val id: Int,
    val name: String,
    var present: Int = 0,
    var absent: Int = 0,
    val required: Int = 75
) {
    val total: Int
        get() = present + absent

    val percentage: Int
        get() = if (total == 0) 100 else ((present.toFloat() / total) * 100).toInt()

    val skipsAllowed: Int
        get() {
            val req = required / 100f
            val maxAbsent = ((present - req * total) / req).toInt()
            return maxOf(0, maxAbsent)
        }

    val classesNeeded: Int
        get() {
            if (percentage >= required) return 0
            val req = required / 100f
            val needed = ((req * total - present) / (1 - req)).toInt() + 1
            return maxOf(0, needed)
        }

    val status: String
        get() = when {
            percentage >= required -> "safe"
            percentage >= required - 5 -> "warn"
            else -> "danger"
        }
}