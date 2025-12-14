package com.turnero.generico.back_turnero.config;

import com.turnero.generico.back_turnero.entity.BloqueoHorario;
import com.turnero.generico.back_turnero.repository.BloqueoHorarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.Arrays; // <-- Importación necesaria
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initDatabase(BloqueoHorarioRepository repository) {
        return args -> {
            // 1. Horario de Lunes a Viernes: 9:00 a 17:00
            LocalTime inicio = LocalTime.of(9, 0);
            LocalTime fin = LocalTime.of(17, 0);

            // 2. Definir los días de la semana
            List<DayOfWeek> diasLaborables = Arrays.asList(
                    DayOfWeek.MONDAY,
                    DayOfWeek.TUESDAY,
                    DayOfWeek.WEDNESDAY,
                    DayOfWeek.THURSDAY,
                    DayOfWeek.FRIDAY);

            // 3. Crear y guardar los bloques en la base de datos
            for (DayOfWeek dia : diasLaborables) {
                BloqueoHorario bloqueo = new BloqueoHorario();
                bloqueo.setDiaSemana(dia);
                bloqueo.setHoraInicio(inicio);
                bloqueo.setHoraFin(fin);
                repository.save(bloqueo);
            }
            System.out.println("Base de datos inicializada con horarios de Lunes a Viernes (9:00 a 17:00).");
        };
    }
}