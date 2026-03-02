import calculator.GradeCalculator
import model.GradeReport
import reader.CsvReader

private const val DEFAULT_CSV = "grades.csv"

fun main() {
    print("Enter path to CSV file [default: $DEFAULT_CSV]: ")
    val path = readLine()?.trim()?.ifEmpty { null } ?: DEFAULT_CSV

    val (student, courses) = try {
        CsvReader.read(path)
    } catch (e: Exception) {
        println("Error: ${e.message}")
        return
    }

    if (courses.isEmpty()) {
        println("No course records found in $path.")
        return
    }

    val reports = courses.map { GradeCalculator.buildReport(it) }

    println()
    println("${"═".repeat(60)}")
    println("  TRANSCRIPT  |  ${student.name}  (${student.id})")
    println("${"═".repeat(60)}")
    println()
    println("  ${"|  %-18s".format("Course")}|  Att   CA  Bonus  Final |  Total  Grade  GPA  Status  |")
    println("  ${"|".padEnd(21, '─')}|${"─".repeat(26)}|${"─".repeat(30)}|")

    reports.forEach { printRow(it) }

    println("  ${"|".padEnd(21, '─')}|${"─".repeat(26)}|${"─".repeat(30)}|")
    printTranscriptSummary(reports)
}

// ── One course row ────────────────────────────────────────────────────────────

private fun printRow(r: GradeReport) {
    val c = r.course
    fun cell(v: Double?) = v?.let { "%5.1f".format(it) } ?: "  —  "

    val name    = c.name.take(18).padEnd(18)
    val att     = cell(c.attendance)
    val ca      = cell(c.ca)
    val bonus   = cell(c.bonus)
    val final   = cell(c.finalExam)
    val total   = "%6.2f".format(r.totalScore)
    val grade   = r.letterGrade.padEnd(4)
    val gpa     = "%.1f".format(r.gpa)
    val status  = r.status

    println("  |  $name|$att $ca $bonus $final |  $total  $grade $gpa   $status   |")
}

// ── Transcript summary ────────────────────────────────────────────────────────

private fun printTranscriptSummary(reports: List<GradeReport>) {
    val cgpa   = GradeCalculator.cgpa(reports)
    val best   = GradeCalculator.bestCourse(reports) ?: return
    val passed = GradeCalculator.passCount(reports)

    println()
    println("  Courses passed : $passed")
    println("  CGPA           : ${"%4.2f".format(cgpa)}  (${GradeCalculator.letterGrade(cgpa * 25)})")
    println("  Best course    : ${best.course.name} — ${"%,.2f".format(best.totalScore)} (${best.letterGrade})")
    println("${"═".repeat(60)}")
    println()
}