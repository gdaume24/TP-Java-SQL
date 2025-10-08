package com.tp2.repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.tp2.bdd.ConnexionDB;
import com.tp2.model.Livre;

public class GestionnaireLivre {
	private ArrayList<Livre> livres = new ArrayList<>();
	
	public GestionnaireLivre() {}
	
	public boolean ajouterLivre(Livre livre) throws SQLException {
	    String sql = "INSERT INTO Livres (titre, auteur, isbn, annee_publication, genre) VALUES (?, ?, ?, ?, ?)";
	    try (PreparedStatement pstmt = ConnexionDB.getConnection().prepareStatement(sql)) {
	        pstmt.setString(1, livre.getTitre());
	        pstmt.setString(2, livre.getAuteur());
	        pstmt.setString(3, livre.getIsbn());
	        pstmt.setInt(4, livre.getAnneePublication());
	        pstmt.setString(5, livre.getGenre());

	        return pstmt.executeUpdate() > 0;
	    }
	}

	public String afficherTousLesLivres() throws SQLException {			
	    String sql = "SELECT * FROM Livres";
	    
	    try (PreparedStatement pstmt = ConnexionDB.getConnection().prepareStatement(sql);
	        ResultSet rs = pstmt.executeQuery()) {
			livres.clear();
	        while(rs.next()) {
	        	int id = rs.getInt("id");
	        	String isbn = rs.getString("isbn");
	        	String titre = rs.getString("titre");
	        	String auteur = rs.getString("auteur");
	        	int anneePublication = rs.getInt("annee_publication");
	        	String genre = rs.getString("genre");
	        	
		        livres.add(new Livre(id, titre, auteur, isbn, anneePublication, genre));
        	}
	    }

	    if (livres.isEmpty()) {
	        return "Aucun livre trouvé dans la base de données.";
	    }
	    StringBuilder sb = new StringBuilder();
	    for (Livre livre : livres) {
	        sb.append(livre.toString()).append("\n\n");
	    }
	    return sb.toString();
	}
	
	public String rechercherLivreParTitre(String titre) throws SQLException {
		
		String sql = "SELECT * FROM Livres WHERE titre LIKE ?";
		
	    try (PreparedStatement pstmt = ConnexionDB.getConnection().prepareStatement(sql)) {
    		pstmt.setString(1, "%" + titre + "%");
	        ResultSet rs = pstmt.executeQuery();
			livres.clear();
	        while(rs.next()) {
	        	int id = rs.getInt("id");
	        	String isbn = rs.getString("isbn");
	        	String titreRetrieved = rs.getString("titre");
	        	String auteur = rs.getString("auteur");
	        	int anneePublication = rs.getInt("annee_publication");
	        	String genre = rs.getString("genre");
	        	
		        livres.add(new Livre(id, titreRetrieved, auteur, isbn, anneePublication, genre)); 
        	}
	        rs.close();
	    }

	    StringBuilder sb = new StringBuilder();
	    for (Livre livre : livres) {
	        sb.append(livre.toString()).append("\n\n");
	    }
	    return sb.toString();
    }
	
	public void modifierLivre(int id, Livre nouveauLivre) {
		
		String sql = "UPDATE Livres SET titre=?, auteur=?, isbn=?, annee_publication=?, genre=? WHERE id=?";
		try (PreparedStatement pstmt = ConnexionDB.getConnection().prepareStatement(sql)) {
	        pstmt.setString(1, nouveauLivre.getTitre());
	        pstmt.setString(2, nouveauLivre.getAuteur());
	        pstmt.setString(3, nouveauLivre.getIsbn());
	        pstmt.setInt(4, nouveauLivre.getAnneePublication());
	        pstmt.setString(5, nouveauLivre.getGenre());
	        pstmt.setInt(6, id);
		    int ligne = pstmt.executeUpdate();
		    if (ligne > 0) {
				System.out.println("Le livre a bien été modifié.");
		    }
		}
		catch (SQLException e) {
		    System.err.println("Erreur lors de la modification du livre :");
		    e.printStackTrace();
		}
	}
	
	public void supprimerLivre(int id) throws SQLException {			
		String sql = "DELETE FROM Livres WHERE id=?";
		try (PreparedStatement pstmt = ConnexionDB.getConnection().prepareStatement(sql)) {
	        pstmt.setInt(1, id);
		    int ligne = pstmt.executeUpdate();
		    if (ligne > 0) {
				System.out.println("Le livre a bien été supprimé.");
		    }
		}
		catch (SQLException e) {
		    System.err.println("Erreur lors de la suppression du livre :");
		    e.printStackTrace();
		}
	}
	
    public void verifierLivreAvecIdExiste(int id) throws SQLException, LivreNonTrouveException {
    	String checkSql = "SELECT * FROM Livres WHERE id = ?";
		try (PreparedStatement checkStmt = ConnexionDB.getConnection().prepareStatement(checkSql)) {

		    checkStmt.setInt(1, id);
		    ResultSet rs = checkStmt.executeQuery();

		    if (!rs.next()) {
	            throw new LivreNonTrouveException("Aucun livre trouvé avec cet ID : " + id);
		    }
		}
    }
    
    public Livre getLivreById(int id) {
    	Livre livre = null;
       	String sql = "SELECT * FROM Livres WHERE id = ?";
		try (PreparedStatement pstmt = ConnexionDB.getConnection().prepareStatement(sql)) {

		    pstmt.setInt(1, id);
		    ResultSet rs = pstmt.executeQuery();
	        rs.next();
        	String isbn = rs.getString("isbn");
        	String titre = rs.getString("titre");
        	String auteur = rs.getString("auteur");
        	int anneePublication = rs.getInt("annee_publication");
        	String genre = rs.getString("genre");
        	
	        livre = new Livre(id, titre, auteur, isbn, anneePublication, genre);
		}
		catch (SQLException e) {
		    e.printStackTrace();
		}
		return livre;
    }
}










