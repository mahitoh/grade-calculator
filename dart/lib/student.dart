/// A single course with a name and a score out of 100.
class Course {
  final String name;
  final double score; // 0 – 100

  Course({required this.name, required this.score});
}

/// A student with an ID, a name, and exactly 6 courses.
class Student {
  final String id;
  final String name;
  final List<Course> courses; // always 6 entries

  Student({required this.id, required this.name, required this.courses});
}
