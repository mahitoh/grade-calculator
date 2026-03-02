import 'dart:io';
import 'package:grade_calculator/grade_calculator.dart';
import 'package:grade_calculator/student.dart';

void main() {
  _printBanner();

  // ── Discover available CSV files ─────────────────────────────────────────
  const studentsDir = 'students';
  final dir = Directory(studentsDir);

  if (!dir.existsSync()) {
    stderr.writeln('Error: "$studentsDir/" folder not found.');
    stderr
        .writeln('Create a "students/" folder and place CSV files inside it.');
    exit(1);
  }

  final csvFiles = dir
      .listSync()
      .whereType<File>()
      .where((f) => f.path.endsWith('.csv'))
      .map((f) => f.uri.pathSegments.last)
      .toList()
    ..sort();

  if (csvFiles.isEmpty) {
    stderr.writeln('Error: no CSV files found in "$studentsDir/".');
    exit(1);
  }

  // ── Let user pick a file ──────────────────────────────────────────────────
  print('  Available student sheets:');
  print('');
  for (int i = 0; i < csvFiles.length; i++) {
    print('    [${i + 1}] ${csvFiles[i]}');
  }
  print('');

  int choice = 0;
  while (choice < 1 || choice > csvFiles.length) {
    stdout.write('  Select a file (1-${csvFiles.length}): ');
    final input = stdin.readLineSync()?.trim() ?? '';
    choice = int.tryParse(input) ?? 0;
    if (choice < 1 || choice > csvFiles.length) {
      print('  Please enter a number between 1 and ${csvFiles.length}.');
    }
  }

  final dataFile = csvFiles[choice - 1];
  print('');

  // ── Load and process ──────────────────────────────────────────────────────
  final student = _parseCsv(File('$studentsDir/$dataFile').readAsStringSync());

  if (student.courses.length != GradeCalculator.courseCount) {
    stderr.writeln('Error: expected ${GradeCalculator.courseCount} courses, '
        'found ${student.courses.length} in "$dataFile".');
    exit(1);
  }

  _printResults(student);
}

// ── CSV parser ────────────────────────────────────────────────────────────────
// Expected format (student.csv):
//   ID,<id>
//   Name,<name>
//
//   Course,Score
//   <course name>,<score>
//   ...  (6 rows)

Student _parseCsv(String raw) {
  final lines = raw
      .split(RegExp(r'\r?\n'))
      .map((l) => l.trim())
      .where((l) => l.isNotEmpty)
      .toList();

  String id = '';
  String name = '';
  final courses = <Course>[];
  bool inCourses = false;

  for (final line in lines) {
    final parts = line.split(',');

    if (parts[0].toUpperCase() == 'ID') {
      id = parts.sublist(1).join(',').trim();
      continue;
    }

    if (parts[0].toUpperCase() == 'NAME') {
      name = parts.sublist(1).join(',').trim();
      continue;
    }

    // Skip the "Course,Score" header row
    if (parts[0].toUpperCase() == 'COURSE') {
      inCourses = true;
      continue;
    }

    if (inCourses && parts.length >= 2) {
      final courseName = parts.sublist(0, parts.length - 1).join(',').trim();
      final score = double.tryParse(parts.last.trim());
      if (score == null || score < 0 || score > 100) {
        stderr.writeln('Warning: invalid score for "$courseName", skipping.');
        continue;
      }
      courses.add(Course(name: courseName, score: score));
    }
  }

  if (id.isEmpty || name.isEmpty) {
    stderr.writeln('Error: missing ID or Name row in student.csv');
    exit(1);
  }

  return Student(id: id, name: name, courses: courses);
}

// ── Display ───────────────────────────────────────────────────────────────────

void _printBanner() {
  print('');
  print('  ╔══════════════════════════════════════════════════════╗');
  print('  ║         STUDENT GRADE CALCULATOR  (Dart)             ║');
  print('  ╚══════════════════════════════════════════════════════╝');
  print('');
}

void _printResults(Student student) {
  const wCourse = 28;
  const wScore = 8;
  const wGrade = 7;

  String padL(String s, int w) => s.padRight(w);
  String padR(String s, int w) => s.padLeft(w);

  final header = '  ' +
      padL('Course', wCourse) +
      padR('Score', wScore) +
      padR('Grade', wGrade) +
      '  Remarks';
  final sep = '  ' + '─' * (header.length - 2);

  print('  Student : ${student.name}  (${student.id})');
  print('');
  print(sep);
  print(header);
  print(sep);

  for (final c in student.courses) {
    final grade = GradeCalculator.letterGrade(c.score);
    final desc = GradeCalculator.gradeDescription(grade);
    print('  ' +
        padL(c.name, wCourse) +
        padR(c.score.toStringAsFixed(1), wScore) +
        padR(grade, wGrade) +
        '  $desc');
  }

  print(sep);

  final avg = GradeCalculator.average(student);
  final overall = GradeCalculator.overallGrade(student);
  final overallDesc = GradeCalculator.overallDescription(student);

  print('');
  print('  Average score : ${avg.toStringAsFixed(2)}');
  print('  Overall grade : $overall  ($overallDesc)');
  print('');
}
