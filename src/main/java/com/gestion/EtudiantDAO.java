package com.gestion;


import java.util.List;

public interface EtudiantDAO {
    void ajouter(Etudiant etudiant) throws Exception;
    Etudiant trouverParId(Long id) throws Exception;
    List<Etudiant> trouverTous() throws Exception;
    void modifier(Etudiant etudiant) throws Exception;
    void supprimer(Long id) throws Exception;
    List<Etudiant> genererListeNoire(double seuilTaux) throws Exception;
}