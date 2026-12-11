
package com.university.sms.DAO;

import com.university.sms.exception.DatabaseOperationException;
import com.university.sms.model.Instructor;
import com.university.sms.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class InstructorDAO {

 public Instructor create(Instructor instructor) {

  String query = "INSERT INTO instructors(first_name, last_name, email, department) VALUES(?, ?, ?, ?) RETURNING id";

  try (Connection connection = DatabaseConnection.getConnection();
       PreparedStatement statement = connection.prepareStatement(query)) {

   statement.setString(1, instructor.getFirstName());
   statement.setString(2, instructor.getLastName());
   statement.setString(3, instructor.getEmail());
   statement.setString(4, instructor.getDepartment());

   try (ResultSet result = statement.executeQuery()) {

    result.next();

    instructor.setId(result.getLong(1));

    return instructor;
   }

  } catch (SQLException e) {
   throw new DatabaseOperationException(
           "Could not create instructor.", e
   );
  }
 }
}
