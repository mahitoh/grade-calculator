# Student Grade Calculator (Dart)

Reads a `.xlsx` Excel sheet, calculates each student total score and letter grade, and writes the results back to a new output file.

---

## Score Breakdown (max 100)

| Component         | Accepted column names                                | Max |
|-------------------|------------------------------------------------------|-----|
| CA Score          | `ca`, `ca score`, `continuous assessment`, `test`    | 30  |
| Assignment Bonus  | `assignment`, `bonus`, `assignment bonus`, `hw`      | 10  |
| Exam Score        | `exam`, `exam score`, `final exam`, `examination`    | 60  |
| **Total**         | calculated automatically                             | 100 |

### Grading Scale

| Grade | Range    | Description   |
|-------|----------|---------------|
| A     | 70 - 100 | Excellent      |
| B     | 60 - 69  | Good           |
| C     | 50 - 59  | Average        |
| D     | 45 - 49  | Below Average  |
| E     | 40 - 44  | Poor           |
| F     | 0  - 39  | Fail           |

---

## Excel File Format

Your `.xlsx` file must have a **header row** in row 1 with at minimum:

```
| StudentID | Name | CA Score | Assignment Bonus | Exam Score |
```

Column names are **case-insensitive** and flexible.
`Total`, `Grade`, and `Remarks` columns are **added automatically** to the output file.

---

## Error Handling

| Situation                               | Behaviour                                      |
|-----------------------------------------|------------------------------------------------|
| File not found                          | Fatal error, stops with clear message          |
| Not a .xlsx file                        | Fatal error                                    |
| Workbook has no sheets                  | Fatal error                                    |
| Sheet is completely empty               | Fatal error                                    |
| Only a header row, no data              | Fatal error                                    |
| Required column missing (CA or Exam)    | Fatal error listing accepted column names      |
| Optional column missing (ID/Name/Bonus) | Warning, processing continues                  |
| Empty cell in a row                     | Row-level error, grade = N/A, shown in Remarks |
| Non-numeric score value                 | Row-level error                                |
| Negative score                          | Row-level error                                |
| Score exceeds maximum                   | Row-level warning, value capped at maximum     |
| Blank data rows                         | Silently skipped                               |

---

## Step 1 - Generate a Sample Excel File (optional)

```powershell
pip install openpyxl
python generate_sample.py           # creates grades.xlsx
python generate_sample.py my.xlsx   # custom name
```

The generated file contains 15 students including rows with intentional errors to test every error-handling path.

---

## Step 2 - Run

### Prerequisites
- Dart SDK 3.0+  https://dart.dev/get-dart
- Verify with: dart --version

```powershell
cd dart
dart pub get
dart run bin/main.dart ..\grades.xlsx ..\output.xlsx
```

Arguments are optional - the program will prompt interactively if omitted:

```powershell
dart run bin/main.dart
```

---

## Project Structure

```
grade-calculator/
+-- dart/
|   +-- pubspec.yaml               <- dependencies (spreadsheet_decoder)
|   +-- lib/
|   |   +-- student.dart           <- data model + grade logic
|   |   +-- grade_calculator.dart  <- Excel reading/writing + validation
|   +-- bin/
|       +-- main.dart              <- CLI entry point
+-- generate_sample.py             <- creates a test grades.xlsx
+-- README.md
```
