package school.model;

import java.time.*;
import java.util.*;

class Student {
    private int id;
    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    private String email;
    private String telephone;
    private String groupe;
    private String tuteur;

    public Student(int id, String nom, String prenom, LocalDate dateNaissance,
                   String email, String telephone, String groupe, Tuteur tuteur) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.email = email;
        this.telephone = telephone;
        this.groupe = groupe;
        this.tuteur = tuteur;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getGroupe() { return groupe; }

    @Override
    public String toString() {
        return prenom + " " + nom + " (" + groupe + ")";
    }
}
