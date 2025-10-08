package com.tp2.fonctions_d_application;

import java.util.Scanner;

public class VerificateurDeSaisie {

    public static int demanderEntier(Scanner scanner, String message) {
        int valeur;
        while (true) {
            System.out.println(message);
            String entree = scanner.nextLine();
            try {
                valeur = Integer.parseInt(entree);
                return valeur;
            } catch (NumberFormatException e) {
                System.out.println("Erreur : vous devez entrer un nombre entier valide !");
            }
        }
    }

    public static int verifierChoixEntierDansIntervalle(Scanner scanner, String saisie, int min, int max) {
        int choix;
        while (true) {
            try {
                choix = Integer.parseInt(saisie);
                if (choix >= min && choix <= max) {
                    return choix;
                } else {
                    System.out.println("Erreur : entrez un nombre entre " + min + " et " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erreur : saisie invalide, entrez un nombre !");
            }
            saisie = scanner.nextLine();
        }
    }

    public static int demanderAnneePublication(Scanner scanner, String message) {
        return demanderEntier(scanner, message);
    }

    public static int demanderIdLivre(Scanner scanner, String message) {
        return demanderEntier(scanner, message);
    }
   
}










