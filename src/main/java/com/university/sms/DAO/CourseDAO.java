
package com.university.sms.DAO;

import com.university.sms.exception.DatabaseOperationException;
import com.university.sms.model.Course;
import com.university.sms.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CourseDAO {

 public Course create(Course course) {

  String query = "INSERT INTO courses(course_code, title, credits, instructor_id) VALUES(?, ?, ?, ?) RETURNING id";

  try (Connection connection = DatabaseConnection.getConnection();
       PreparedStatement statement = connection.prepareStatement(query)) {

   statement.setString(1, course.getCourseCode());
   statement.setString(2, course.getTitle());
   statement.setInt(3, course.getCredits());

   if (course.getInstructorId() == null) {
    statement.setNull(4, Types.BIGINT);
   } else {
    statement.setLong(4, course.getInstructorId());
   }

   try (ResultSet result = statement.executeQuery()) {
    result.next();
    course.setId(result.getLong(1));
    return course;
   }

  } catch (SQLException e) {
   throw new DatabaseOperationException("Could not create course.", e);
  }
 }

 public List<Course> findAll() {

  List<Course> courses = new ArrayList<>();

  String query = "SELECT * FROM courses ORDER BY course_code";

  try (Connection connection = DatabaseConnection.getConnection();
       PreparedStatement statement = connection.prepareStatement(query);
       ResultSet result = statement.executeQuery()) {

   while (result.next()) {

    long instructorId = result.getLong("instructor_id");

    Long instructor = result.wasNull() ? null : instructorId;

    Course course = new Course(
            result.getLong("id"),
            result.getString("course_code"),
            result.getString("title"),
            result.getInt("credits"),
            instructor
    );

    courses.add(course);
   }

   return courses;

  } catch (SQLException e) {
   throw new DatabaseOperationException("Could not list courses.", e);
  }
 }

 public Map<Long, Long> getInstructorAssignments() {

  Map<Long, Long> assignments = new HashMap<>();

  String query = "SELECT id, instructor_id FROM courses WHERE instructor_id IS NOT NULL";

  try (Connection connection = DatabaseConnection.getConnection();
       PreparedStatement statement = connection.prepareStatement(query);
       ResultSet result = statement.executeQuery()) {

   while (result.next()) {
    assignments.put(
            result.getLong("id"),
            result.getLong("instructor_id")
    );
   }

   return assignments;

  } catch (SQLException e) {
   throw new DatabaseOperationException(
           "Could not load instructor assignments.", e
   );
  }
 }

 public boolean delete(long id) {

  String query = "DELETE FROM courses WHERE id = ?";

  try (Connection connection = DatabaseConnection.getConnection();
       PreparedStatement statement = connection.prepareStatement(query)) {

   statement.setLong(1, id);

   return statement.executeUpdate() > 0;

  } catch (SQLException e) {
   throw new DatabaseOperationException("Could not delete course.", e);
  }
 }
}
