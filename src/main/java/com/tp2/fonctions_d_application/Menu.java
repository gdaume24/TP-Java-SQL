package com.tp2.fonctions_d_application;

import java.sql.SQLException;
import java.util.Scanner;

import com.tp2.model.Livre;
import com.tp2.repository.GestionnaireLivre;
import com.tp2.repository.LivreNonTrouveException;

public class Menu {
	public static void afficherLeMenu() {
	    System.out.println( "1. Ajouter un nouveau livre" );
	    System.out.println( "2. Consulter la liste de tous les livres" );
	    System.out.println( "3. Rechercher un livre par son titre." );
	    System.out.println( "4. Modifier un livre existant." );
	    System.out.println( "5. Supprimer un livre" );
	    System.out.println( "6. Quitter l'application" );	
	}
	
	public static int demanderChoix(Scanner scanner) {
		String choix = scanner.nextLine();
        int choixUtilisateur = VerificateurDeSaisie.verifierChoixEntierDansIntervalle(scanner, choix, 1, 6);
        return choixUtilisateur;
	}

	public static void ajouterLivre(Scanner scanner, GestionnaireLivre gestionnaireLivre) throws Exception {
		System.out.println("Entrez le titre du livre");
		String titre = scanner.nextLine();
		
		System.out.println("Entrez l'auteur du livre");
		String auteur = scanner.nextLine();

		System.out.println("Entrez le numéro ISBN du livre");
		String ISBN = scanner.nextLine();

		int anneePublication = VerificateurDeSaisie.demanderAnneePublication(scanner, "Entrez l'année de publication du livre");

		System.out.println("Entrez le genre du livre");
		String genre = scanner.nextLine();

		Livre livre = new Livre(titre, auteur, ISBN, anneePublication, genre);
		try {
			boolean success = gestionnaireLivre.ajouterLivre(livre);	
			if (success) {
	            System.out.println("Livre ajouté avec succès !");
			}
		}
		catch(SQLException e) {
	        if (e.getErrorCode() == 2627) { // Code d'erreur pour violation de clé unique
	            System.err.println("ISBN déjà existant ! Le livre n'a pas été ajouté.");
	        } else {
		        System.err.println("Erreur SQL lors de l'ajout du livre :");
		        e.printStackTrace();	        	
	        }
	    }		
	}

	public static void consulterLaListeDeTousLesLivres(GestionnaireLivre gestionnaireLivre) {
		try {
			String livres = gestionnaireLivre.afficherTousLesLivres();
			System.out.println(livres);	
		}
	    catch (SQLException e) {
	        System.err.println("Erreur lors de la récupération des livres :");
	        e.printStackTrace();
	    }
	}

	public static void rechercherUnLivreParSonTitre(Scanner scanner, GestionnaireLivre gestionnaireLivre) throws Exception {
		System.out.println("Entrez le titre du livre que vous recherchez");
        String titre = scanner.nextLine();        
        try {
    		String livres = gestionnaireLivre.rechercherLivreParTitre(titre);
    	    if (livres.isEmpty()) {
    	        System.out.println("Aucun livre trouvé avec ce titre.");
    	        return;
    	    }
    		System.out.println("Voici les livres qui correspondent à votre recherche :");
    		System.out.println(livres);
        }
	    catch (SQLException e) {
	        e.printStackTrace();
	    }	
	}

	public static void modifierUnLivreExistant(Scanner scanner, GestionnaireLivre gestionnaireLivre) throws SQLException {		
		int id = VerificateurDeSaisie.demanderIdLivre(scanner, "Entrez l'identifiant du livre que vous souhaitez modifier");
	    try {
	        gestionnaireLivre.verifierLivreAvecIdExiste(id);
	    } catch (LivreNonTrouveException e) {
	        System.out.println(e.getMessage());
	        return; 
        }

        Livre livre = gestionnaireLivre.getLivreById(id);
        Livre nouveauLivre = demanderLaValeurARemplacer(scanner, livre);
        gestionnaireLivre.modifierLivre(id, nouveauLivre);
		System.out.println("Les propriétés du livre ont été modifiées");
	}

	public static void supprimerUnLivre(Scanner scanner, GestionnaireLivre gestionnaireLivre) throws Exception {
		int id = VerificateurDeSaisie.demanderIdLivre(scanner, "Entrez l'id du livre que vous souhaitez supprimer");
	    try {
	        gestionnaireLivre.verifierLivreAvecIdExiste(id);
	    } catch (LivreNonTrouveException e) {
	        System.out.println(e.getMessage());
	        return; 
        }
        gestionnaireLivre.supprimerLivre(id);
	}
	
	private static Livre demanderLaValeurARemplacer(Scanner scanner, Livre livre) {
		System.out.println("Quelle propriété souhaitez-vous modifier ?");
		System.out.println("1. Titre");
		System.out.println("2. Auteur");
		System.out.println("3. Numéro ISBN");
		System.out.println("4. Année de publication");
		System.out.println("5. Genre");
		System.out.println("6. Quitter");
		String choix = scanner.nextLine();
        int choixUtilisateur = VerificateurDeSaisie.verifierChoixEntierDansIntervalle(scanner, choix, 1, 6);		
        switch (choixUtilisateur) {
        case 1:
    		System.out.println("Entrez le nouveau titre");
    		String nouveauTitre = scanner.nextLine();
    		livre.setTitre(nouveauTitre);
    		break;
        case 2:
    		System.out.println("Entrez le nouvel auteur");
    		String nouvelAuteur = scanner.nextLine();
    		livre.setAuteur(nouvelAuteur);
    		break;
        case 3:
    		System.out.println("Entrez le nouveau numéro ISBN");
    		String nouveauNumeroISBN = scanner.nextLine();
    		livre.setIsbn(nouveauNumeroISBN);
    		break;
        case 4:
    		System.out.println("Entrez la nouvelle année de publication");
    		int nouvelleAnneePublication = VerificateurDeSaisie.demanderAnneePublication(scanner, "Entrez la nouvelle année de publication");
    		livre.setAnneePublication(nouvelleAnneePublication);
    		break;
        case 5:
    		System.out.println("Entrez le nouveau genre");
    		String nouveauGenre = scanner.nextLine();
    		livre.setGenre(nouveauGenre);
    		break;
        case 6:
        	return livre;
		}
        return livre;
	}
}














