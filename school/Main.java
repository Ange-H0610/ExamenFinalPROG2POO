

import school.*;
import java.time.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
      
        Teacher prof = new Teacher(
            1, "Rakoto", "Njaka",
            LocalDate.of(2001,7,10),
            "r.njaka@mail.com","1111111","Java"
        );

        Course prog = new Course(1, "PROG1", 5, prof);

        Exam exam = new Exam(1, "Examen PROG1 - partiel", prog, LocalDateTime.of(2025,8,10,9,0), 2);
       
        Tuteur tut = new Tuteur(
            1, "Herimanana", "Omega",
            LocalDate.of(1950,1,1),"ho@mail.com","00000000","pere"
        );

        Student etu = new Student(
            1, "Rakoto", "Michael",
            LocalDate.of(2000,1,1),"michael@mail.com","22222222","G1", tut
        );

        Note note = new Note(etu, exam, 10); 

        System.out.println("Étudiant : " + etu);
       
     
    }
}
