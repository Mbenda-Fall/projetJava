package sn.mbenda.app;

import sn.ndiayekhadija.l2gl.app.model.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("TD2 OK - Java fonctionne");

        // === Etudiants ===
        Etudiant e1 = new Etudiant("2026-001", "Awa");
        Etudiant e2 = new Etudiant("2026-002");

        e1.afficher();
        e2.afficher();

        // === Modules ===
        Module m1 = new Module("JAVA", "Programmation Java", 2.0);
        Module m2 = new Module("UML", "Modelisation UML");

        System.out.println(m1);
        System.out.println(m2);

        // === Notes ===
        Note n1 = new Note(e1, m1, 17.5);
        System.out.println(n1);
        System.out.println("Points = " + n1.points());

        // === Test invalide ===
        try {
            new Note(e2, m2, 25);
        } catch (IllegalArgumentException ex) {
            System.out.println("Erreur attendue : " + ex.getMessage());
        }

        // === Bilan final ===
        System.out.println(
            "BILAN TD2: Etudiants créés: " 
            + Etudiant.getCompteur() +
            " Dernière note: " + n1.getValeur() +
            "/20 Points (coeff): " + n1.points()
        );
    }
}