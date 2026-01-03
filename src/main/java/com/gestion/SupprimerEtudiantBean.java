package com.gestion;

import java.io.Serializable;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;

@Named("supprimerEtudiantBean")
@RequestScoped
public class SupprimerEtudiantBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id; // ID de l'étudiant à supprimer

    private EtudiantDAO etudiantDAO = new EtudiantDAOImpl();

    public void supprimer() {
        try {
            etudiantDAO.supprimer(id);
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO,
                    "Succès", "L'étudiant avec l'ID " + id + " a été supprimé."));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Erreur", e.getMessage()));
        }
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
