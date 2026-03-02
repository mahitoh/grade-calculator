package calculator

import model.CourseRecord
import model.GradeReport

object GradeCalculator {

    private const val PASS_MARK = 50.0

    // ── Total score per course ────────────────────────────────────────────────
    // Elvis (?:) turns any missing cell into 0 — no crash, no noise.
    fun totalScore(course: CourseRecord): Double {
        val attendance = course.attendance ?: 0.0
        val ca         = course.ca         ?: 0.0
        val bonus      = course.bonus      ?: 0.0
        val finalExam  = course.finalExam  ?: 0.0
        return (attendance + ca + bonus + finalExam).coerceAtMost(100.0)
    }

    // ── Numeric score → letter grade ─────────────────────────────────────────
    fun letterGrade(score: Double): String = when {
        score >= 95 -> "A+"
        score >= 90 -> "A"
        score >= 85 -> "A-"
        score >= 80 -> "B+"
        score >= 75 -> "B"
        score >= 70 -> "B-"
        score >= 65 -> "C+"
        score >= 60 -> "C"
        score >= 50 -> "D"
        else        -> "F"
    }

    // ── Letter grade → GPA points ─────────────────────────────────────────────
    fun gpaPoints(letter: String): Double = when (letter) {
        "A+" -> 4.0
        "A"  -> 4.0
        "A-" -> 3.7
        "B+" -> 3.3
        "B"  -> 3.0
        "B-" -> 2.7
        "C+" -> 2.3
        "C"  -> 2.0
        "D"  -> 1.0
        else -> 0.0
    }

    // ── Full report for one course ────────────────────────────────────────────
    fun buildReport(course: CourseRecord): GradeReport {
        val total  = totalScore(course)
        val letter = letterGrade(total)
        return GradeReport(
            course      = course,
            totalScore  = total,
            letterGrade = letter,
            gpa         = gpaPoints(letter),
            status      = if (total >= PASS_MARK) "PASS" else "FAIL"
        )
    }

    // ── Transcript summary helpers ────────────────────────────────────────────
    fun cgpa(reports: List<GradeReport>): Double =
        if (reports.isEmpty()) 0.0 else reports.map { it.gpa }.average()

    fun bestCourse(reports: List<GradeReport>): GradeReport? =
        reports.maxByOrNull { it.totalScore }

    fun passCount(reports: List<GradeReport>): String =
        "${reports.count { it.status == "PASS" }} / ${reports.size}"
}
