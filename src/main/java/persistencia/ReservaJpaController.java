package persistencia;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.*;
import modelo.Reserva;
import modelo.Veterinario;
import persistencia.exceptions.NonexistentEntityException;

public class ReservaJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public ReservaJpaController() {
        emf = Persistence.createEntityManagerFactory("VeterinariaPU");
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public boolean existeReserva(Date fecha, String hora) {
        EntityManager em = getEntityManager();
        try {
            Query q = em.createQuery("SELECT COUNT(r) FROM Reserva r WHERE r.fecha = :fecha AND r.hora = :hora");
            q.setParameter("fecha", fecha);
            q.setParameter("hora", hora);
            Long count = (Long) q.getSingleResult();
            return count > 0;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void create(Reserva reserva) throws Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(reserva);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public Reserva findReserva(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Reserva.class, id);
        } finally {
            em.close();
        }
    }

    public List<Reserva> findReservaEntities() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT r FROM Reserva r").getResultList();
        } finally {
            em.close();
        }
    }

    public void edit(Reserva reserva) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            reserva = em.merge(reserva); // Persiste los cambios
            em.getTransaction().commit();
        } catch (Exception ex) {
            // Manejo de excepciones, incluyendo NonexistentEntityException
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(Integer id) throws NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();

            Reserva reserva;
            try {
                reserva = em.getReference(Reserva.class, id);
                reserva.getIdReserva(); // fuerza a cargar, si no existe lanzará excepción
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("La reserva con id " + id + " no existe.", enfe);
            }

            em.remove(reserva);
            em.getTransaction().commit();

        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<String> obtenerHorasReservadasPorFecha(Date fecha) {
        EntityManager em = getEntityManager();
        try {
            // JPQL: Solo selecciona el campo 'hora' (que es String) donde la fecha coincide.
            Query q = em.createQuery("SELECT r.hora FROM Reserva r WHERE r.fecha = :fecha");
            q.setParameter("fecha", fecha);

            // Forzamos el bypass de caché para obtener datos frescos, aunque ya lo pusimos en el findMascotas
            q.setHint("javax.persistence.cache.retrieveMode", javax.persistence.CacheRetrieveMode.BYPASS);

            return q.getResultList(); // Devuelve List<String>
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Reserva> findReservasPorCliente(Integer idCliente) {
        EntityManager em = getEntityManager();
        try {
            // Usamos la FK 'cliente' mapeada en la entidad Reserva
            Query q = em.createQuery("SELECT r FROM Reserva r WHERE r.cliente.idCliente = :idClienteParam ORDER BY r.fecha DESC");
            q.setParameter("idClienteParam", idCliente);
            return q.getResultList();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    //-------------NUEVO-----------
    public List<Veterinario> buscarVeterinariosOcupados(Date fecha, String hora) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                    "SELECT DISTINCT r.veterinario FROM Reserva r WHERE r.fecha = :fecha AND r.hora = :hora AND r.veterinario IS NOT NULL AND r.estado != 'Cancelada'",
                    Veterinario.class)
                    .setParameter("fecha", fecha)
                    .setParameter("hora", hora)
                    // 🚨 AÑADIR ESTA LÍNEA 🚨
                    .setHint("javax.persistence.cache.retrieveMode", javax.persistence.CacheRetrieveMode.BYPASS)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public List<Reserva> findReservasPorFechaYHora(Date fecha, String hora) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT r FROM Reserva r WHERE r.fecha = :fecha AND r.hora = :hora", Reserva.class)
                    .setParameter("fecha", fecha)
                    .setParameter("hora", hora)
                    .getResultList();
        } finally {
            em.close();
        }
    }
//----------------------------------------------------
}
