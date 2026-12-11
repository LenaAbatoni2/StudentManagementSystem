
package com.university.sms.model;

public class Course {

 private long id;
 private String courseCode;
 private String title;
 private int credits;
 private Long instructorId;

 // Constructor
 public Course(long id, String courseCode, String title,
               int credits, Long instructorId) {

  this.id = id;
  this.courseCode = courseCode;
  this.title = title;
  setCredits(credits);
  this.instructorId = instructorId;
 }

 // Getters and Setters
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
  this.courseCode = courseCode;
 }

 public String getTitle() {
  return title;
 }

 public void setTitle(String title) {
  this.title = title;
 }

 public int getCredits() {
  return credits;
 }

 public void setCredits(int credits) {

  if (credits < 1 || credits > 10) {
   throw new IllegalArgumentException(
           "Credits must be from 1 to 10."
   );
  }

  this.credits = credits;
 }

 public Long getInstructorId() {
  return instructorId;
 }

 public void setInstructorId(Long instructorId) {
  this.instructorId = instructorId;
 }

 // toString method
 @Override
 public String toString() {
  return id + " | " + courseCode
          + " | " + title
          + " | " + credits + " credits"
          + " | Instructor: "
          + (instructorId == null ? "Unassigned" : instructorId);
 }
}
