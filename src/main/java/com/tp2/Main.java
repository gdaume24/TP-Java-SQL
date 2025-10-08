package com.tp2;

import java.util.Scanner;

import com.tp2.bdd.ConnexionDB;
import com.tp2.fonctions_d_application.Menu;
import com.tp2.repository.GestionnaireLivre;

public class Main 
{
    public static void main( String[] args ) throws Exception
    {
    	ConnexionDB.getConnection();
		GestionnaireLivre gestionnaireLivre = new GestionnaireLivre();
		Menu.afficherLeMenu();
        Scanner scanner = new Scanner(System.in);
        int choix = Menu.demanderChoix(scanner);
        while (choix != 6) {
            switch (choix) {
	        case 1:
	        		Menu.ajouterLivre(scanner, gestionnaireLivre);
	        		break;
	        case 2:
	        		Menu.consulterLaListeDeTousLesLivres(gestionnaireLivre);
	        		break;
	        case 3:
	        		Menu.rechercherUnLivreParSonTitre(scanner, gestionnaireLivre);
	        		break;
	        case 4:
	        		Menu.modifierUnLivreExistant(scanner, gestionnaireLivre);
	        		break;
	        case 5:
	        		Menu.supprimerUnLivre(scanner, gestionnaireLivre);
	        		break;
	        case 6:
	        		return;	
            }  
			Menu.afficherLeMenu();
            choix = Menu.demanderChoix(scanner);
        }
    }
}
