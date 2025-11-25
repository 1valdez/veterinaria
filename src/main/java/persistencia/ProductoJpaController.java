package persistencia;

import java.io.Serializable;
import java.util.List;
import javax.persistence.*;
import modelo.Producto;
import persistencia.exceptions.NonexistentEntityException;

public class ProductoJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public ProductoJpaController() {
        emf = Persistence.createEntityManagerFactory("VeterinariaPU");
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public List<Producto> findProductoEntities() {
        EntityManager em = getEntityManager();
        try {
            // JPQL para traer todos los productos (se puede añadir WHERE estado = 'Activo')
            Query q = em.createQuery("SELECT p FROM Producto p");
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public Producto findProducto(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Producto.class, id);
        } finally {
            em.close();
        }
    }

    public void create(Producto producto) throws Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(producto);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Producto producto) throws Exception {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            producto = em.merge(producto);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void destroy(Integer id) throws NonexistentEntityException {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Producto prod = em.getReference(Producto.class, id);
            prod.getIdProducto();
            em.remove(prod);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}
