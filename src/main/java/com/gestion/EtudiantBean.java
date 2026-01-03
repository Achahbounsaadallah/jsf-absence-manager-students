package com.gestion;




import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@RequestScoped
public class EtudiantBean implements Serializable {
    
    private Etudiant etudiant = new Etudiant();
    private EtudiantDAO etudiantDAO = new EtudiantDAOImpl();
    
    // Méthode appelée lors de la soumission du formulaire
    public String ajouterEtudiant() {
        try {
            etudiantDAO.ajouter(etudiant);
            
            // Message de succès
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_INFO, 
                    "Succès", 
                    "Étudiant ajouté avec succès"));
            
            // Réinitialiser le formulaire
            etudiant = new Etudiant();
            
            return "listeEtudiants?faces-redirect=true"; // Redirection
            
        } catch (Exception e) {
            // Message d'erreur
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_ERROR, 
                    "Erreur", 
                    "Erreur lors de l'ajout: " + e.getMessage()));
            
            return null; // Reste sur la même page
        }
    }
    
    
    // Getters et Setters
    public Etudiant getEtudiant() {
        return etudiant;
    }
    
    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }
}