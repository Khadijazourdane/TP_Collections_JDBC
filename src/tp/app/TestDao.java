package tp.app;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import tp.dao.EtudiantDao;
import tp.model.Etudiant;

public class TestDao {
    private static final Logger LOGGER = Logger.getLogger(TestDao.class.getName());

    public static void main(String[] args) {
        EtudiantDao dao = new EtudiantDao();

        try {
            List<Etudiant> all = dao.findAll();
            LOGGER.info("Tous les étudiants depuis la BD:");
            all.forEach(e -> LOGGER.log(Level.INFO, "{0}", e));

            if (!all.isEmpty()) {
                int id = all.get(0).getId();
                LOGGER.log(Level.INFO, "Recherche par id ({0}):", id);
                LOGGER.log(Level.INFO, "{0}", dao.findById(id));
            }

            LOGGER.info("Map indexée par id:");
            Map<Integer, Etudiant> map = dao.findAllAsMap();
            map.forEach((k, v) -> LOGGER.log(Level.INFO, "{0} -> {1}", new Object[]{k, v}));

            LOGGER.info("Filtre (moyenne >= 12):");
            List<Etudiant> filt = dao.findByMoyenneMin(12.0);
            filt.forEach(e -> LOGGER.log(Level.INFO, "{0}", e));

        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Erreur BD: {0}", ex.getMessage());
            LOGGER.log(Level.FINER, "Détails:", ex);
        }
    }
}
