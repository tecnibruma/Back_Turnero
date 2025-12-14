package com.turnero.generico.back_turnero.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.DayOfWeek;
import java.time.LocalTime;

@Entity
@Data
public class BloqueoHorario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Día de la semana al que aplica este bloqueo (LUNES, MARTES, etc.)
    @Enumerated(EnumType.STRING)
    private DayOfWeek diaSemana; // <--- **LÍNEA CORREGIDA**

    // Hora de inicio del bloque de trabajo (ej. 09:00)
    private LocalTime horaInicio;

    // Hora de fin del bloque de trabajo (ej. 17:00)
    private LocalTime horaFin;
}