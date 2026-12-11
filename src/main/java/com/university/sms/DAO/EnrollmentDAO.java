
package com.university.sms.DAO;

import com.university.sms.exception.DatabaseOperationException;
import com.university.sms.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class EnrollmentDAO {

 public void enroll(long studentId, long courseId) {

  String query = "INSERT INTO enrollments(student_id, course_id) VALUES(?, ?) ON CONFLICT(student_id, course_id) DO NOTHING";

  try (Connection connection = DatabaseConnection.getConnection();
       PreparedStatement statement = connection.prepareStatement(query)) {

   statement.setLong(1, studentId);
   statement.setLong(2, courseId);

   if (statement.executeUpdate() == 0) {
    throw new IllegalArgumentException(
            "Student is already enrolled in this course."
    );
   }

  } catch (SQLException e) {
   throw new DatabaseOperationException(
           "Enrollment failed. Confirm that the student and course IDs exist.", e
   );
  }
 }

 public boolean updateGrade(long studentId, long courseId, double grade) {

  if (grade < 0 || grade > 100) {
   throw new IllegalArgumentException(
           "Grade must be between 0 and 100."
   );
  }

  String query = "UPDATE enrollments SET grade = ? WHERE student_id = ? AND course_id = ?";

  try (Connection connection = DatabaseConnection.getConnection();
       PreparedStatement statement = connection.prepareStatement(query)) {

   statement.setDouble(1, grade);
   statement.setLong(2, studentId);
   statement.setLong(3, courseId);

   return statement.executeUpdate() > 0;

  } catch (SQLException e) {
   throw new DatabaseOperationException(
           "Could not update enrollment grade.", e
   );
  }
 }

 public boolean remove(long studentId, long courseId) {

  String query = "DELETE FROM enrollments WHERE student_id = ? AND course_id = ?";

  try (Connection connection = DatabaseConnection.getConnection();
       PreparedStatement statement = connection.prepareStatement(query)) {

   statement.setLong(1, studentId);
   statement.setLong(2, courseId);

   return statement.executeUpdate() > 0;

  } catch (SQLException e) {
   throw new DatabaseOperationException(
           "Could not remove enrollment.", e
   );
  }
 }

 public Map<Long, Set<Long>> getCourseRosters() {

  Map<Long, Set<Long>> rosters = new HashMap<>();

  String query = "SELECT course_id, student_id FROM enrollments ORDER BY course_id, student_id";

  try (Connection connection = DatabaseConnection.getConnection();
       PreparedStatement statement = connection.prepareStatement(query);
       ResultSet result = statement.executeQuery()) {

   while (result.next()) {

    long courseId = result.getLong("course_id");
    long studentId = result.getLong("student_id");

    if (!rosters.containsKey(courseId)) {
     rosters.put(courseId, new LinkedHashSet<>());
    }

    rosters.get(courseId).add(studentId);
   }

   return rosters;

  } catch (SQLException e) {
   throw new DatabaseOperationException(
           "Could not build course rosters.", e
   );
  }
 }

 public List<String> getStudentCourseReport() {

  String query = "SELECT s.id, s.first_name, s.last_name, s.email, " +
          "c.course_code, c.title, e.enrollment_date, e.grade, " +
          "i.first_name AS instructor_first, " +
          "i.last_name AS instructor_last " +
          "FROM students s " +
          "LEFT JOIN enrollments e ON s.id = e.student_id " +
          "LEFT JOIN courses c ON e.course_id = c.id " +
          "LEFT JOIN instructors i ON c.instructor_id = i.id " +
          "ORDER BY s.id, c.course_code";

  List<String> rows = new ArrayList<>();

  try (Connection connection = DatabaseConnection.getConnection();
       PreparedStatement statement = connection.prepareStatement(query);
       ResultSet result = statement.executeQuery()) {

   while (result.next()) {

    String course = result.getString("course_code");
    String instructor = result.getString("instructor_first");

    String report = "Student #" + result.getLong("id")
            + " " + result.getString("first_name")
            + " " + result.getString("last_name")
            + " (" + result.getString("email") + ")";

    if (course == null) {
     report = report + " | Course: No courses";
    } else {
     report = report + " | Course: " + course
             + " - " + result.getString("title");
    }

    if (instructor == null) {
     report = report + " | Instructor: Unassigned";
    } else {
     report = report + " | Instructor: " + instructor
             + " " + result.getString("instructor_last");
    }

    report = report + " | Enrolled: "
            + result.getDate("enrollment_date");

    report = report + " | Grade: "
            + result.getObject("grade");

    rows.add(report);
   }

   return rows;

  } catch (SQLException e) {
   throw new DatabaseOperationException(
           "Could not generate student-course report.", e
   );
  }
 }
}
