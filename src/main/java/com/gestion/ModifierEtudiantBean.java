package com.gestion;

import java.io.Serializable;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;

@Named("modifierEtudiantBean")
@RequestScoped
public class ModifierEtudiantBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private Etudiant etudiant = new Etudiant(); // Étudiant à modifier

    private EtudiantDAO etudiantDAO = new EtudiantDAOImpl();

    // Méthode pour charger un étudiant existant par ID (facultatif si déjà chargé)
    public void chargerEtudiant(Long id) {
        try {
            Etudiant e = etudiantDAO.trouverParId(id);
            if (e != null) {
                this.etudiant = e;
            } else {
                FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_WARN,
                        "Aucun étudiant trouvé",
                        "ID : " + id));
            }
        } catch (Exception ex) {
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Erreur", ex.getMessage()));
        }
    }

    // Méthode pour sauvegarder les modifications
    public void modifier() {
        try {
            etudiantDAO.modifier(etudiant);
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO,
                    "Succès",
                    "Les informations de l'étudiant ont été modifiées."));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Erreur", e.getMessage()));
        }
    }

    // Getters & Setters
    public Etudiant getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }
}
