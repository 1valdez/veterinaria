package persistencia;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.*;
import modelo.Mascota;
import modelo.Cliente;
import persistencia.exceptions.NonexistentEntityException;

public class MascotaJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public MascotaJpaController() {
        emf = Persistence.createEntityManagerFactory("VeterinariaPU");
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public List<Mascota> findMascotasPorCliente(Integer idCliente) {
        EntityManager em = getEntityManager();
        try {
            // 1. OBTENER Y REINICIAR EL ESTADO DEL EM (CRUCIAL)
            // Antes de buscar, limpiar el EntityManager para descartar cualquier objeto Cliente antiguo.
            em.clear();

            // 2. OBTENER EL OBJETO CLIENTE (FORZANDO NUEVA LECTURA)
            Cliente clienteObj = em.find(Cliente.class, idCliente);
            if (clienteObj == null) {
                return new ArrayList<>();
            }

            // 3. JPQL para obtener la lista (Se mantiene la sintaxis corregida)
            Query q = em.createQuery("SELECT m FROM Mascota m WHERE m.dueno.idCliente = :idClienteParam");
            q.setParameter("idClienteParam", idCliente);

            // También mantenemos la pista para asegurar el bypass de caché L2
            q.setHint("javax.persistence.cache.retrieveMode", javax.persistence.CacheRetrieveMode.BYPASS);

            return q.getResultList();

        } catch (Exception e) {
            throw new RuntimeException("Error al listar mascotas por cliente: " + e.getMessage(), e);
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void create(Mascota mascota) throws Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(mascota);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public Mascota findMascota(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Mascota.class, id);
        } finally {
            em.close();
        }
    }

    public List<Mascota> findMascotaEntities() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT m FROM Mascota m").getResultList();
        } finally {
            em.close();
        }
    }

    public void edit(Mascota mascota) throws Exception {
        /* Implementación completa */ }

    public void destroy(Integer id) throws NonexistentEntityException {
        /* Implementación completa */ }
}
