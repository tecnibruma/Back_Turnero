package com.turnero.generico.back_turnero.repository;

import com.turnero.generico.back_turnero.entity.BloqueoHorario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BloqueoHorarioRepository extends JpaRepository<BloqueoHorario, Long> {
}