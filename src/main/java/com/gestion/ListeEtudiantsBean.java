package com.gestion;

import java.io.Serializable;
import java.util.List;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named("listeEtudiantsBean")
@RequestScoped
public class ListeEtudiantsBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private List<Etudiant> etudiants;
    private EtudiantDAO etudiantDAO;

    @PostConstruct
    public void init() {
        etudiantDAO = new EtudiantDAOImpl();
        try {
            etudiants = etudiantDAO.trouverTous();
            System.out.println("✅ Étudiants chargés : " + etudiants.size());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Etudiant> getEtudiants() {
        return etudiants;
    }
}
