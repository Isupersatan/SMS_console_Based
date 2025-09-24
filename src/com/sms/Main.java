package com.sms;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO dao = new StudentDAO();

    public static void main(String[] args) {
        System.out.println("=== Student Management System (Console) ===");
        while (true) {
            printMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1: addStudent(); break;
                case 2: updateStudent(); break;
                case 3: deleteStudent(); break;
                case 4: viewStudentById(); break;
                case 5: viewAllStudents(); break;
                case 6: searchStudents(); break;
                case 7: exportToCSV(); break;
                case 0:
                    System.out.println("Exiting. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n1. Add Student");
        System.out.println("2. Update Student");
        System.out.println("3. Delete Student");
        System.out.println("4. View Student by ID");
        System.out.println("5. View All Students");
        System.out.println("6. Search Students");
        System.out.println("7. Export to CSV");
        System.out.println("0. Exit");
    }

    private static void addStudent() {
        System.out.println("\n-- Add Student --");
        String roll = readString("Roll No: ");
        String first = readString("First Name: ");
        String last = readString("Last Name: ");
        String dobStr = readString("DOB (yyyy-mm-dd): ");
        LocalDate dob = dobStr.isEmpty() ? null : LocalDate.parse(dobStr);
        String gender = readString("Gender: ");
        String email = readString("Email: ");
        String mobile = readString("Mobile: ");
        String address = readString("Address: ");

        Student s = new Student(roll, first, last, dob, gender, email, mobile, address);
        boolean ok = dao.addStudent(s);
        System.out.println(ok ? "Added successfully." : "Failed to add.");
    }

    private static void updateStudent() {
        int id = readInt("Enter ID to update: ");
        Student existing = dao.getStudentById(id);
        if (existing == null) {
            System.out.println("No student found with ID " + id);
            return;
        }
        String roll = readStringOpt("Roll (" + existing.getRollNo() + "): ");
        String first = readStringOpt("First Name (" + existing.getFirstName() + "): ");
        String last = readStringOpt("Last Name (" + existing.getLastName() + "): ");
        String dobStr = readStringOpt("DOB (" + (existing.getDob() == null ? "-" : existing.getDob()) + "): ");
        String gender = readStringOpt("Gender (" + existing.getGender() + "): ");
        String email = readStringOpt("Email (" + existing.getEmail() + "): ");
        String mobile = readStringOpt("Mobile (" + existing.getMobile() + "): ");
        String address = readStringOpt("Address (" + existing.getAddress() + "): ");

        if (!roll.isEmpty()) existing.setRollNo(roll);
        if (!first.isEmpty()) existing.setFirstName(first);
        if (!last.isEmpty()) existing.setLastName(last);
        if (!dobStr.isEmpty()) existing.setDob(LocalDate.parse(dobStr));
        if (!gender.isEmpty()) existing.setGender(gender);
        if (!email.isEmpty()) existing.setEmail(email);
        if (!mobile.isEmpty()) existing.setMobile(mobile);
        if (!address.isEmpty()) existing.setAddress(address);

        boolean ok = dao.updateStudent(existing);
        System.out.println(ok ? "Updated successfully." : "Update failed.");
    }

    private static void deleteStudent() {
        int id = readInt("Enter ID to delete: ");
        boolean ok = dao.deleteStudent(id);
        System.out.println(ok ? "Deleted successfully." : "Delete failed.");
    }

    private static void viewStudentById() {
        int id = readInt("Enter ID: ");
        Student s = dao.getStudentById(id);
        if (s == null) System.out.println("No student found.");
        else System.out.println(s);
    }

    private static void viewAllStudents() {
        List<Student> list = dao.getAllStudents();
        if (list.isEmpty()) System.out.println("No students in DB.");
        else list.forEach(System.out::println);
    }

    private static void searchStudents() {
        String keyword = readString("Enter name or roll to search: ");
        List<Student> list = dao.searchStudentsByNameOrRoll(keyword);
        if (list.isEmpty()) System.out.println("No students found.");
        else list.forEach(System.out::println);
    }

    private static void exportToCSV() {
        boolean ok = dao.exportToCSV("students_export.csv");
        System.out.println(ok ? "Exported to students_export.csv" : "Export failed.");
    }

    // helpers
    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    private static String readStringOpt(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, try again.");
            }
        }
    }
}
