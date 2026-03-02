package reader

import model.CourseRecord
import model.Student
import java.io.File

/**
 * Reads one student's transcript from a CSV file.
 *
 * CSV format (Excel → Save As → CSV Comma delimited):
 *
 *   StudentID,Name
 *   2024001,Alice Johnson
 *   CourseName,Attendance,CA,Bonus,FinalExam
 *   Mathematics,9.5,27.0,4.0,55.0
 *   Physics,7.0,21.0,,40.0
 *   ...
 *
 * Sections:
 *   Line 1 : student header  (skipped)
 *   Line 2 : student data
 *   Line 3 : course header   (skipped)
 *   Lines 4+: one course per row — blank cells become null
 */
object CsvReader {

    data class Transcript(val student: Student, val courses: List<CourseRecord>)

    fun read(path: String): Transcript {
        val file = File(path)
        if (!file.exists()) error("File not found: $path")

        val lines = file.readLines().filter { it.isNotBlank() }

        // ── Student row ───────────────────────────────────────────────────────
        val studentCols = lines.getOrNull(1)?.split(",")?.map { it.trim() }
            ?: error("Student data row is missing in $path")
        val student = Student(
            id   = studentCols.getOrNull(0) ?: "?",
            name = studentCols.getOrNull(1) ?: "Unknown"
        )

        // ── Course rows (skip the two header lines + course header at index 2) ─
        val courses = lines.drop(3)
            .mapNotNull { parseCourse(it) }

        return Transcript(student = student, courses = courses)
    }

    private fun parseCourse(line: String): CourseRecord? {
        val cols = line.split(",").map { it.trim() }
        if (cols.size < 1 || cols[0].isBlank()) return null

        return CourseRecord(
            name       = cols[0],
            attendance = cols.getOrNull(1)?.toDoubleOrNull(),
            ca         = cols.getOrNull(2)?.toDoubleOrNull(),
            bonus      = cols.getOrNull(3)?.toDoubleOrNull(),
            finalExam  = cols.getOrNull(4)?.toDoubleOrNull()
        )
    }
}
