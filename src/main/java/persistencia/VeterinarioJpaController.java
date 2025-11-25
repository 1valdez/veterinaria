package persistencia;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.*;
import modelo.Veterinario;
import persistencia.exceptions.NonexistentEntityException;

public class VeterinarioJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public VeterinarioJpaController() {
        emf = Persistence.createEntityManagerFactory("VeterinariaPU");
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public Veterinario findVeterinario(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Veterinario.class, id);
        } finally {
            em.close();
        }
    }

    public List<Veterinario> findVeterinarioEntities() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT v FROM Veterinario v").getResultList();
        } finally {
            em.close();
        }
    }

    public void create(Veterinario veterinario) throws Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(veterinario);
            em.getTransaction().commit();
        } catch (Exception ex) {
            // Manejar excepción o relanzar
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Veterinario veterinario) throws Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            // merge actualiza la entidad persistente con los datos de la entidad transitoria
            veterinario = em.merge(veterinario);
            em.getTransaction().commit();
        } catch (Exception ex) {
            // Manejar excepción (como la NonexistentEntityException si el ID no existe)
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

            Veterinario vet = em.getReference(Veterinario.class, id);
            vet.getIdVeterinario(); // fuerza carga

            em.remove(vet);
            em.getTransaction().commit();

        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Veterinario> obtenerVeterinariosDisponibles(Date fecha, String hora) {
        EntityManager em = emf.createEntityManager();

        List<Veterinario> ocupados = em.createQuery(
                "SELECT t.veterinario FROM Turno t WHERE t.fecha = :fecha AND t.hora = :hora",
                Veterinario.class
        )
                .setParameter("fecha", fecha)
                .setParameter("hora", hora)
                .getResultList();

        List<Veterinario> todos = em.createQuery(
                "SELECT v FROM Veterinario v",
                Veterinario.class
        ).getResultList();

        todos.removeAll(ocupados);

        return todos;
    }
}
