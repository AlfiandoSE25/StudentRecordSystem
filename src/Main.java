import Service.*;
import Model.*;

import java.util.Scanner;

public class Main {
    public static Scanner sc;
    public static StudentManager sm;

    public static void main(String[] args){
        sc = new Scanner(System.in);
        sm = new StudentManager();

        System.out.println("Student Record System");

        boolean isRunning = true;
        while(isRunning){
            printMenu();
            System.out.print("Choose: ");
            String choice = sc.nextLine();
            try{
                switch (choice){
                    case "1": addStudent(); break;
                    case "2": viewStudent(); break;
                    case "3": searchStudent(); break;
                    case "4": updateStudent(); break;
                    case "5": deleteStudent(); break;
                    case "6": backup(); break;
                    case "7": restore(); break;
                    case "8":
                        isRunning = false;
                        System.out.println("Process finished.");
                        break;
                    default:
                        System.out.println("Invalid input.");
                }
            } catch (Exception e){
                System.out.println("Error : " + e.getMessage());
            }
        }
    }
    public static void printMenu(){
        System.out.print("""
                \n--- Menu ---
                1. Add student
                2. View students
                3. Search student
                4. Update student
                5. Delete student
                6. Backup
                7. Restore
                8. Exit
                
                """);
    }
    public static void addStudent(){
        try {
            System.out.print("Matrix number: ");
            String ID = sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Birth date (dd-mm-yyyy): ");
            String birthDate = sc.nextLine();
            System.out.print("Major: ");
            String major = sc.nextLine();

            sm.createStudent(ID,name,birthDate,major);
        } catch (Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }
    public static void viewStudent() {
        System.out.println("[ID] Name, Matrix (BirthDate) - Major");
        sm.showStudents();
    }
    public static void searchStudent() {
        try {
            System.out.print("Enter student matrix number: ");
            String matrix = sc.nextLine().trim();
            Student target = sm.getAllStudents().stream()
                    .filter(e -> e.getStudentID().equals(matrix))
                    .findFirst().orElse(null);
            if (target != null) {
                System.out.println("Found.");
                System.out.println(target.toString());
            } else {
                System.out.println("Student not found.");
            }
        } catch (Exception e) {
            System.out.println("Invalid matrix input.");
        }
    }
    public static void updateStudent() {
        try {
            System.out.print("Enter ID to update: ");
            int id = Integer.parseInt(sc.nextLine().trim());
            Student target = sm.getAllStudents().stream()
                    .filter(e -> e.getID() == id)
                    .findFirst().orElse(null);
            if (target != null) {
                System.out.println("Student found: " + target.getName());

                System.out.print("Student ID: ");
                String newMatrix = sc.nextLine();
                System.out.print("Name: ");
                String newName = sc.nextLine();
                System.out.print("Birth date (dd-mm-yyyy): ");
                String newBirthDate = sc.nextLine();
                System.out.print("Major: ");
                String newMajor = sc.nextLine();

                sm.updateStudent(id, newMatrix, newName, newBirthDate, newMajor);
            } else {
                System.out.println("Target ID not found.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    public static void deleteStudent() {
        try {
            System.out.print("Enter ID to delete: ");
            int id = Integer.parseInt(sc.nextLine().trim());
            Student target = sm.getAllStudents().stream()
                    .filter(e -> e.getID() == id)
                    .findFirst().orElse(null);
            if (target != null) {
                sm.deleteStudent(target);
                System.out.println("Student deleted.");
            } else {
                System.out.println("Target ID not found.");
            }
        } catch (Exception e) {
            System.out.println("Invalid ID.");
        }
    }
    public static void backup(){
        try {
            sm.triggerBackup();
            System.out.println("Backup successful.");
        } catch (Exception e) {
            System.out.println("Backup Failed:" + e.getMessage());
        }
    }
    public static void restore(){
        try {
            sm.triggerRestore();
            System.out.println("Restored successfully.");
        } catch (Exception e) {
            System.out.println("Restore Failed:" + e.getMessage());
        }
    }
}