package com.turnero.generico.back_turnero.repository;

import com.turnero.generico.back_turnero.entity.Turno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate; // <-- Importar LocalDate
import java.util.List; // <-- Importar List

@Repository
public interface TurnoRepository extends JpaRepository<Turno, Long> {
    // Método que Spring crea automáticamente para encontrar turnos por fecha
    List<Turno> findByFecha(LocalDate fecha);
}
