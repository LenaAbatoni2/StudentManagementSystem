
package com.university.sms.model;

public class Course {

 private long id;
 private String courseCode;
 private String title;
 private int credits;
 private Long instructorId;

 public Course(long id, String courseCode, String title,
               int credits, Long instructorId) {

  this.id = id;
  setCourseCode(courseCode);
  setTitle(title);
  setCredits(credits);
  this.instructorId = instructorId;
 }

 public long getId() {
  return id;
 }

 public void setId(long id) {
  this.id = id;
 }

 public String getCourseCode() {
  return courseCode;
 }

 public void setCourseCode(String courseCode) {
  if (courseCode == null || courseCode.isBlank()) {
   throw new IllegalArgumentException("Course code cannot be empty.");
  }
  this.courseCode = courseCode;
 }

 public String getTitle() {
  return title;
 }

 public void setTitle(String title) {
  if (title == null || title.isBlank()) {
   throw new IllegalArgumentException("Course title cannot be empty.");
  }
  this.title = title;
 }

 public int getCredits() {
  return credits;
 }

 public void setCredits(int credits) {
  if (credits < 1 || credits > 10) {
   throw new IllegalArgumentException("Credits must be from 1 to 10.");
  }
  this.credits = credits;
 }

 public Long getInstructorId() {
  return instructorId;
 }

 public void setInstructorId(Long instructorId) {
  this.instructorId = instructorId;
 }

 @Override
 public String toString() {
  String instructor;

  if (instructorId == null) {
   instructor = "Unassigned";
  } else {
   instructor = String.valueOf(instructorId);
  }

  return id + " | " + courseCode
          + " | " + title
          + " | " + credits + " credits"
          + " | Instructor: " + instructor;
 }
}
