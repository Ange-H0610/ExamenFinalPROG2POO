package school;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
class Note {
    private Student etudiant;
    private Exam exam;
    private double valeurInitiale;
    private List<HistoriqueNote> historique = new ArrayList<>();

    public Note(Student etudiant, Exam exam, double valeurInitiale) {
        this.etudiant = etudiant;
        this.exam = exam;
        this.valeurInitiale = valeurInitiale;
    }

    public void addHistorique(HistoriqueNote h) {
        historique.add(h);
    }

    public double getValeurAInstant(Instant t) {
        double val = valeurInitiale;
        for (HistoriqueNote h : historique) {
            if (h.getDateModification().atZone(ZoneId.systemDefault()).toInstant().isBefore(t)) {
                val = h.getValeur();
            }
        }
     return val;
    }

    public Student getEtudiant() { return etudiant; }
    public Exam getExam() { return exam; }
}
