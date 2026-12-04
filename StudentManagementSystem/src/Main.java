
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        int choice = 0;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        System.out.print("Enter ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        if (id <= 0 || age <= 0 || age > 120 ||
                            name.isBlank() || course.isBlank() ||
                            email.isBlank()) {
                            System.out.println("Invalid student details.");
                            break;
                        }

                        dao.addStudent(new Student(
                            id, name, age, course, email
                        ));
                        break;

                    case 2:
                        dao.viewStudents();
                        break;

                    case 3:
                        System.out.print("Enter Student ID: ");
                        dao.searchStudent(
                            Integer.parseInt(sc.nextLine())
                        );
                        break;

                    case 4:
                        System.out.print("Enter Student ID: ");
                        int updateId = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter New Age: ");
                        int newAge = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter New Course: ");
                        String newCourse = sc.nextLine();

                        System.out.print("Enter New Email: ");
                        String newEmail = sc.nextLine();

                        if (newAge <= 0 || newAge > 120 ||
                            newName.isBlank() || newCourse.isBlank() ||
                            newEmail.isBlank()) {
                            System.out.println("Invalid student details.");
                            break;
                        }

                        dao.updateStudent(
                            updateId, newName, newAge,
                            newCourse, newEmail
                        );
                        break;

                    case 5:
                        System.out.print("Enter Student ID: ");
                        int deleteId = Integer.parseInt(sc.nextLine());

                        dao.deleteStudent(deleteId);
                        break;

                    case 6:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter valid numbers.");
            }

        } while (choice != 6);

        sc.close();
    }
}
