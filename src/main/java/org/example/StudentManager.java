package org.example;

import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();
    private int nextId = 1;

    // CREATE
    public void addStudent(String name, int age,
                           String course, double gpa) {
        Student student = new Student(
                nextId++, name, age, course, gpa);
        students.add(student);
        System.out.println(
                "\n✅ Student added! ID: " + student.getId());
    }

    // READ ALL
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("\n⚠  No students found.");
            return;
        }
        printHeader();
        for (Student s : students) {
            System.out.println(s);
        }
        printFooter();
        System.out.println("Total: " + students.size()
                + " students");
    }

    // READ ONE
    public void displayStudent(int id) {
        Student s = findById(id);
        if (s == null) {
            System.out.println(
                    "\n❌ Student ID " + id + " not found.");
            return;
        }
        printHeader();
        System.out.println(s);
        printFooter();
    }

    // UPDATE
    public void updateStudent(int id, String name,
                              int age, String course, double gpa) {
        Student s = findById(id);
        if (s == null) {
            System.out.println(
                    "\n❌ Student ID " + id + " not found.");
            return;
        }
        s.setName(name);
        s.setAge(age);
        s.setCourse(course);
        s.setGpa(gpa);
        System.out.println(
                "\n✅ Student ID " + id + " updated!");
    }

    // DELETE
    public void deleteStudent(int id) {
        Student s = findById(id);
        if (s == null) {
            System.out.println(
                    "\n❌ Student ID " + id + " not found.");
            return;
        }
        students.remove(s);
        System.out.println(
                "\n✅ Student ID " + id + " deleted!");
    }

    public Student findById(int id) {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    private void printHeader() {
        System.out.println(
                "\n+------+----------------------+" +
                        "------+-----------------+-------+");
        System.out.printf(
                "| %-4s | %-20s | %-4s | %-15s | %-5s |%n",
                "ID", "Name", "Age", "Course", "GPA");
        System.out.println(
                "+------+----------------------+" +
                        "------+-----------------+-------+");
    }

    private void printFooter() {
        System.out.println(
                "+------+----------------------+" +
                        "------+-----------------+-------+");
    }
}