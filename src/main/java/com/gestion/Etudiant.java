package com.gestion;
import java.io.Serializable;

public class Etudiant implements Serializable {
    private Long id;
    private String nom;
    private String prenom;
    private String cne;
    private String niveau;
    private int heuresAbsence;
    private int heuresCours; // Total heures de cours pour calculer le taux
    
    // Constructeur par défaut
    public Etudiant() {
    }
    
    // Constructeur avec paramètres
    public Etudiant(String nom, String prenom, String cne, String niveau, 
                    int heuresAbsence, int heuresCours) {
        this.nom = nom;
        this.prenom = prenom;
        this.cne = cne;
        this.niveau = niveau;
        this.heuresAbsence = heuresAbsence;
        this.heuresCours = heuresCours;
    }
    
    // Méthode pour calculer le taux d'absence
    public double getTauxAbsence() {
        if (heuresCours == 0) return 0;
        return (heuresAbsence * 100.0) / heuresCours;
    }
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public String getPrenom() {
        return prenom;
    }
    
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    
    public String getCne() {
        return cne;
    }
    
    public void setCne(String cne) {
        this.cne = cne;
    }
    
    public String getNiveau() {
        return niveau;
    }
    
    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }
    
    public int getHeuresAbsence() {
        return heuresAbsence;
    }
    
    public void setHeuresAbsence(int heuresAbsence) {
        this.heuresAbsence = heuresAbsence;
    }
    
    public int getHeuresCours() {
        return heuresCours;
    }
    
    public void setHeuresCours(int heuresCours) {
        this.heuresCours = heuresCours;
    }
}
