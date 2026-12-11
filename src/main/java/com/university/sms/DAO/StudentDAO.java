
package com.university.sms.DAO;

import com.university.sms.exception.DatabaseOperationException;
import com.university.sms.model.Student;
import com.university.sms.model.GraduateStudent;
import com.university.sms.model.UndergraduateStudent;
import com.university.sms.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentDAO {

 public Student create(Student student) {

  String query = "INSERT INTO students(first_name, last_name, email, student_type, gpa) VALUES(?, ?, ?, ?, ?) RETURNING id";

  try (Connection connection = DatabaseConnection.getConnection();
       PreparedStatement statement = connection.prepareStatement(query)) {

   statement.setString(1, student.getFirstName());
   statement.setString(2, student.getLastName());
   statement.setString(3, student.getEmail());
   statement.setString(4, student.getStudentType());
   statement.setDouble(5, student.calculateGPA());

   try (ResultSet result = statement.executeQuery()) {

    result.next();

    student.setId(result.getLong(1));

    return student;
   }

  } catch (SQLException e) {
   throw new DatabaseOperationException(
           "Could not create student. Check that the email is unique and the database is available.", e
   );
  }
 }

 public List<Student> findAll() {

  List<Student> students = new ArrayList<>();

  String query = "SELECT * FROM students ORDER BY id";

  try (Connection connection = DatabaseConnection.getConnection();
       PreparedStatement statement = connection.prepareStatement(query);
       ResultSet result = statement.executeQuery()) {

   while (result.next()) {
    students.add(map(result));
   }

   return students;

  } catch (SQLException e) {
   throw new DatabaseOperationException(
           "Could not list students.", e
   );
  }
 }

 public Optional<Student> findById(long id) {

  String query = "SELECT * FROM students WHERE id = ?";

  try (Connection connection = DatabaseConnection.getConnection();
       PreparedStatement statement = connection.prepareStatement(query)) {

   statement.setLong(1, id);

   try (ResultSet result = statement.executeQuery()) {

    if (result.next()) {
     return Optional.of(map(result));
    } else {
     return Optional.empty();
    }
   }

  } catch (SQLException e) {
   throw new DatabaseOperationException(
           "Could not find student.", e
   );
  }
 }

 public boolean update(Student student) {

  String query = "UPDATE students SET first_name = ?, last_name = ?, email = ?, student_type = ?, gpa = ? WHERE id = ?";

  try (Connection connection = DatabaseConnection.getConnection();
       PreparedStatement statement = connection.prepareStatement(query)) {

   statement.setString(1, student.getFirstName());
   statement.setString(2, student.getLastName());
   statement.setString(3, student.getEmail());
   statement.setString(4, student.getStudentType());
   statement.setDouble(5, student.calculateGPA());
   statement.setLong(6, student.getId());

   return statement.executeUpdate() > 0;

  } catch (SQLException e) {
   throw new DatabaseOperationException(
           "Could not update student.", e
   );
  }
 }

 public boolean delete(long id) {

  String query = "DELETE FROM students WHERE id = ?";

  try (Connection connection = DatabaseConnection.getConnection();
       PreparedStatement statement = connection.prepareStatement(query)) {

   statement.setLong(1, id);

   return statement.executeUpdate() > 0;

  } catch (SQLException e) {
   throw new DatabaseOperationException(
           "Could not delete student.", e
   );
  }
 }

 private Student map(ResultSet result) throws SQLException {

  String type = result.getString("student_type");

  long id = result.getLong("id");
  String firstName = result.getString("first_name");
  String lastName = result.getString("last_name");
  String email = result.getString("email");
  double gpa = result.getDouble("gpa");

  if (type.equals("GRADUATE")) {
   return new GraduateStudent(
           id, firstName, lastName, email, gpa
   );
  } else {
   return new UndergraduateStudent(
           id, firstName, lastName, email, gpa
   );
  }
 }
}
