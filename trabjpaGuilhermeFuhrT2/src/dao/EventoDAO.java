package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

import entidades.Evento;
import util.JPAUtil;

public class EventoDAO {

    public EventoDAO() {
    }

    public boolean salvar(Evento evento) {
        EntityManager em = null;

        try {
            em = JPAUtil.getEntityManager();
            em.getTransaction().begin();

            em.persist(evento);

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

    public boolean atualizar(Evento evento) {
        EntityManager em = null;

        try {
            em = JPAUtil.getEntityManager();
            em.getTransaction().begin();

            em.merge(evento);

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

    public boolean remover(Long id) {
        EntityManager em = null;

        try {
            em = JPAUtil.getEntityManager();
            em.getTransaction().begin();

            Evento evento = em.find(Evento.class, id);

            if (evento == null) {
                em.getTransaction().rollback();
                return false;
            }

            em.remove(evento);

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

    public Evento buscarID(Long id) {
        EntityManager em = null;

        try {
            em = JPAUtil.getEntityManager();

            return em.find(Evento.class, id);

        } catch (RuntimeException e) {
            e.printStackTrace();
            return null;

        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    public List<Evento> buscarTodos() {
        EntityManager em = null;

        try {
            em = JPAUtil.getEntityManager();

            TypedQuery<Evento> query = em.createQuery(
                    "SELECT e FROM Evento e",
                    Evento.class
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

    public List<Evento> buscarPorNome(String nome) {
        EntityManager em = null;

        try {
            em = JPAUtil.getEntityManager();

            TypedQuery<Evento> query = em.createQuery(
                    "SELECT e FROM Evento e WHERE LOWER(e.nome) LIKE LOWER(:nome)",
                    Evento.class
            );

            query.setParameter("nome", "%" + nome + "%");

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