package Model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Student{
    private int ID;
    private String studentID;
    private String name;
    private LocalDate birthDate;
    private String major;

    public Student(int ID, String studentID, String name, LocalDate birthDate, String major){
        this.ID = ID;
        this.studentID = studentID;
        this.name = name;
        this.birthDate = birthDate;
        this.major = major;
    }
    // Getters (used? 1 : 0)
    public String getName() { return name; }
    public int getID() { return ID; }
    public String getStudentID() { return studentID; }
    public LocalDate getBirthDate(){ return birthDate; }
    public String getMajor(){ return major; }

    public String toCSV(){
        return ID + ","
                + name + ","
                + studentID + ","
                + birthDate.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")) + ","
                + major;
    }
    @Override
    public String toString(){
        return String.format("[%d] %s, %s (%s) - %s",
                ID, studentID, name, birthDate.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")), major);
    }
}