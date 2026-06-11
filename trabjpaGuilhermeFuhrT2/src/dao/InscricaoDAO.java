package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

import entidades.Inscricao;
import util.JPAUtil;

public class InscricaoDAO {

    public InscricaoDAO() {
    }

    public boolean salvar(Inscricao inscricao) {
        EntityManager em = null;

        try {
            em = JPAUtil.getEntityManager();
            em.getTransaction().begin();

            em.persist(inscricao);

            em.getTransaction().commit();
            return true;

        } catch (RuntimeException e) {
            e.printStackTrace();

            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            return false;

        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    public List<Inscricao> buscarTodos() {
        EntityManager em = null;

        try {
            em = JPAUtil.getEntityManager();

            TypedQuery<Inscricao> query = em.createQuery(
                    "SELECT i FROM Inscricao i",
                    Inscricao.class
            );

            return query.getResultList();

        } catch (RuntimeException e) {
            e.printStackTrace();
            return null;

        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }
}