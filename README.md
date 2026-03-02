# Grade Calculator

A comprehensive student grade calculator application with implementations in **Dart** and **Kotlin**. This project demonstrates cross-language development with identical functionality across platforms.

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Project Structure](#project-structure)
- [Dart Implementation](#dart-implementation)
- [Kotlin Implementation](#kotlin-implementation)
- [CSV File Format](#csv-file-format)
- [Grade Calculation](#grade-calculation)
- [Contributing](#contributing)

## Overview

Grade Calculator is a command-line application that processes student academic records and generates comprehensive grade reports. It supports multiple input formats and provides detailed transcript analysis with GPA calculations.

The project includes two complete implementations:
- **Dart**: Interactive CLI with file selection
- **Kotlin**: Flexible path input with enhanced transcript formatting

## Features

✅ **Dual Language Support** - Dart and Kotlin implementations  
✅ **CSV Processing** - Read and parse student grade data  
✅ **Letter Grading** - Automatic grade conversion from numeric scores  
✅ **GPA Calculation** - Cumulative GPA and individual course GPA  
✅ **Flexible Input** - Support for multiple input formats  
✅ **Interactive Selection** - Browse and select CSV files (Dart)  
✅ **Transcript Reports** - Detailed student transcript output  
✅ **Pass/Fail Status** - Course pass/fail determination  

## Project Structure

```
grade-calculator/
├── dart/
│   ├── pubspec.yaml              # Dart package manifest
│   ├── bin/
│   │   └── main.dart             # Dart CLI entry point
│   ├── lib/
│   │   ├── grade_calculator.dart # Core calculation logic
│   │   └── student.dart          # Student & Course data models
│   └── students/
│       ├── student.csv
│       ├── student_average.csv
│       ├── student_fail.csv
│       ├── student_mixed.csv
│       └── student_perfect.csv
│
├── kotlin/
│   ├── src/
│   │   ├── Main.kt               # Kotlin CLI entry point
│   │   ├── calculator/
│   │   │   └── GradeCalculator.kt    # Core calculation logic
│   │   ├── model/
│   │   │   ├── CourseRecord.kt       # Course data model
│   │   │   ├── GradeReport.kt        # Grade report model
│   │   │   └── Student.kt            # Student data model
│   │   └── reader/
│   │       └── CsvReader.kt          # CSV parsing logic
│   └── grades.csv
│
├── .gitignore
└── README.md
```

## Dart Implementation

### Setup

1. **Install Dart SDK** (version 3.0.0 or later)
   - Download from [dart.dev](https://dart.dev/get-dart)

2. **Navigate to Dart Directory**
   ```bash
   cd dart
   ```

3. **Get Dependencies**
   ```bash
   dart pub get
   ```

### Running the Application

```bash
dart run
```

The application will:
1. Scan the `students/` directory for CSV files
2. Display a list of available files
3. Prompt you to select a file by number
4. Parse the CSV and calculate grades
5. Display the results with letter grades and average

### Example Output (Dart)

```
  ═══════════════════════════════════════════════════════════════════════════
  STUDENT REPORT
  ═══════════════════════════════════════════════════════════════════════════

  ID: STD001
  Name: John Doe

  ─────────────────────────────────────────────────────────────────────────

  Course              Score  Grade  Description
  ─────────────────────────────────────────────────────────────────────────
  Mathematics           85    A      Excellent
  English               78    B      Good
  Science               92    A      Excellent
  History               65    B      Good
  PE                    75    B      Good
  Art                   88    A      Excellent

  ─────────────────────────────────────────────────────────────────────────

  Average Score: 80.50
  Overall Grade: A (Excellent)

  ═══════════════════════════════════════════════════════════════════════════
```

## Kotlin Implementation

### Setup

1. **Install Java/Kotlin Development Kit**
   - JDK 11+ required
   - Kotlin 1.8+ required

2. **Navigate to Kotlin Directory**
   ```bash
   cd kotlin
   ```

3. **Compile the Project**
   ```bash
   kotlinc src -d out
   ```

### Running the Application

```bash
java -cp out:. MainKt
```

The application will:
1. Prompt for a CSV file path (or use default `grades.csv`)
2. Read and parse the file
3. Calculate grades and GPA for each course
4. Display a comprehensive transcript with CGPA, best course, and pass rate

### Example Output (Kotlin)

```
════════════════════════════════════════════════════════════════
  TRANSCRIPT  |  Jane Smith  (STD002)
════════════════════════════════════════════════════════════════

  |  Course            |  Att   CA  Bonus  Final |  Total  Grade  GPA   Status   |
  |───────────────────┼────────────────────────┼──────────────────────────────┤
  |  Mathematics      |  18.0 25.0  2.0   42.0 |  87.00  A-    3.7   PASS    |
  |  Physics          |  20.0 20.0  1.0   38.0 |  79.00  B+    3.3   PASS    |
  |  Chemistry        |  15.0 15.0  0.0   35.0 |  65.00  C+    2.3   PASS    |
  |  English          |  19.0 22.0  2.0   40.0 |  83.00  A-    3.7   PASS    |
  |  History          |  18.0 18.0  1.0   36.0 |  73.00  B-    2.7   PASS    |
  |  Economics        |  17.0 19.0  0.0   37.0 |  73.00  B-    2.7   PASS    |
  |───────────────────┼────────────────────────┼──────────────────────────────┤

  Courses passed : 6 / 6
  CGPA           : 3.13  (A)
  Best course    : Mathematics — 87.00 (A-)
════════════════════════════════════════════════════════════════
```

## CSV File Format

### Dart Format

The Dart implementation expects a CSV with the following structure:

```csv
ID,STD001
Name,John Doe

Course,Score
Mathematics,85
English,78
Science,92
History,65
PE,75
Art,88
```

**Requirements:**
- Exactly 6 courses required
- Scores must be between 0-100
- Header row includes "Course" and "Score"

### Kotlin Format

The Kotlin implementation expects:

```csv
Student,ID,Name
Student,STD002,Jane Smith

Course,Attendance,CA,Bonus,Final Exam
Mathematics,18,25,2,42
Physics,20,20,1,38
Chemistry,15,15,0,35
English,19,22,2,40
History,18,18,1,36
Economics,17,19,0,37
```

**Requirements:**
- Student info in first row after header
- 6 courses required
- Component columns: Attendance, CA (Continuous Assessment), Bonus, Final Exam
- Scores are combined to calculate total (max 100)
- Missing values are treated as 0

## Grade Calculation

### Dart Grading Scale

| Range | Grade | Description |
|-------|-------|-------------|
| 70-100 | A | Excellent |
| 60-69 | B | Good |
| 50-59 | C | Average |
| 45-49 | D | Below Average |
| 40-44 | E | Poor |
| 0-39 | F | Fail |

### Kotlin Grading Scale & GPA

| Range | Grade | GPA |
|-------|-------|-----|
| 95-100 | A+ | 4.0 |
| 90-94 | A | 4.0 |
| 85-89 | A- | 3.7 |
| 80-84 | B+ | 3.3 |
| 75-79 | B | 3.0 |
| 70-74 | B- | 2.7 |
| 65-69 | C+ | 2.3 |
| 60-64 | C | 2.0 |
| 50-59 | D | 1.0 |
| 0-49 | F | 0.0 |

**Key Metrics:**
- **GPA**: Individual course grade points (Kotlin only)
- **CGPA**: Cumulative GPA across all courses (Kotlin only)
- **Pass Mark**: 50 (Kotlin), 40 (Dart)

## Contributing

1. **Testing**: Add test CSV files to validate new features
2. **Documentation**: Update README for significant changes
3. **Code Style**: Follow language conventions (Effective Dart, Kotlin Style Guide)
4. **Features**: Consider implementing in both languages for consistency

## License

This project is open source and available under the MIT License.
