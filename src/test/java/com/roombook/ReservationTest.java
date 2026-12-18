package com.roombook;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class ReservationTest {
    private Salle salle1;
    private Salle salle2;

    @BeforeEach
    public void setUp() {
        salle1 = new Salle("Salle A", 20);
        salle1.setId(1L);
        salle2 = new Salle("Salle B", 30);
        salle2.setId(2L);
    }

    @Test
    public void testChevauchement_ReservationsOuvertes() {
        LocalDateTime debut1 = LocalDateTime.of(2024, 1, 15, 9, 0);
        LocalDateTime fin1 = LocalDateTime.of(2024, 1, 15, 11, 0);
        Reservation res1 = new Reservation(salle1, debut1, fin1, "Réunion 1");

        LocalDateTime debut2 = LocalDateTime.of(2024, 1, 15, 10, 0);
        LocalDateTime fin2 = LocalDateTime.of(2024, 1, 15, 12, 0);
        Reservation res2 = new Reservation(salle1, debut2, fin2, "Réunion 2");

        assertTrue(res1.chevauche(res2), "Les réservations ouvertes doivent se chevaucher");
    }

    @Test
    public void testChevauchement_ReservationsAdjacentes() {
        LocalDateTime debut1 = LocalDateTime.of(2024, 1, 15, 9, 0);
        LocalDateTime fin1 = LocalDateTime.of(2024, 1, 15, 10, 0);
        Reservation res1 = new Reservation(salle1, debut1, fin1, "Réunion 1");

        LocalDateTime debut2 = LocalDateTime.of(2024, 1, 15, 10, 0);
        LocalDateTime fin2 = LocalDateTime.of(2024, 1, 15, 11, 0);
        Reservation res2 = new Reservation(salle1, debut2, fin2, "Réunion 2");

        assertFalse(res1.chevauche(res2), "Les réservations adjacentes ne doivent pas se chevaucher");
    }

    @Test
    public void testChevauchement_SallesDifferentes() {
        LocalDateTime debut = LocalDateTime.of(2024, 1, 15, 9, 0);
        LocalDateTime fin = LocalDateTime.of(2024, 1, 15, 11, 0);
        Reservation res1 = new Reservation(salle1, debut, fin, "Réunion 1");
        Reservation res2 = new Reservation(salle2, debut, fin, "Réunion 2");

        assertFalse(res1.chevauche(res2), "Les réservations dans des salles différentes ne doivent pas se chevaucher");
    }

    @Test
    public void testChevauchement_ReservationContenue() {
        LocalDateTime debut1 = LocalDateTime.of(2024, 1, 15, 9, 0);
        LocalDateTime fin1 = LocalDateTime.of(2024, 1, 15, 12, 0);
        Reservation res1 = new Reservation(salle1, debut1, fin1, "Réunion 1");

        LocalDateTime debut2 = LocalDateTime.of(2024, 1, 15, 10, 0);
        LocalDateTime fin2 = LocalDateTime.of(2024, 1, 15, 11, 0);
        Reservation res2 = new Reservation(salle1, debut2, fin2, "Réunion 2");

        assertTrue(res1.chevauche(res2), "Une réservation contenue doit se chevaucher");
    }

    @Test
    public void testChevauchement_IdentiquesCompletes() {
        LocalDateTime debut = LocalDateTime.of(2024, 1, 15, 9, 0);
        LocalDateTime fin = LocalDateTime.of(2024, 1, 15, 11, 0);
        Reservation res1 = new Reservation(salle1, debut, fin, "Réunion 1");
        Reservation res2 = new Reservation(salle1, debut, fin, "Réunion 2");

        assertTrue(res1.chevauche(res2), "Les réservations identiques doivent se chevaucher");
    }
}
