package com.oakdev.cinema.business.mapper;

import com.oakdev.cinema.business.dto.FilmesDTO;
import com.oakdev.cinema.infrastructure.model.Filmes;

public class FilmesMapper {

    public Filmes paraFilmes(FilmesDTO dto) {
        return Filmes.builder()
                .nome(dto.nome())
                .classificacao(dto.classificacao())
                .genero(dto.genero())
                .diretor(dto.diretor())
                .build();
    }

    public FilmesDTO paraFilmesDTO(Filmes entity) {
        return new FilmesDTO(
                entity.getNome(),
                entity.getClassificacao(),
                entity.getGenero(),
                entity.getDiretor()
        );
    }
}
