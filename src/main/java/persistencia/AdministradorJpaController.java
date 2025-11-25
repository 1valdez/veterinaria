package persistencia;

import java.io.Serializable;
import java.util.List;
import javax.persistence.*;
import modelo.Administrador;
import persistencia.exceptions.NonexistentEntityException;

public class AdministradorJpaController implements Serializable {

    private EntityManagerFactory emf = null;

    public AdministradorJpaController() {
        emf = Persistence.createEntityManagerFactory("VeterinariaPU");
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Administrador administrador) throws Exception {
        EntityManager em = null;
        try {
            em = getEntityManager(); em.getTransaction().begin();
            em.persist(administrador); em.getTransaction().commit();
        } finally { if (em != null) { em.close(); } }
    }

    public void edit(Administrador administrador) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager(); em.getTransaction().begin();
            administrador = em.merge(administrador);
            em.getTransaction().commit();
        } catch (Exception ex) { 
            Integer id = administrador.getIdAdministrador();
            if (findAdministrador(id) == null) {
                throw new NonexistentEntityException("The administrador with id " + id + " no longer exists.", ex);
            }
            throw ex; 
        } finally { if (em != null) { em.close(); } }
    }
    
    public void destroy(Integer id) throws NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager(); em.getTransaction().begin();
            Administrador admin;
            try {
                admin = em.getReference(Administrador.class, id);
            } catch (EntityNotFoundException enfe) { 
                throw new NonexistentEntityException("The administrador with id " + id + " no longer exists.", enfe); 
            }
            em.remove(admin); em.getTransaction().commit();
        } finally { if (em != null) { em.close(); } }
    }

    public Administrador findAdministrador(Integer id) {
        EntityManager em = getEntityManager();
        try { return em.find(Administrador.class, id); } finally { em.close(); }
    }
    
    public List<Administrador> findAdministradorEntities() {
        EntityManager em = getEntityManager();
        try { return em.createQuery("SELECT a FROM Administrador a").getResultList(); } finally { em.close(); }
    }
    
    public Administrador buscarAdministradorPorEmail(String email) {
        EntityManager em = getEntityManager();
        try {
            Query q = em.createQuery("SELECT a FROM Administrador a WHERE a.email = :email");
            q.setParameter("email", email);
            List<Administrador> admins = q.getResultList();
            return admins.isEmpty() ? null : admins.get(0);
        } finally { 
            em.close(); 
        }
    }
}
