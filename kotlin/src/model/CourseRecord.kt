package model

/**
 * One course row from the CSV.
 *
 * Scoring weights:
 *   Attendance : max 10 pts  (10 %)
 *   CA         : max 30 pts  (30 %)
 *   Bonus      : max  5 pts  (extra credit, capped so total ≤ 100)
 *   Final Exam : max 60 pts  (60 %)
 */
data class CourseRecord(
    val name: String,
    val attendance: Double?,   // 0 – 10
    val ca: Double?,           // 0 – 30
    val bonus: Double?,        // 0 –  5
    val finalExam: Double?     // 0 – 60
)
