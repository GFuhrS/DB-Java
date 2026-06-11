package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

import entidades.Cronograma;
import entidades.Evento;
import util.JPAUtil;

public class CronogramaDAO {

    public CronogramaDAO() {
    }

    public Cronograma buscarID(Long id) {
        EntityManager em = null;

        try {
            em = JPAUtil.getEntityManager();

            return em.find(Cronograma.class, id);

        } catch (RuntimeException e) {
            e.printStackTrace();
            return null;

        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    public List<Cronograma> buscarTodos() {
        EntityManager em = null;

        try {
            em = JPAUtil.getEntityManager();

            TypedQuery<Cronograma> query = em.createQuery(
                    "SELECT c FROM Cronograma c",
                    Cronograma.class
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

    public boolean remover(Long id) {
        EntityManager em = null;

        try {
            em = JPAUtil.getEntityManager();
            em.getTransaction().begin();

            Cronograma cronograma = em.find(Cronograma.class, id);

            if (cronograma == null) {
                em.getTransaction().rollback();
                return false;
            }

            TypedQuery<Evento> query = em.createQuery(
                    "SELECT e FROM Evento e WHERE e.cronograma.idCronograma = :id",
                    Evento.class
            );

            query.setParameter("id", id);

            List<Evento> eventos = query.getResultList();

            for (Evento evento : eventos) {
                evento.setCronograma(null);
                em.merge(evento);
            }

            em.remove(cronograma);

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
}