package model

/** Computed grade result for one course. */
data class GradeReport(
    val course: CourseRecord,
    val totalScore: Double,     // capped at 100
    val letterGrade: String,
    val gpa: Double,
    val status: String          // "PASS" | "FAIL"
)
