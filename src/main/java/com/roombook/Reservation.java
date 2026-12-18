package com.roombook;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reservations")
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "room_id", nullable = false)
    private Salle salle;

    @Column(nullable = false)
    private LocalDateTime debut;

    @Column(nullable = false)
    private LocalDateTime fin;

    @Column(nullable = false)
    private String description;

    public Reservation() {
    }

    public Reservation(Salle salle, LocalDateTime debut, LocalDateTime fin, String description) {
        this.salle = salle;
        this.debut = debut;
        this.fin = fin;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Salle getSalle() {
        return salle;
    }

    public void setSalle(Salle salle) {
        this.salle = salle;
    }

    public LocalDateTime getDebut() {
        return debut;
    }

    public void setDebut(LocalDateTime debut) {
        this.debut = debut;
    }

    public LocalDateTime getFin() {
        return fin;
    }

    public void setFin(LocalDateTime fin) {
        this.fin = fin;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Vérifie si cette réservation chevauche une autre réservation pour la même salle.
     * @param autre l'autre réservation
     * @return true si les deux réservations se chevauchent
     */
    public boolean chevauche(Reservation autre) {
        // BUG: ligne incorrecte pour démonstration du test
        return salle.equals(autre.salle) && !debut.isAfter(autre.fin) && autre.debut.isBefore(fin);
    }
}
