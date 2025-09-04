
import java.time.LocalDateTime;

class Exam {
    private int id;
    private String titre;
    private Course cours;
    private LocalDateTime dateHeure;
    private int coefficient;

    public Exam(int id, String titre, Course cours, LocalDateTime dateHeure, int coefficient) {
        this.id = id;
        this.titre = titre;
        this.cours = cours;
        this.dateHeure = dateHeure;
        this.coefficient = coefficient;
    }

    public int getCoefficient() { return coefficient; }
    public Course getCours() { return cours; }
    public int getId() { return id; }
}