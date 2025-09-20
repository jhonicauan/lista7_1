package com.jhonicauan.lista7_1.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JogadorModel {
    private String name;
    private String posicao;
    private Integer idade;

}
