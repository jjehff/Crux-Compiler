package crux;

final class Authors {
  // TODO: Add author information.
  static final Author[] all = {new Author("Jeff Dang", "25968232", "jeffmd")};
}


final class Author {
  final String name;
  final String studentId;
  final String uciNetId;

  Author(String name, String studentId, String uciNetId) {
    this.name = name;
    this.studentId = studentId;
    this.uciNetId = uciNetId;
  }
}
