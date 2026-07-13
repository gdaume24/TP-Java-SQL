package com.tp2.bdd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnexionDB {

    public static Connection connection = null;
    static {
    	String URL = System.getenv().getOrDefault("DB_URL", "jdbc:sqlserver://localhost:1433;databaseName=BibliothequeDB;encrypt=true;trustServerCertificate=true");
    	String USERNAME = System.getenv().getOrDefault("DB_USERNAME", "SA");
    	String PASSWORD = System.getenv().getOrDefault("DB_PASSWORD", "");
    	try {
			connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
		}
        catch (SQLException e) {
            System.err.println("Erreur lors de la connexion à la base de données !");
            e.printStackTrace();
        }
    }
    public static Connection getConnection()
    {
        return connection;
    }
}













