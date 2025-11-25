package persistencia;

import java.io.Serializable;
import java.util.List;
import javax.persistence.*;
import modelo.Cliente;
import persistencia.exceptions.NonexistentEntityException;

public class ClienteJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public ClienteJpaController() {
        emf = Persistence.createEntityManagerFactory("VeterinariaPU");
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public Cliente findCliente(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Cliente.class, id);
        } finally {
            em.close();
        }
    }

    public Cliente buscarClientePorEmail(String email) {
        EntityManager em = getEntityManager();
        try {
            Query q = em.createQuery("SELECT c FROM Cliente c WHERE c.email = :email");
            q.setParameter("email", email);
            List<Cliente> clientes = q.getResultList();
            return clientes.isEmpty() ? null : clientes.get(0);
        } finally {
            em.close();
        }
    }

    public void create(Cliente cliente) throws Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(cliente);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Cliente> findClienteEntities() {
        EntityManager em = getEntityManager();
        try {
            Query q = em.createQuery("SELECT c FROM Cliente c");

            // 🚨 CONFIGURACIÓN CLAVE CONTRA LA CACHÉ 🚨
            q.setHint("javax.persistence.cache.retrieveMode", javax.persistence.CacheRetrieveMode.BYPASS);

            return q.getResultList();
        } catch (Exception e) {
            System.err.println("Fallo al consultar la tabla 'cliente': " + e.getMessage());
            throw new RuntimeException("Error de persistencia al listar clientes.", e);
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Cliente cliente) throws NonexistentEntityException, Exception {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            cliente = em.merge(cliente);
            em.getTransaction().commit();
        } catch (Exception ex) {
            if (findCliente(cliente.getIdCliente()) == null) {
                throw new NonexistentEntityException("El cliente con id " + cliente.getIdCliente() + " no existe.");
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(Integer id) throws NonexistentEntityException {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();

            Cliente cliente;
            try {
                cliente = em.getReference(Cliente.class, id);
                cliente.getIdCliente();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("El cliente con id " + id + " no existe.", enfe);
            }

            em.remove(cliente);
            em.getTransaction().commit();

        } finally {
            if (em != null) {
                em.close();
            }
        }
    }
}
