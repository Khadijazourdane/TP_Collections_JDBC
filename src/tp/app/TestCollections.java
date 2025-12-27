package tp.app;

import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import tp.model.Etudiant;

public class TestCollections {
    private static final Logger LOGGER = Logger.getLogger(TestCollections.class.getName());

    public static void main(String[] args) {
        List<Etudiant> list = new ArrayList<>();

        // quelques étudiants en dur
        list.add(new Etudiant(1, "Alice Dupont", "alice@example.com", 15.5));
        list.add(new Etudiant(2, "Bob Martin", "bob@example.com", 12.0));
        list.add(new Etudiant(3, "Chloe Durand", "chloe@example.com", 17.2));
        list.add(new Etudiant(4, "David Leroy", "david@example.com", 9.8));

        // affichage
        LOGGER.info("Liste initiale:");
        list.forEach(e -> LOGGER.log(Level.INFO, "{0}", e));

        // Tri par nom
        list.sort(Comparator.comparing(Etudiant::getNom));
        LOGGER.info("\nTri par nom:");
        list.forEach(e -> LOGGER.log(Level.INFO, "{0}", e));

        // Tri par moyenne décroissante
        list.sort(Comparator.comparingDouble(Etudiant::getMoyenne).reversed());
        LOGGER.info("\nTri par moyenne décroissante:");
        list.forEach(e -> LOGGER.log(Level.INFO, "{0}", e));

        // Ajouter deux étudiants avec même email pour tester Set
        list.add(new Etudiant(5, "Alice Duplicate", "alice@example.com", 14.0));
        Set<Etudiant> set = new HashSet<>(list);
        LOGGER.info("\nSet (doublons logiques éliminés par email):");
        set.forEach(e -> LOGGER.log(Level.INFO, "{0}", e));

        // Map indexée par id
        Map<Integer, Etudiant> map = new HashMap<>();
        for (Etudiant e : list) map.put(e.getId(), e);
        LOGGER.info("\nRecherche par id (id=3):");
        LOGGER.log(Level.INFO, "{0}", map.get(3));

        // Question: structure la plus adaptée pour recherche par id -> Map
        // Question: Set avec ordre d'insertion et sans doublons -> LinkedHashSet
    }
}
