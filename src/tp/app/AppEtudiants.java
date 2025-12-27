package tp.app;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import tp.dao.EtudiantDao;
import tp.model.Etudiant;

public class AppEtudiants {
    private static final Logger LOGGER = Logger.getLogger(AppEtudiants.class.getName());

    public static void main(String[] args) {
        EtudiantDao dao = new EtudiantDao();

        try (Scanner sc = new Scanner(System.in)) {
            boolean running = true;

            while (running) {
                LOGGER.info("\n--- Menu Etudiants ---");
                LOGGER.info("1 - Lister tous les étudiants");
                LOGGER.info("2 - Rechercher un étudiant par id");
                LOGGER.info("3 - Filtrer par moyenne minimale");
                LOGGER.info("4 - Ajouter un nouvel étudiant");
                LOGGER.info("5 - Modifier la moyenne d'un étudiant");
                LOGGER.info("0 - Quitter");
                LOGGER.info("Choix: ");

                String choice = sc.nextLine().trim();

                try {
                    switch (choice) {
                        case "1" -> {
                            List<Etudiant> all = dao.findAll();
                            all.forEach(e -> LOGGER.log(Level.INFO, "{0}", e));
                        }
                        case "2" -> {
                            LOGGER.info("Entrez l'id: ");
                            int id = Integer.parseInt(sc.nextLine());
                            Etudiant e = dao.findById(id);
                            if (e == null) {
                                LOGGER.info("Aucun étudiant trouvé.");
                            } else {
                                LOGGER.log(Level.INFO, "{0}", e);
                            }
                        }
                        case "3" -> {
                            LOGGER.info("Seuil de moyenne: ");
                            double seuil = Double.parseDouble(sc.nextLine());
                            List<Etudiant> res = dao.findByMoyenneMin(seuil);
                            res.forEach(e -> LOGGER.log(Level.INFO, "{0}", e));
                        }
                        case "4" -> {
                            LOGGER.info("Nom: ");
                            String nom = sc.nextLine();
                            LOGGER.info("Email: ");
                            String email = sc.nextLine();
                            LOGGER.info("Moyenne: ");
                            double moy = Double.parseDouble(sc.nextLine());
                            Etudiant nouveau = new Etudiant(nom, email, moy);
                            dao.insert(nouveau);
                            LOGGER.log(Level.INFO, "Inséré: {0}", nouveau);
                        }
                        case "5" -> {
                            LOGGER.info("Id à modifier: ");
                            int id = Integer.parseInt(sc.nextLine());
                            LOGGER.info("Nouvelle moyenne: ");
                            double m = Double.parseDouble(sc.nextLine());
                            dao.updateMoyenne(id, m);
                            LOGGER.info("Mise à jour effectuée.");
                        }
                        case "0" -> running = false;
                        default -> LOGGER.info("Choix invalide.");
                    }
                } catch (SQLException ex) {
                    LOGGER.log(Level.SEVERE, "Erreur BD: {0}", ex.getMessage());
                    LOGGER.log(Level.FINER, "Détails:", ex);
                } catch (NumberFormatException e) {
                    LOGGER.log(Level.WARNING, "Entrée numérique invalide: {0}", e.getMessage());
                    LOGGER.log(Level.FINER, "Détails:", e);
                }
            }
        }

        LOGGER.info("Au revoir.");
    }
}
