package Service;

import Model.*;
import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    private List<Student> allStudents;
    private List<Student> rawStudents;
    private FileManager fileManager;
    public final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private final String STUDENT_FILE = "Students.csv";

    public StudentManager() {
        this.allStudents = new ArrayList<>();
        this.rawStudents = new ArrayList<>();
        this.fileManager = new FileManager();
        loadData();
    }
    // CRUD Operations
    public void loadData() {
        this.rawStudents = fileManager.readStudents(STUDENT_FILE);
        this.allStudents.clear();

        this.allStudents.addAll(rawStudents);
    }
    public void showStudents() {
        for (Student student : allStudents) {
            System.out.println(student.toString());
        }
    }
    public List<Student> getAllStudents() {
        return allStudents;
    }
    public void createStudent(String studentID, String name, String birthDate, String major) throws Exception {
            LocalDate bd = LocalDate.parse(birthDate, FORMATTER);

            int newID = rawStudents.stream().mapToInt(Student::getID).max().orElse(0) + 1;
            Student newStudent = new Student(newID,studentID, name, bd, major);
            rawStudents.add(newStudent);
            fileManager.appendStudents(STUDENT_FILE, newStudent);
            loadData();
            System.out.println("Student created.");
    }
    public void updateStudent(int originalID, String studentID, String name, String birthDate, String major) throws Exception {
        LocalDate bd = LocalDate.parse(birthDate,FORMATTER);

        Student studentToUpdate = rawStudents.stream()
                .filter(e -> e.getID() == originalID)
                .findFirst().orElse(null);
        if (studentToUpdate != null) {
            rawStudents.remove(studentToUpdate);
            Student updated = new Student(originalID, studentID, name, bd, major);

            rawStudents.add(updated);
            fileManager.saveStudents(STUDENT_FILE, rawStudents);
            loadData();
        }
    }
    public void deleteStudent(Student student) {
        boolean removed = rawStudents.removeIf(e -> e.getID() == student.getID());
        if (removed) {
            fileManager.saveStudents(STUDENT_FILE, rawStudents);
            loadData();
        }
    }
    public void triggerBackup() throws Exception {
        fileManager.backupFiles();
    }
    public void triggerRestore() throws Exception {
        fileManager.restoreFiles();
        loadData();
    }
}