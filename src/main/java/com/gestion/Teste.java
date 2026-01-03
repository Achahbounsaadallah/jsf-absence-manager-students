package com.gestion;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class Teste {

	public static void main(String[] args) throws SQLException {
		EtudiantDAO etudiantDAO = new EtudiantDAOImpl();

        try {
            // Récupération de la liste
            List<Etudiant> etudiants = etudiantDAO.trouverTous();

            // Vérification
            if (etudiants == null || etudiants.isEmpty()) {
                System.out.println("⚠️ Aucun étudiant trouvé dans la base.");
            } else {
                System.out.println("✅ Nombre d'étudiants récupérés : " + etudiants.size());
                System.out.println("====================================");

                for (Etudiant e : etudiants) {
                    System.out.println(
                        "ID: " + e.getId() +
                        " | Nom: " + e.getNom() +
                        " | Prénom: " + e.getPrenom() +
                        " | CNE: " + e.getCne() +
                        " | Niveau: " + e.getNiveau()
                    );
                }
            }

        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la récupération des étudiants");
            e.printStackTrace();
        }

	}

}
