package com.oakdev.cinema.infrastructure.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_filmes")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FilmesModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    private String nome;
    @Column
    private String classificacao;
    @Column
    private String genero;

    @ManyToOne
    @JoinColumn(name = "diretor_id")
    private DiretorModel diretor;
}
