import Model.*;
import Service.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TestClass {
    public static void main(String[] args) {
        String datestring = "29-11-2005";
        DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate ld = LocalDate.parse(datestring,FORMATTER);
        System.out.println(ld);
    }
}
