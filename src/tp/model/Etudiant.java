package tp.model;

import java.util.Objects;

/**
 * Classe représentant un étudiant avec ses informations principales
 */
public class Etudiant {
    private int id;
    private String nom;
    private String email;
    private double moyenne;

    // Constructeur sans paramètre
    public Etudiant() {
    }

    // Constructeur avec tous les champs (id optionnel)
    public Etudiant(int id, String nom, String email, double moyenne) {
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.moyenne = moyenne;
    }

    // Constructeur sans id (pour les insertions)
    public Etudiant(String nom, String email, double moyenne) {
        this.nom = nom;
        this.email = email;
        this.moyenne = moyenne;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getMoyenne() {
        return moyenne;
    }

    public void setMoyenne(double moyenne) {
        this.moyenne = moyenne;
    }

    /**
     * Redéfinition de equals basée sur l'email (identifiant unique logique)
     * On utilise l'email car c'est un champ UNIQUE dans la BD et plus stable que l'id
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Etudiant etudiant = (Etudiant) o;
        return Objects.equals(email, etudiant.email);
    }

    /**
     * Redéfinition de hashCode basée sur l'email
     * Important : doit être cohérent avec equals() pour fonctionner correctement
     * dans les HashSet et HashMap
     */
    @Override
    public int hashCode() {
        return Objects.hash(email);
    }

    /**
     * Affichage propre d'un étudiant
     */
    @Override
    public String toString() {
        return String.format("Etudiant[id=%d, nom='%s', email='%s', moyenne=%.2f]",
                id, nom, email, moyenne);
    }
}

