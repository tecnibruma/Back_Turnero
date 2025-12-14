package com.turnero.generico.back_turnero.controller;

import com.turnero.generico.back_turnero.entity.Turno;
import com.turnero.generico.back_turnero.services.TurnoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/turnos") // Ruta base para todos los endpoints de este controlador
@CrossOrigin(origins = "http://localhost:5173") // Permite la conexión desde el frontend (Vite/React)
public class TurnoController {

    private final TurnoService turnoService;

    // Inyección de dependencias del servicio
    public TurnoController(TurnoService turnoService) {
        this.turnoService = turnoService;
    }

    /**
     * Endpoint para obtener los horarios disponibles en una fecha específica.
     * GET /api/turnos/disponibilidad?fecha=AAAA-MM-DD
     */
    @GetMapping("/disponibilidad")
    public ResponseEntity<List<LocalTime>> obtenerDisponibilidad(@RequestParam LocalDate fecha) {
        List<LocalTime> disponibles = turnoService.obtenerTurnosDisponibles(fecha);
        return ResponseEntity.ok(disponibles);
    }

    /**
     * Endpoint para reservar un nuevo turno.
     * POST /api/turnos/reservar
     */
    @PostMapping("/reservar")
    public ResponseEntity<?> reservarTurno(@RequestBody Turno turno) {
        try {
            Turno turnoReservado = turnoService.reservarTurno(turno);
            return new ResponseEntity<>(turnoReservado, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            // Manejar la excepción si el turno ya está ocupado o fuera de horario
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
}
