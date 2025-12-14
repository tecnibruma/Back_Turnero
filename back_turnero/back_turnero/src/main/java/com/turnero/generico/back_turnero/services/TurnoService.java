package com.turnero.generico.back_turnero.services;

import com.turnero.generico.back_turnero.entity.Turno;
import com.turnero.generico.back_turnero.entity.BloqueoHorario;
import com.turnero.generico.back_turnero.repository.TurnoRepository;
import com.turnero.generico.back_turnero.repository.BloqueoHorarioRepository;
import org.springframework.stereotype.Service;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class TurnoService {

    private static final int DURACION_TURNO_MINUTOS = 30; // Duración fija de 30 minutos

    private final TurnoRepository turnoRepository;
    private final BloqueoHorarioRepository bloqueoRepository;

    public TurnoService(TurnoRepository turnoRepository, BloqueoHorarioRepository bloqueoRepository) {
        this.turnoRepository = turnoRepository;
        this.bloqueoRepository = bloqueoRepository;
    }

    // --- 1. Lógica para obtener turnos disponibles ---
    public List<LocalTime> obtenerTurnosDisponibles(LocalDate fecha) {
        List<LocalTime> turnosDisponibles = new ArrayList<>();
        DayOfWeek diaSemana = fecha.getDayOfWeek();

        // 1. Obtener los horarios de atención para ese día
        List<BloqueoHorario> horariosDia = bloqueoRepository.findAll().stream()
                .filter(b -> b.getDiaSemana() == diaSemana)
                .toList();

        // 2. Si no hay horario definido, no hay turnos
        if (horariosDia.isEmpty()) {
            return turnosDisponibles;
        }

        // 3. Obtener los turnos ya reservados para ese día
        List<Turno> turnosReservados = turnoRepository.findByFecha(fecha); // Necesitamos añadir este método

        // 4. Iterar sobre cada bloque horario (ej. 9:00 a 13:00)
        for (BloqueoHorario bloqueo : horariosDia) {
            LocalTime horaActual = bloqueo.getHoraInicio();
            LocalTime horaFin = bloqueo.getHoraFin();

            while (horaActual.isBefore(horaFin)) {
                LocalTime finTurno = horaActual.plusMinutes(DURACION_TURNO_MINUTOS);

                if (finTurno.isAfter(horaFin)) {
                    break; // El turno se sale del horario de fin
                }

                // Verificar si este intervalo de turno se solapa con algún turno ya reservado
                boolean estaDisponible = true;
                for (Turno reservado : turnosReservados) {
                    LocalTime reservadoFin = reservado.getHoraInicio().plusMinutes(reservado.getDuracionMinutos());

                    // Solapamiento: (A inicio < B fin) AND (A fin > B inicio)
                    if (horaActual.isBefore(reservadoFin) && finTurno.isAfter(reservado.getHoraInicio())) {
                        estaDisponible = false;
                        break;
                    }
                }

                if (estaDisponible) {
                    turnosDisponibles.add(horaActual);
                }

                horaActual = horaActual.plusMinutes(DURACION_TURNO_MINUTOS);
            }
        }
        return turnosDisponibles;
    }

    // --- 2. Lógica para reservar un turno ---
    public Turno reservarTurno(Turno nuevoTurno) {
        // Validación 1: Verificar disponibilidad antes de reservar
        List<LocalTime> disponibles = obtenerTurnosDisponibles(nuevoTurno.getFecha());

        if (!disponibles.contains(nuevoTurno.getHoraInicio())) {
            throw new IllegalArgumentException("El turno en " + nuevoTurno.getFecha() + " a las "
                    + nuevoTurno.getHoraInicio() + " no está disponible.");
        }

        // Validación 2: Asegurar la duración
        nuevoTurno.setDuracionMinutos(DURACION_TURNO_MINUTOS);

        // Guardar y retornar el turno
        return turnoRepository.save(nuevoTurno);
    }
}
