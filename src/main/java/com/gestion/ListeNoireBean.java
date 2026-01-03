package com.gestion;

import java.io.Serializable;
import java.util.List;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named("listeNoireBean")
@RequestScoped
public class ListeNoireBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private List<Etudiant> listeNoire;
    private final double seuilTaux = 50.0;

    private EtudiantDAO etudiantDAO = new EtudiantDAOImpl();

    @PostConstruct
    public void init() {
        try {
            listeNoire = etudiantDAO.genererListeNoire(seuilTaux);
            System.out.println("✅ Liste noire générée : " + listeNoire.size());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Etudiant> getListeNoire() {
        return listeNoire;
    }

    public double getSeuilTaux() {
        return seuilTaux;
    }
}
