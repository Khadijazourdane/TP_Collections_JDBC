package tp.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import tp.model.Etudiant;

/**
 * DAO (Data Access Object) pour la gestion des étudiants
 * Sépare la logique d'accès aux données de la logique métier
 */
public class EtudiantDao {

    private static final String COL_ID = "id";
    private static final String COL_NOM = "nom";
    private static final String COL_EMAIL = "email";
    private static final String COL_MOYENNE = "moyenne";
    private static final String COLS = COL_ID + ", " + COL_NOM + ", " + COL_EMAIL + ", " + COL_MOYENNE;
    private static final String SELECT_PREFIX = "SELECT ";

    /**
     * Récupère tous les étudiants sous forme de liste
     * @return List<Etudiant> contenant tous les étudiants
     * @throws SQLException en cas d'erreur BD
     */
    public List<Etudiant> findAll() throws SQLException {
        List<Etudiant> etudiants = new ArrayList<>();
        String sql = SELECT_PREFIX + COLS + " FROM etudiants";
        
        // Try-with-resources pour fermer automatiquement les ressources
        try (Connection conn = ConnexionBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            // Parcours du ResultSet
            while (rs.next()) {
                Etudiant etu = new Etudiant();
                etu.setId(rs.getInt(COL_ID));
                etu.setNom(rs.getString(COL_NOM));
                etu.setEmail(rs.getString(COL_EMAIL));
                etu.setMoyenne(rs.getDouble(COL_MOYENNE));
                
                etudiants.add(etu);
            }
        }
        
        return etudiants;
    }

    /**
     * Récupère tous les étudiants sous forme de Map indexée par id
     * Permet une recherche O(1) par id au lieu de O(n) avec une List
     * @return Map<Integer, Etudiant> avec l'id comme clé
     * @throws SQLException en cas d'erreur BD
     */
    public Map<Integer, Etudiant> findAllAsMap() throws SQLException {
        Map<Integer, Etudiant> map = new HashMap<>();
        String sql = SELECT_PREFIX + COLS + " FROM etudiants";
        
        try (Connection conn = ConnexionBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                Etudiant etu = new Etudiant();
                etu.setId(rs.getInt(COL_ID));
                etu.setNom(rs.getString(COL_NOM));
                etu.setEmail(rs.getString(COL_EMAIL));
                etu.setMoyenne(rs.getDouble(COL_MOYENNE));
                
                // La clé est l'id, la valeur est l'objet Etudiant
                map.put(etu.getId(), etu);
            }
        }
        
        return map;
    }

    /**
     * Recherche un étudiant par son id
     * @param id l'identifiant de l'étudiant
     * @return l'Etudiant trouvé ou null si inexistant
     * @throws SQLException en cas d'erreur BD
     */
    public Etudiant findById(int id) throws SQLException {
        String sql = SELECT_PREFIX + COLS + " FROM etudiants WHERE " + COL_ID + " = ?";
        
        try (Connection conn = ConnexionBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Etudiant etu = new Etudiant();
                    etu.setId(rs.getInt(COL_ID));
                    etu.setNom(rs.getString(COL_NOM));
                    etu.setEmail(rs.getString(COL_EMAIL));
                    etu.setMoyenne(rs.getDouble(COL_MOYENNE));
                    return etu;
                }
            }
        }
        
        return null; // Aucun étudiant trouvé
    }

    /**
     * Filtre les étudiants par moyenne minimale (côté Java)
     * @param source liste source
     * @param seuil moyenne minimale
     * @return nouvelle liste filtrée
     */
    public List<Etudiant> filtrerParMoyenne(List<Etudiant> source, double seuil) {
        List<Etudiant> resultat = new ArrayList<>();
        
        for (Etudiant etu : source) {
            if (etu.getMoyenne() >= seuil) {
                resultat.add(etu);
            }
        }
        
        return resultat;
    }

    /**
     * Récupère les étudiants ayant une moyenne minimale (filtrage SQL)
     * Plus efficace que le filtrage côté Java pour de grandes BD
     * @param seuil moyenne minimale
     * @return List<Etudiant> filtrée
     * @throws SQLException en cas d'erreur BD
     */
    public List<Etudiant> findByMoyenneMin(double seuil) throws SQLException {
        List<Etudiant> etudiants = new ArrayList<>();
        String sql = SELECT_PREFIX + COLS + " FROM etudiants WHERE " + COL_MOYENNE + " >= ?";
        
        try (Connection conn = ConnexionBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDouble(1, seuil);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Etudiant etu = new Etudiant();
                    etu.setId(rs.getInt(COL_ID));
                    etu.setNom(rs.getString(COL_NOM));
                    etu.setEmail(rs.getString(COL_EMAIL));
                    etu.setMoyenne(rs.getDouble(COL_MOYENNE));
                    etudiants.add(etu);
                }
            }
        }
        
        return etudiants;
    }

    /**
     * Insère un nouvel étudiant dans la base de données
     * @param etu l'étudiant à insérer
     * @throws SQLException en cas d'erreur (ex: email UNIQUE déjà existant)
     */
    public void insert(Etudiant etu) throws SQLException {
        String sql = "INSERT INTO etudiants (nom, email, moyenne) VALUES (?, ?, ?)";
        
        try (Connection conn = ConnexionBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, 
                     Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, etu.getNom());
            pstmt.setString(2, etu.getEmail());
            pstmt.setDouble(3, etu.getMoyenne());
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                // Récupération de l'id généré automatiquement
                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        etu.setId(generatedKeys.getInt(1));
                    }
                }
            }
        } catch (SQLException e) {
            // Gestion spécifique de l'erreur UNIQUE constraint
            if (e.getMessage().contains("Duplicate entry") || 
                e.getMessage().contains("UNIQUE")) {
                throw new SQLException("Un étudiant avec cet email existe déjà : " 
                    + etu.getEmail(), e);
            }
            throw e;
        }
    }

    /**
     * Met à jour la moyenne d'un étudiant
     * @param id l'identifiant de l'étudiant
     * @param nouvelleMoyenne la nouvelle moyenne
     * @throws SQLException en cas d'erreur BD
     */
    public void updateMoyenne(int id, double nouvelleMoyenne) throws SQLException {
        String sql = "UPDATE etudiants SET moyenne = ? WHERE id = ?";
        
        try (Connection conn = ConnexionBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDouble(1, nouvelleMoyenne);
            pstmt.setInt(2, id);
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected == 0) {
                throw new SQLException("Aucun étudiant trouvé avec l'id : " + id);
            }
        }
    }

    /**
     * Supprime un étudiant par son id
     * @param id l'identifiant de l'étudiant à supprimer
     * @throws SQLException en cas d'erreur BD
     */
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM etudiants WHERE id = ?";
        
        try (Connection conn = ConnexionBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected == 0) {
                throw new SQLException("Aucun étudiant trouvé avec l'id : " + id);
            }
        }
    }
}

