package com.gestion;

import java.io.Serializable;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;

@Named("rechercheEtudiantBean")
@RequestScoped
public class RechercheEtudiantBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private Etudiant etudiant;

    private EtudiantDAO etudiantDAO = new EtudiantDAOImpl();

    public void rechercher() {
        try {
            etudiant = etudiantDAO.trouverParId(id);

            if (etudiant == null) {
                FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_WARN,
                        "Aucun étudiant trouvé", 
                        "Aucun étudiant avec l'id = " + id));
            }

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

    public Etudiant getEtudiant() {
        return etudiant;
    }
}
