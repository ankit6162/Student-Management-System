import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class Main {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static final String FILE_NAME = "students.txt";

    // ---------- LOAD DATA ----------
    static void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                int roll = Integer.parseInt(data[0]);
                String name = data[1];
                String branch = data[2];
                int semester = Integer.parseInt(data[3]);

                students.add(new Student(roll, name, branch, semester));
            }
        } catch (IOException e) {
            System.out.println("Error loading data from file.");
        }
    }

    // ---------- SAVE DATA ----------
    static void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving data to file.");
        }
    }

    // ---------- MAIN ----------
    public static void main(String[] args) {
        loadFromFile();
        int choice;

        do {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Update Student");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> searchStudent();
                case 4 -> deleteStudent();
                case 5 -> updateStudent();
                case 0 -> {
                    saveToFile();
                    System.out.println("Exiting...");
                }
                default -> System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    // ---------- ADD ----------
    static void addStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();

        if (rollExists(roll)) {
            System.out.println("Student with this roll number already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Branch: ");
        String branch = sc.nextLine();

        System.out.print("Enter Semester: ");
        while (!sc.hasNextInt()) {
            System.out.print("Please enter semester as a number: ");
            sc.next();
        }
        int semester = sc.nextInt();

        students.add(new Student(roll, name, branch, semester));
        saveToFile();
        System.out.println("Student added successfully!");
    }

    // ---------- VIEW ----------
    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("\n--- Student List ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    // ---------- SEARCH ----------
    static void searchStudent() {
        System.out.print("Enter Roll No to search: ");
        int roll = sc.nextInt();

        for (Student s : students) {
            if (s.getRoll() == roll) {
                System.out.println("Student Found:");
                System.out.println(s);
                return;
            }
        }
        System.out.println("Student not found!");
    }

    // ---------- DELETE ----------
    static void deleteStudent() {
        System.out.print("Enter Roll No to delete: ");
        int roll = sc.nextInt();

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getRoll() == roll) {
                students.remove(i);
                saveToFile();
                System.out.println("Student deleted successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    // ---------- UPDATE (DAY-4) ----------
    static void updateStudent() {
        System.out.print("Enter Roll No to update: ");
        int roll = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {
            if (s.getRoll() == roll) {

                System.out.print("Enter new Name (leave blank to keep same): ");
                String name = sc.nextLine();
                if (!name.isEmpty()) {
                    s.setName(name);
                }

                System.out.print("Enter new Branch (leave blank to keep same): ");
                String branch = sc.nextLine();
                if (!branch.isEmpty()) {
                    s.setBranch(branch);
                }

                System.out.print("Enter new Semester (-1 to keep same): ");
                int sem = sc.nextInt();
                if (sem != -1) {
                    s.setSemester(sem);
                }

                saveToFile();
                System.out.println("Student updated successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // ---------- DUPLICATE CHECK ----------
    static boolean rollExists(int roll) {
        for (Student s : students) {
            if (s.getRoll() == roll) {
                return true;
            }
        }
        return false;
    }
}
