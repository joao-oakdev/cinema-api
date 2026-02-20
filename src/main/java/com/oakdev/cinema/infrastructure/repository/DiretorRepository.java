package com.oakdev.cinema.infrastructure.repository;

import com.oakdev.cinema.infrastructure.model.DiretorModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DiretorRepository extends JpaRepository<DiretorModel, Long> {
}
