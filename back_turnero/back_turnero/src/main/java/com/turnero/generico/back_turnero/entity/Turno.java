package com.turnero.generico.back_turnero.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Data
public class Turno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fecha;
    private LocalTime horaInicio;

    // Asumimos una duración fija para todos los turnos por ahora
    private int duracionMinutos;

    // Datos del cliente
    private String nombreCliente;
    private String emailCliente;
}