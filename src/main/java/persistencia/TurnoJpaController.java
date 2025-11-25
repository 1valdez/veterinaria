package persistencia;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.persistence.*;
import modelo.Turno;
import modelo.Veterinario;
import persistencia.exceptions.NonexistentEntityException;

public class TurnoJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public TurnoJpaController() {
        emf = Persistence.createEntityManagerFactory("VeterinariaPU");
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public Turno findTurno(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Turno.class, id);
        } finally {
            em.close();
        }
    }

    public void create(Turno turno) throws Exception {
        /* Implementación completa */ }

    public void edit(Turno turno) throws Exception {
        /* Implementación completa */ }

    public void destroy(Integer id) throws NonexistentEntityException {
        /* Implementación completa */ }

    public List<Turno> findTurnoEntities() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT t FROM Turno t", Turno.class).getResultList();
        } finally {
            em.close();
        }
    }

    public List<Veterinario> veterinariosDisponibles(Date fecha, String hora) {
        EntityManager em = getEntityManager();

        // Veterinarios ocupados
        List<Veterinario> ocupados = em.createQuery(
                "SELECT t.veterinario FROM Turno t WHERE t.fecha = :fecha AND t.hora = :hora",
                Veterinario.class
        )
                .setParameter("fecha", fecha)
                .setParameter("hora", hora)
                .getResultList();

        // Todos los veterinarios
        List<Veterinario> todos = em.createQuery(
                "SELECT v FROM Veterinario v",
                Veterinario.class
        ).getResultList();

        todos.removeAll(ocupados);

        return todos;
    }

    public boolean estaOcupado(int idVet, Date fecha, String hora) {
        EntityManager em = getEntityManager();

        Long count = em.createQuery(
                "SELECT COUNT(t) FROM Turno t WHERE t.veterinario.idVeterinario = :idVet "
                + "AND t.fecha = :fecha AND t.hora = :hora",
                Long.class
        )
                .setParameter("idVet", idVet)
                .setParameter("fecha", fecha)
                .setParameter("hora", hora)
                .getSingleResult();

        return count > 0;
    }

    public List<Veterinario> obtenerVeterinariosOcupados(Date fecha, String hora) {
        EntityManager em = getEntityManager();

        return em.createQuery(
                "SELECT t.veterinario FROM Turno t WHERE t.fecha = :fecha AND t.hora = :hora",
                Veterinario.class
        )
                .setParameter("fecha", fecha)
                .setParameter("hora", hora)
                .getResultList();
    }

    

}
