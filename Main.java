
import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        try {
            manager.loadStudents();
        } catch (IOException e) {
            System.out.println("Unable to load records: " + e.getMessage());
        }

        int choice = 0;

        while (choice != 7) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Save Students");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        System.out.print("Enter Student ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();

                        System.out.print("Enter Marks: ");
                        double marks = Double.parseDouble(sc.nextLine());

                        manager.addStudent(id, name, dept, marks);
                        break;

                    case 2:
                        manager.viewStudents();
                        break;

                    case 3:
                        System.out.print("Enter Student ID: ");
                        id = Integer.parseInt(sc.nextLine());

                        manager.searchStudent(id);
                        break;

                    case 4:
                        System.out.print("Enter Student ID: ");
                        id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter New Name: ");
                        name = sc.nextLine();

                        System.out.print("Enter New Department: ");
                        dept = sc.nextLine();

                        System.out.print("Enter New Marks: ");
                        marks = Double.parseDouble(sc.nextLine());

                        manager.updateStudent(id, name, dept, marks);
                        break;

                    case 5:
                        System.out.print("Enter Student ID: ");
                        id = Integer.parseInt(sc.nextLine());

                        manager.deleteStudent(id);
                        break;

                    case 6:
                        manager.saveStudents();
                        break;

                    case 7:
                        manager.saveStudents();
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (IOException e) {
                System.out.println("File Error: " + e.getMessage());
            }
        }

        sc.close();
    }
}