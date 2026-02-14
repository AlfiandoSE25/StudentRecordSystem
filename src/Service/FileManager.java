package Service;

import Model.*;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.*;

public class FileManager {
    public final String BACKUP_FILE = "Backup.csv";
    public final String STUDENT_FILE = "Students.csv";
    public final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public List<Student> readStudents(String filename) {
        List<Student> students = new ArrayList<>();
        File file = new File(filename);
        if (!file.exists()) { return students; }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while((line = br.readLine()) != null) {
                if (line.trim().isEmpty() || line.startsWith("ID")) { continue; }

                String[] parts = line.split(",");
                if (parts.length >= 5) {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    String studentID = parts[2].trim();
                    LocalDate birthDate = LocalDate.parse(parts[3].trim(), FORMATTER);
                    String major = parts[4].trim();

                    students.add(new Student(id, studentID, name, birthDate, major));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading File: " + e.getMessage());
        }
        return students;
    }
    public void appendStudents(String fileName, Student student) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName, true))) {
            bw.write(student.toCSV());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error append file: " + e.getMessage());
        }
    }
    public void saveStudents(String fileName, List<Student> students) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            for (Student student : students){
                bw.write(student.toCSV());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error save file: " + e.getMessage());
        }
    }
    public void backupFiles() throws IOException {
        if (new File(STUDENT_FILE).exists()) {
            Files.copy(Paths.get(STUDENT_FILE),
                    Paths.get(BACKUP_FILE),
                    StandardCopyOption.REPLACE_EXISTING);
        }
    }
    public void restoreFiles() throws IOException {
        if (new File(BACKUP_FILE).exists()) {
            Files.copy(Paths.get(BACKUP_FILE),
                    Paths.get(STUDENT_FILE),
                    StandardCopyOption.REPLACE_EXISTING);
        }
    }
}