package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static StudentManager manager = new StudentManager();

    public static void main(String[] args) {
        System.out.println(
                "╔══════════════════════════════════════╗");
        System.out.println(
                "║   STUDENT RECORD MANAGEMENT SYSTEM   ║");
        System.out.println(
                "║         Console App — Java            ║");
        System.out.println(
                "╚══════════════════════════════════════╝");

        addSampleData();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = getIntInput("Enter choice: ");
            switch (choice) {
                case 1 -> addStudentMenu();
                case 2 -> manager.displayAllStudents();
                case 3 -> searchStudentMenu();
                case 4 -> updateStudentMenu();
                case 5 -> deleteStudentMenu();
                case 6 -> {
                    System.out.println("\n👋 Goodbye!");
                    running = false;
                }
                default -> System.out.println(
                        "\n⚠  Enter 1-6 only.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println(
                "\n┌─────────────────────────┐");
        System.out.println(
                "│       MAIN MENU         │");
        System.out.println(
                "├─────────────────────────┤");
        System.out.println(
                "│  1. Add Student         │");
        System.out.println(
                "│  2. View All Students   │");
        System.out.println(
                "│  3. Search by ID        │");
        System.out.println(
                "│  4. Update Student      │");
        System.out.println(
                "│  5. Delete Student      │");
        System.out.println(
                "│  6. Exit                │");
        System.out.println(
                "└─────────────────────────┘");
    }

    private static void addStudentMenu() {
        System.out.println("\n── ADD STUDENT ──");
        System.out.print("Name   : ");
        String name = scanner.nextLine().trim();
        int age = getIntInput("Age    : ");
        System.out.print("Course : ");
        String course = scanner.nextLine().trim();
        double gpa = getDoubleInput("GPA    : ");
        manager.addStudent(name, age, course, gpa);
    }

    private static void searchStudentMenu() {
        System.out.println("\n── SEARCH STUDENT ──");
        int id = getIntInput("Enter Student ID: ");
        manager.displayStudent(id);
    }

    private static void updateStudentMenu() {
        System.out.println("\n── UPDATE STUDENT ──");
        int id = getIntInput("Enter Student ID: ");
        manager.displayStudent(id);
        System.out.println("Enter new details:");
        System.out.print("New Name   : ");
        String name = scanner.nextLine().trim();
        int age = getIntInput("New Age    : ");
        System.out.print("New Course : ");
        String course = scanner.nextLine().trim();
        double gpa = getDoubleInput("New GPA    : ");
        manager.updateStudent(id, name, age, course, gpa);
    }

    private static void deleteStudentMenu() {
        System.out.println("\n── DELETE STUDENT ──");
        int id = getIntInput("Enter Student ID: ");
        manager.displayStudent(id);
        System.out.print("Confirm delete? (yes/no): ");
        String confirm = scanner.nextLine().trim();
        if (confirm.equalsIgnoreCase("yes")) {
            manager.deleteStudent(id);
        } else {
            System.out.println("Delete cancelled.");
        }
    }

    private static void addSampleData() {
        manager.addStudent("Monika R",  20,
                "IT Engineering", 8.9);
        manager.addStudent("Priya S",   21,
                "CSE",            8.5);
        manager.addStudent("Arjun K",   20,
                "ECE",            7.8);
        manager.addStudent("Divya M",   22,
                "Mechanical",     8.2);
        manager.addStudent("Karthik V", 21,
                "IT Engineering", 9.1);
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(
                        scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(
                        "⚠  Enter a valid number.");
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(
                        scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(
                        "⚠  Enter a valid decimal.");
            }
        }
    }
}