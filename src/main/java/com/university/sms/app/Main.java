
package com.university.sms.app;

import com.university.sms.service.UniversityService;
import com.university.sms.exception.DatabaseOperationException;

import java.util.List;
import java.util.Scanner;

public class Main {

 private static final Scanner IN = new Scanner(System.in);
 private static final UniversityService service = new UniversityService();

 public static void main(String[] args) {

  System.out.println("=== UNIVERSITY STUDENT MANAGEMENT SYSTEM ===");


  boolean running = true;

  while (running) {

   menu();

   try {
    int choice = readInt("Choose: ");

    switch (choice) {

     case 1:
      addStudent();
      break;

     case 2:
      listStudents();
      break;

     case 3:
      deleteStudent();
      break;

     case 4:
      addInstructor();
      break;

     case 5:
      addCourse();
      break;

     case 6:
      listCourses();
      break;

     case 7:
      enroll();
      break;

     case 8:
      showReport();
      break;

     case 9:
      updateGrade();
      break;

     case 10:
      removeEnrollment();
      break;

     case 0:
      running = false;
      break;

     default:
      System.out.println("Choose a listed option.");
    }

   } catch (IllegalArgumentException | DatabaseOperationException e) {

    System.out.println("Operation failed: " + e.getMessage());

   } catch (Exception e) {

    System.out.println("Unexpected error: " + e.getMessage());
   }
  }

  System.out.println("Goodbye!");
  IN.close();
 }

 private static void menu() {

  System.out.println("\n========== MENU ==========");
  System.out.println("1. Add student");
  System.out.println("2. List students");
  System.out.println("3. Delete student");
  System.out.println("4. Add instructor");
  System.out.println("5. Add course");
  System.out.println("6. List courses");
  System.out.println("7. Enroll student");
  System.out.println("8. Student-course report");
  System.out.println("9. Update grade");
  System.out.println("10. Remove enrollment");
  System.out.println("0. Exit");
 }

 private static void addStudent() {

  String firstName = read("First name: ");
  String lastName = read("Last name: ");
  String email = read("Email: ");
  String type = read("Type (U=Undergraduate, G=Graduate): ");
  double gpa = readDouble("GPA (0-4): ");

  System.out.println(
          "Created: " + service.addStudent(
                  firstName, lastName, email, type, gpa
          )
  );
 }

 private static void listStudents() {

  List<com.university.sms.model.Student> students = service.students();

  if (students.isEmpty()) {
   System.out.println("No students found.");
  } else {
   for (com.university.sms.model.Student student : students) {
    System.out.println(student);
   }
  }
 }

 private static void deleteStudent() {

  long id = readLong("Student ID: ");

  if (service.deleteStudent(id)) {
   System.out.println("Student deleted.");
  } else {
   System.out.println("Student not found.");
  }
 }

 private static void addInstructor() {

  String firstName = read("First name: ");
  String lastName = read("Last name: ");
  String email = read("Email: ");
  String department = read("Department: ");

  System.out.println(
          "Created instructor: " +
                  service.addInstructor(
                          firstName, lastName, email, department
                  ).getId()
  );
 }

 private static void addCourse() {

  String code = read("Course code: ");
  String title = read("Title: ");
  int credits = readInt("Credits (1-10): ");

  String raw = read("Instructor ID (blank for none): ");

  Long instructor = null;

  if (!raw.isBlank()) {
   instructor = Long.parseLong(raw);
  }

  System.out.println(
          "Created: " + service.addCourse(
                  code, title, credits, instructor
          )
  );
 }

 private static void listCourses() {

  service.courses().forEach(System.out::println);
 }

 private static void enroll() {

  long studentId = readLong("Student ID: ");
  long courseId = readLong("Course ID: ");

  service.enroll(studentId, courseId);

  System.out.println("Student enrolled.");
 }

 private static void showReport() {

  List<String> rows = service.report();

  if (rows.isEmpty()) {
   System.out.println("No students found.");
  } else {
   for (String row : rows) {
    System.out.println(row);
   }
  }
 }

 private static void updateGrade() {

  long studentId = readLong("Student ID: ");
  long courseId = readLong("Course ID: ");
  double grade = readDouble("Grade (0-100): ");

  if (service.updateGrade(studentId, courseId, grade)) {
   System.out.println("Grade updated.");
  } else {
   System.out.println("Enrollment not found.");
  }
 }

 private static void removeEnrollment() {

  long studentId = readLong("Student ID: ");
  long courseId = readLong("Course ID: ");

  if (service.removeEnrollment(studentId, courseId)) {
   System.out.println("Enrollment removed.");
  } else {
   System.out.println("Enrollment not found.");
  }
 }

 private static String read(String prompt) {

  System.out.print(prompt);
  return IN.nextLine().trim();
 }

 private static int readInt(String prompt) {

  return Integer.parseInt(read(prompt));
 }

 private static long readLong(String prompt) {

  return Long.parseLong(read(prompt));
 }

 private static double readDouble(String prompt) {

  return Double.parseDouble(read(prompt));
 }
}
