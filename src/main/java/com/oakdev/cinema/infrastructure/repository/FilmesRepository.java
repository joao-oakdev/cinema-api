package com.oakdev.cinema.infrastructure.repository;

import com.oakdev.cinema.infrastructure.model.FilmesModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FilmesRepository extends JpaRepository<FilmesModel, Long> {
}
