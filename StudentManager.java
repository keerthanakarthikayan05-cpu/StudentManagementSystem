
import java.io.*;
import java.util.*;

public class StudentManager {

    ArrayList<Student> students = new ArrayList<>();
    HashMap<Integer, Student> studentMap = new HashMap<>();
    HashSet<Integer> studentIds = new HashSet<>();

    // Add student using all details
    public void addStudent(int id, String name,
                           String department, double marks) {

        if (studentIds.contains(id)) {
            throw new IllegalArgumentException("Duplicate Student ID!");
        }

        Student s = new Student(id, name, department, marks);

        students.add(s);
        studentMap.put(id, s);
        studentIds.add(id);

        System.out.println("Student Added Successfully!");
    }

    // Method overloading
    public void addStudent(Student s) {
        addStudent(s.getId(), s.getName(),
                   s.getDepartment(), s.getMarks());
    }

    // View all students
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No Student Records Found!");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    // Search student
    public void searchStudent(int id) {

        Student s = studentMap.get(id);

        if (s != null) {
            System.out.println("Student Found!");
            s.display();
        } else {
            System.out.println("Student Not Found!");
        }
    }

    // Update student
    public void updateStudent(int id, String name,
                              String department, double marks) {

        Student s = studentMap.get(id);

        if (s != null) {
            s.setName(name);
            s.setDepartment(department);
            s.setMarks(marks);

            System.out.println("Student Updated Successfully!");
        } else {
            System.out.println("Student Not Found!");
        }
    }

    // Delete student
    public void deleteStudent(int id) {

        Student s = studentMap.get(id);

        if (s != null) {
            students.remove(s);
            studentMap.remove(id);
            studentIds.remove(id);

            System.out.println("Student Deleted Successfully!");
        } else {
            System.out.println("Student Not Found!");
        }
    }

    // Save student details into file
    public void saveStudents() throws IOException {

        BufferedWriter bw = new BufferedWriter(
            new FileWriter("students.txt")
        );

        for (Student s : students) {
            bw.write(s.toFileString());
            bw.newLine();
        }

        bw.close();

        System.out.println("Records Saved Successfully!");
    }

    // Load student details from file
    public void loadStudents() throws IOException {

        File file = new File("students.txt");

        if (!file.exists()) {
            return;
        }

        BufferedReader br = new BufferedReader(
            new FileReader(file)
        );

        String line;

        while ((line = br.readLine()) != null) {

            String data[] = line.split(",");

            int id = Integer.parseInt(data[0]);
            String name = data[1];
            String department = data[2];
            double marks = Double.parseDouble(data[3]);

            if (!studentIds.contains(id)) {
                Student s = new Student(id, name, department, marks);

                students.add(s);
                studentMap.put(id, s);
                studentIds.add(id);
            }
        }

        br.close();

        System.out.println("Records Loaded Successfully!");
    }
}