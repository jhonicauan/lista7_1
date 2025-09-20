package com.jhonicauan.lista7_1.controllers;

import com.jhonicauan.lista7_1.models.JogadorModel;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import javax.management.RuntimeErrorException;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class JogadorController {
    private JogadorModel[] jogadores = {
        new JogadorModel("João", "Atacante", 19),
        new JogadorModel("Carlos", "Zagueiro", 25),
        new JogadorModel("Lucas", "Meio-Campo", 22),
        new JogadorModel("Pedro", "Goleiro", 28),
        new JogadorModel("André", "Lateral", 24),
        new JogadorModel("Felipe", "Atacante", 21),
        new JogadorModel("Thiago", "Meio-Campo", 27),
        new JogadorModel("Bruno", "Zagueiro", 26),
        new JogadorModel("Rafael", "Lateral", 23),
        new JogadorModel("Gustavo", "Atacante", 20),
        new JogadorModel("Fernando", "Goleiro", 30),
        new JogadorModel("Renato", "Meio-Campo", 29),
        new JogadorModel("Diego", "Zagueiro", 28),
        new JogadorModel("Matheus", "Lateral", 22),
        new JogadorModel("Igor", "Meio-Campo", 24),
        new JogadorModel("Henrique", "Atacante", 21),
        new JogadorModel("Henrique Novo", "Atacante", 21)
    };

    @GetMapping("/principal")
    public List<JogadorModel> getPrincipais(){
        List<JogadorModel> principais = new ArrayList<>();
        for(int i=0;i < 12;i++){
            principais.add(jogadores[i]);
        }
        return principais;
    }

    @GetMapping("/reservas")
    public List<JogadorModel> getReservas(){
        List<JogadorModel> reservas = new ArrayList<>();
        for(int i=12;i < 17;i++){
            reservas.add(jogadores[i]);
        }
        return reservas;
    }

    @PutMapping("/jogador/{posicao}")
    public List<JogadorModel> substituirJogador(@PathVariable Integer posicao){
        if(posicao > 0 && posicao < 17){
        JogadorModel jogadorSelecionado = jogadores[posicao];
        Random random = new Random();
        int pos = random.nextInt(12,17);
        JogadorModel jogadorASubstituir = jogadores[pos];
        jogadores[posicao] = jogadorASubstituir;
        jogadores[pos] = jogadorSelecionado;
        List<JogadorModel> novoTime = Arrays.asList(jogadores);
        return novoTime;
        }else{
            throw new  RuntimeException("Não existe esse jogador");
        }
    }



}
