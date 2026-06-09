package com.tierramedia.dao;

import com.tierramedia.entities.Personaje;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;

public class PersonajeDAO {

    private SessionFactory sessionFactory;

    public PersonajeDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void guardar(Personaje personaje) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.persist(personaje);
            session.getTransaction().commit();
        }
    }

    public Personaje obtenerPorId(Long id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Personaje.class, id);
        }
    }

    public List<Personaje> obtenerTodos() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                    "SELECT p FROM Personaje p JOIN FETCH p.raza", Personaje.class).list();
        }
    }

    public void actualizar(Personaje personaje) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.merge(personaje);
            session.getTransaction().commit();
        }
    }

    public void eliminar(Long id) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            Personaje personaje = session.get(Personaje.class, id);
            if (personaje != null) {
                session.remove(personaje);
            }
            session.getTransaction().commit();
        }
    }

    public List<Personaje> buscarPorRaza(Long razaId) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                    "SELECT p FROM Personaje p JOIN FETCH p.raza r WHERE r.id = :razaId",
                    Personaje.class)
                    .setParameter("razaId", razaId)
                    .list();
        }
    }

    public List<Personaje> buscarPorRangoNivelPoder(Double min, Double max) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                    "SELECT p FROM Personaje p JOIN FETCH p.raza WHERE p.nivelPoder BETWEEN :min AND :max",
                    Personaje.class)
                    .setParameter("min", min)
                    .setParameter("max", max)
                    .list();
        }
    }

    public List<Personaje> buscarPorArma(String arma) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                    "SELECT p FROM Personaje p JOIN FETCH p.raza WHERE p.armaPrincipal = :arma",
                    Personaje.class)
                    .setParameter("arma", arma)
                    .list();
        }
    }

    public List<Personaje> obtenerMasPoderosos(int limite) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                    "SELECT p FROM Personaje p JOIN FETCH p.raza ORDER BY p.nivelPoder DESC",
                    Personaje.class)
                    .setMaxResults(limite)
                    .list();
        }
    }

    public List<Personaje> buscarPersonajesAntiguos(int anos) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                    "SELECT p FROM Personaje p JOIN FETCH p.raza WHERE p.edad > :anos",
                    Personaje.class)
                    .setParameter("anos", anos)
                    .list();
        }
    }
}
