
import java.time.LocalDate;
import java.time.LocalDateTime;
class HistoriqueNote {
    private LocalDateTime Modification;
    private double valeur;
    private String motif;

    public HistoriqueNote(LocalDateTime Modification, double valeur, String motif) {
        this.Modification = Modification;
        this.valeur = valeur;
        this.motif = motif;
    }

}
