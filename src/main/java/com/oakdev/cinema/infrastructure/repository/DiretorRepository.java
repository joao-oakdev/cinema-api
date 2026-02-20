package com.oakdev.cinema.infrastructure.repository;

import com.oakdev.cinema.infrastructure.model.Diretor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DiretorRepository extends JpaRepository<Diretor, Long> {
}
