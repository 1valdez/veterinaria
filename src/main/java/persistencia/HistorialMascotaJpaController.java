package persistencia;

import java.io.Serializable;
import java.util.List;
import javax.persistence.*;
import modelo.HistorialMascota;
import persistencia.exceptions.NonexistentEntityException;

public class HistorialMascotaJpaController implements Serializable {

    private EntityManagerFactory emf = null;
    public HistorialMascotaJpaController() { emf = Persistence.createEntityManagerFactory("VeterinariaPU"); }
    public EntityManager getEntityManager() { return emf.createEntityManager(); }

    public HistorialMascota findHistorialMascota(Integer id) {
        EntityManager em = getEntityManager();
        try { return em.find(HistorialMascota.class, id); } finally { em.close(); }
    }
    public void create(HistorialMascota historial) throws Exception { /* Implementación completa */ }
    public void edit(HistorialMascota historial) throws Exception { /* Implementación completa */ }
    public void destroy(Integer id) throws NonexistentEntityException { /* Implementación completa */ }
    public List<HistorialMascota> findHistorialMascotaEntities() { /* Implementación completa */ return null; }
}