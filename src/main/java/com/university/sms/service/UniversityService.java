
package com.university.sms.service;

import com.university.sms.DAO.StudentDAO;
import com.university.sms.DAO.CourseDAO;
import com.university.sms.DAO.EnrollmentDAO;
import com.university.sms.DAO.InstructorDAO;

import com.university.sms.model.Student;
import com.university.sms.model.Course;
import com.university.sms.model.Instructor;
import com.university.sms.model.GraduateStudent;
import com.university.sms.model.UndergraduateStudent;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class UniversityService {

 private final StudentDAO students = new StudentDAO();
 private final CourseDAO courses = new CourseDAO();
 private final EnrollmentDAO enrollments = new EnrollmentDAO();
 private final InstructorDAO instructors = new InstructorDAO();

 public Student addStudent(String firstName, String lastName,
                           String email, String type, double gpa) {

  Student student;

  if (type.equalsIgnoreCase("G")) {
   student = new GraduateStudent(0, firstName, lastName, email, gpa);
  } else if (type.equalsIgnoreCase("U")) {
   student = new UndergraduateStudent(0, firstName, lastName, email, gpa);
  } else {
   throw new IllegalArgumentException(
           "Student type must be U or G."
   );
  }

  return students.create(student);
 }

 public List<Student> students() {
  return students.findAll();
 }

 public boolean deleteStudent(long id) {
  return students.delete(id);
 }

 public Course addCourse(String code, String title,
                         int credits, Long instructor) {

  Course course = new Course(
          0, code, title, credits, instructor
  );

  return courses.create(course);
 }

 public List<Course> courses() {
  return courses.findAll();
 }

 public boolean deleteCourse(long id) {
  return courses.delete(id);
 }

 public Instructor addInstructor(String firstName, String lastName,
                                 String email, String department) {

  Instructor instructor = new Instructor(
          0, firstName, lastName, email, department
  );

  return instructors.create(instructor);
 }

 public void enroll(long studentId, long courseId) {
  enrollments.enroll(studentId, courseId);
 }

 public boolean updateGrade(long studentId, long courseId,
                            double grade) {

  return enrollments.updateGrade(studentId, courseId, grade);
 }

 public boolean removeEnrollment(long studentId, long courseId) {
  return enrollments.remove(studentId, courseId);
 }

 public List<String> report() {
  return enrollments.getStudentCourseReport();
 }

 public Map<Long, Set<Long>> buildCourseRosters() {
  return enrollments.getCourseRosters();
 }

 public Map<Long, Long> instructorAssignments() {
  return courses.getInstructorAssignments();
 }
}
