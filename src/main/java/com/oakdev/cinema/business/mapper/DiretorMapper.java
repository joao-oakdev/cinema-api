package com.oakdev.cinema.business.mapper;

import com.oakdev.cinema.business.dto.DiretorDTO;
import com.oakdev.cinema.infrastructure.model.Diretor;

public class DiretorMapper {

    public Diretor paraDiretor(DiretorDTO dto) {
        return Diretor.builder()
                .nome(dto.nome())
                .build();

    }

    public DiretorDTO paraDiretorDTO(Diretor entity) {
        return new DiretorDTO(entity.getNome());


    }
}
