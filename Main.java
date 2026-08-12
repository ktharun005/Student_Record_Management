package com.student.app;

import com.student.dao.StudentDAO;
import com.student.dao.StudentDAOImpl;
import com.student.model.Student;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        StudentDAO dao = new StudentDAOImpl();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- STUDENT MANAGEMENT SYSTEM ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Find Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice (1-6): ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear newline

            if (choice == 1) {
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Department: ");
                String dept = sc.nextLine();

                Student s = new Student(name, dept);
                if (dao.addStudent(s)) {
                    System.out.println("Student added successfully!");
                } else {
                    System.out.println("Failed to add student.");
                }

            } else if (choice == 2) {
                List<Student> list = dao.getAllStudents();
                if (list.isEmpty()) {
                    System.out.println("No records found.");
                } else {
                    for (Student s : list) {
                        System.out.println(s);
                    }
                }

            } else if (choice == 3) {
                System.out.print("Enter Student ID: ");
                int id = sc.nextInt();
                Student s = dao.getStudentById(id);
                if (s != null) {
                    System.out.println(s);
                } else {
                    System.out.println("Student not found.");
                }

            } else if (choice == 4) {
                System.out.print("Enter Student ID to Update: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Name: ");
                String name = sc.nextLine();
                System.out.print("Enter New Department: ");
                String dept = sc.nextLine();

                Student s = new Student(id, name, dept);
                if (dao.updateStudent(s)) {
                    System.out.println("Student updated successfully!");
                } else {
                    System.out.println("Failed to update student.");
                }

            } else if (choice == 5) {
                System.out.print("Enter Student ID to Delete: ");
                int id = sc.nextInt();
                if (dao.deleteStudent(id)) {
                    System.out.println("Student deleted successfully!");
                } else {
                    System.out.println("Failed to delete student.");
                }

            } else if (choice == 6) {
                System.out.println("Exiting System. Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice! Please choose between 1 and 6.");
            }
        }

        sc.close();
    }
}


