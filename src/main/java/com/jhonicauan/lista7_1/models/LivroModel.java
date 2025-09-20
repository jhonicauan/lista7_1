package com.jhonicauan.lista7_1.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LivroModel {
    private String id;

    private String nome;

    private String autor;
}
