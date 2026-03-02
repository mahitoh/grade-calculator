import 'student.dart';

// ── GradeCalculator ───────────────────────────────────────────────────────────

class GradeCalculator {
  /// Number of courses every student must have.
  static const int courseCount = 6;

  /// Letter grade for a score out of 100.
  static String letterGrade(double score) {
    if (score >= 70) return 'A';
    if (score >= 60) return 'B';
    if (score >= 50) return 'C';
    if (score >= 45) return 'D';
    if (score >= 40) return 'E';
    return 'F';
  }

  /// Human-readable description for a letter grade.
  static String gradeDescription(String grade) => switch (grade) {
        'A' => 'Excellent',
        'B' => 'Good',
        'C' => 'Average',
        'D' => 'Below Average',
        'E' => 'Poor',
        'F' => 'Fail',
        _ => '-',
      };

  /// Average score across all courses.
  static double average(Student student) {
    if (student.courses.isEmpty) return 0;
    return student.courses.map((c) => c.score).reduce((a, b) => a + b) /
        student.courses.length;
  }

  /// Overall letter grade based on the average.
  static String overallGrade(Student student) => letterGrade(average(student));

  /// Overall grade description based on the average.
  static String overallDescription(Student student) =>
      gradeDescription(overallGrade(student));
}
