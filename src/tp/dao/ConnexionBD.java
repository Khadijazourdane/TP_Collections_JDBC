package tp.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Classe utilitaire pour gérer la connexion à la base de données
 */
public class ConnexionBD {
    
    // Configuration de la connexion - utilisez les variables d'environnement ci-dessous
    
    private static final Logger LOGGER = Logger.getLogger(ConnexionBD.class.getName());

    // URL/credentials can be provided via environment variables to avoid hardcoding
    private static final String URL = System.getenv().getOrDefault(
            "TP_DB_URL", "jdbc:mysql://localhost:3306/tp_collections_jdbc");
    private static final String USER = System.getenv().getOrDefault("TP_DB_USER", "root");
    private static final String PASS = System.getenv().getOrDefault("TP_DB_PASS", "");

    // Attempt to load the MySQL driver class to provide a clearer diagnostic
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            LOGGER.log(Level.WARNING, "MySQL JDBC Driver not found on classpath. Add the connector JAR.", e);
        }
        if (PASS.isEmpty()) {
            LOGGER.log(Level.WARNING, "Database password is empty. Prefer providing credentials via environment variables.");
        }
    }
    /**
     * Obtient une connexion à la base de données
     * @return Connection object
     * @throws SQLException si la connexion échoue
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
    
    /**
     * Méthode de test pour vérifier la connexion
     */
    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            LOGGER.log(Level.INFO, "Connexion réussie à la base de données !");
            LOGGER.log(Level.INFO, "Database: {0}", conn.getCatalog());
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Erreur de connexion : {0}", ex.getMessage());
            LOGGER.log(Level.FINER, "Détails de l'exception :", ex);
        }
    }
}