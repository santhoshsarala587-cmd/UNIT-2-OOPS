public class Main {
 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 Course[] courses = new Course[5];
 int count = 0;
 int choice;
 do {
 System.out.println("\n--- COURSE MANAGEMENT SYSTEM ---");
 System.out.println("1. Add Course");
 System.out.println("2. View Courses");
 System.out.println("3. Exit");
 System.out.print("Enter choice: ");
 choice = sc.nextInt();
 sc.nextLine();
 if (choice == 1) {
 if (count >= 5) {
 System.out.println("Course limit reached!");
 } else {
 System.out.print("Enter Course ID: ");
 int id = sc.nextInt();
 sc.nextLine();
 System.out.print("Enter Course Name: ");
 String name = sc.nextLine();
 System.out.print("Enter Course Duration: ");
 String duration = sc.nextLine();
 System.out.print("Enter Instructor Name: ");
 String instructor = sc.nextLine();
 courses[count] = new SimpleCourse(id, name, duration, instructor);
 count++;
 System.out.println("Course added successfully!");
 }
 } else if (choice == 2) {
 if (count == 0) {
 System.out.println("No courses available.");
 } else {
 for (int i = 0; i < count; i++) {
 System.out.println("\n--- Course Details ---");
 courses[i].showCourse();
 }
 }
 } else if (choice == 3) {
 System.out.println("Program exited");
 } else {
 System.out.println("Invalid choice!");
 }
 } while (choice != 3);
 sc.close();
 }
}