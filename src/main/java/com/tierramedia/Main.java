package com.tierramedia;

import com.tierramedia.dao.PersonajeDAO;
import com.tierramedia.dao.RazaDAO;
import com.tierramedia.entities.Personaje;
import com.tierramedia.entities.Raza;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        SessionFactory sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        RazaDAO razaDAO = new RazaDAO(sessionFactory);
        PersonajeDAO personajeDAO = new PersonajeDAO(sessionFactory);

        // ─── Inserción de razas ───────────────────────────────────────────────
        System.out.println("\n========== INSERTANDO RAZAS ==========");
        Raza hobbit = new Raza("Hobbit", "Sigilo y resistencia", "La Comarca", 100);
        Raza elfo   = new Raza("Elfo", "Inmortalidad y visión aguda", "Rivendel", 999999);
        Raza humano = new Raza("Humano", "Adaptabilidad y coraje", "Gondor", 80);
        Raza enano  = new Raza("Enano", "Fuerza y artesanía", "Erebor", 250);

        razaDAO.guardar(hobbit);
        razaDAO.guardar(elfo);
        razaDAO.guardar(humano);
        razaDAO.guardar(enano);
        System.out.println("4 razas insertadas correctamente.");

        // ─── Inserción de personajes ──────────────────────────────────────────
        System.out.println("\n========== INSERTANDO PERSONAJES ==========");
        Personaje frodo    = new Personaje("Frodo Bolsón", 50, "Dardo", 45.0, LocalDate.of(1368, 9, 22), hobbit);
        Personaje sam      = new Personaje("Sam Gamyi", 38, "Dardo", 40.0, LocalDate.of(1380, 4, 6), hobbit);
        Personaje legolas  = new Personaje("Legolas", 2931, "Arco élfico", 80.0, LocalDate.of(87, 3, 1), elfo);
        Personaje galadriel= new Personaje("Galadriel", 7000, "Nenya", 95.0, LocalDate.of(1, 1, 1), elfo);
        Personaje aragorn  = new Personaje("Aragorn", 87, "Andúril", 85.0, LocalDate.of(1331, 3, 1), humano);
        Personaje boromir  = new Personaje("Boromir", 41, "Espada", 70.0, LocalDate.of(1378, 1, 1), humano);
        Personaje gimli    = new Personaje("Gimli", 139, "Hacha de batalla", 75.0, LocalDate.of(1279, 1, 1), enano);
        Personaje thorin   = new Personaje("Thorin Escudo de Roble", 195, "Orcrist", 78.0, LocalDate.of(1123, 11, 21), enano);

        personajeDAO.guardar(frodo);
        personajeDAO.guardar(sam);
        personajeDAO.guardar(legolas);
        personajeDAO.guardar(galadriel);
        personajeDAO.guardar(aragorn);
        personajeDAO.guardar(boromir);
        personajeDAO.guardar(gimli);
        personajeDAO.guardar(thorin);
        System.out.println("8 personajes insertados correctamente.");

        // ─── Consulta de todos los personajes ────────────────────────────────
        System.out.println("\n========== TODOS LOS PERSONAJES ==========");
        List<Personaje> todos = personajeDAO.obtenerTodos();
        todos.forEach(System.out::println);

        // ─── Búsqueda por raza (Elfo) ─────────────────────────────────────────
        System.out.println("\n========== PERSONAJES DE RAZA ELFO ==========");
        List<Personaje> elfos = personajeDAO.buscarPorRaza(elfo.getId());
        elfos.forEach(System.out::println);

        // ─── Búsqueda por rango de nivel de poder (70-90) ────────────────────
        System.out.println("\n========== PERSONAJES CON PODER ENTRE 70 Y 90 ==========");
        List<Personaje> rango = personajeDAO.buscarPorRangoNivelPoder(70.0, 90.0);
        rango.forEach(System.out::println);

        // ─── Actualización del nivel de poder de Frodo ───────────────────────
        System.out.println("\n========== ACTUALIZANDO NIVEL DE PODER DE FRODO ==========");
        frodo.setNivelPoder(55.0);
        personajeDAO.actualizar(frodo);
        Personaje frodoActualizado = personajeDAO.obtenerPorId(frodo.getId());
        System.out.println("Frodo actualizado: " + frodoActualizado);

        // ─── Eliminación de un personaje (Boromir) ───────────────────────────
        System.out.println("\n========== ELIMINANDO A BOROMIR ==========");
        personajeDAO.eliminar(boromir.getId());
        System.out.println("Boromir eliminado. Total restante: " + personajeDAO.obtenerTodos().size());

        // ─── Personajes de una raza (Hobbit) ─────────────────────────────────
        System.out.println("\n========== HOBBITS ==========");
        List<Personaje> hobbits = personajeDAO.buscarPorRaza(hobbit.getId());
        hobbits.forEach(System.out::println);

        // ─── Top 5 personajes más poderosos ──────────────────────────────────
        System.out.println("\n========== TOP 5 MÁS PODEROSOS ==========");
        List<Personaje> top5 = personajeDAO.obtenerMasPoderosos(5);
        top5.forEach(p -> System.out.println(p.getNombre() + " - Poder: " + p.getNivelPoder()));

        // ─── Estadísticas por raza ────────────────────────────────────────────
        System.out.println("\n========== ESTADÍSTICAS POR RAZA ==========");
        List<Object[]> stats = razaDAO.obtenerEstadisticasPorRaza();
        for (Object[] row : stats) {
            System.out.println("Raza: " + row[0] + " | Personajes: " + row[1]);
        }

        // ─── Raza más numerosa ────────────────────────────────────────────────
        System.out.println("\n========== RAZA MÁS NUMEROSA ==========");
        Raza masNumerosa = razaDAO.obtenerRazaMasNumerosa();
        System.out.println("Raza con más personajes: " + masNumerosa);

        // ─── Personajes con más de 500 años ──────────────────────────────────
        System.out.println("\n========== PERSONAJES CON MÁS DE 500 AÑOS ==========");
        List<Personaje> antiguos = personajeDAO.buscarPersonajesAntiguos(500);
        antiguos.forEach(System.out::println);

        // ─── Buscar por arma ─────────────────────────────────────────────────
        System.out.println("\n========== PERSONAJES QUE USAN 'Dardo' ==========");
        List<Personaje> conDardo = personajeDAO.buscarPorArma("Dardo");
        conDardo.forEach(System.out::println);

        // ─── Raza con personajes (Enano) ─────────────────────────────────────
        System.out.println("\n========== RAZA ENANO CON SUS PERSONAJES ==========");
        Raza enanoConPersonajes = razaDAO.obtenerConPersonajes(enano.getId());
        System.out.println(enanoConPersonajes);
        enanoConPersonajes.getPersonajes().forEach(p -> System.out.println("  -> " + p.getNombre()));

        sessionFactory.close();
        System.out.println("\n========== FIN DEL PROGRAMA ==========");
    }
}
