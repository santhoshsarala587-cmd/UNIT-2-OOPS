import java.util.Scanner;
abstract class Course {
 int courseId;
 String courseName;
 String duration;
 String instructor;
 Course(int id, String name, String duration, String instructor) {
 this.courseId = id;
 this.courseName = name;
 this.duration = duration;
 this.instructor = instructor;
 }
 abstract void showCourse();
}
class SimpleCourse extends Course {
 SimpleCourse(int id, String name, String duration, String instructor) {
 super(id, name, duration, instructor);
 }
 void showCourse() {
 System.out.println("Course ID : " + courseId);
 System.out.println("Course Name : " + courseName);
 System.out.println("Duration : " + duration);
 System.out.println("Instructor : " + instructor);
 }
}
