package com.tierramedia.dao;

import com.tierramedia.entities.Raza;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class RazaDAO {

    private SessionFactory sessionFactory;

    public RazaDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void guardar(Raza raza) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.persist(raza);
            session.getTransaction().commit();
        }
    }

    public Raza obtenerPorId(Long id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Raza.class, id);
        }
    }

    public List<Raza> obtenerTodas() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Raza", Raza.class).list();
        }
    }

    public void actualizar(Raza raza) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.merge(raza);
            session.getTransaction().commit();
        }
    }

    public void eliminar(Long id) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            Raza raza = session.get(Raza.class, id);
            if (raza != null) {
                session.remove(raza);
            }
            session.getTransaction().commit();
        }
    }

    public List<Raza> buscarPorReino(String reino) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                    "FROM Raza r WHERE r.reinoOrigen = :reino", Raza.class)
                    .setParameter("reino", reino)
                    .list();
        }
    }

    public Raza obtenerConPersonajes(Long id) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                    "SELECT r FROM Raza r LEFT JOIN FETCH r.personajes WHERE r.id = :id", Raza.class)
                    .setParameter("id", id)
                    .uniqueResult();
        }
    }

    public List<Object[]> obtenerEstadisticasPorRaza() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                    "SELECT r.nombre, COUNT(p) FROM Raza r LEFT JOIN r.personajes p GROUP BY r.nombre",
                    Object[].class).list();
        }
    }

    public Raza obtenerRazaMasNumerosa() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                    "SELECT r FROM Raza r LEFT JOIN r.personajes p GROUP BY r ORDER BY COUNT(p) DESC",
                    Raza.class)
                    .setMaxResults(1)
                    .uniqueResult();
        }
    }
}
