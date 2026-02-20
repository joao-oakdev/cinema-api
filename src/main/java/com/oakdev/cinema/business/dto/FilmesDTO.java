package com.oakdev.cinema.business.dto;

import com.oakdev.cinema.infrastructure.model.Diretor;

public record FilmesDTO(String nome, String classificacao, String genero, Diretor diretor) {

}
