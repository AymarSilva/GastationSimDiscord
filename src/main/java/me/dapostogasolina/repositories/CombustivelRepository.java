package me.dapostogasolina.repositories;

import java.util.ArrayList;

import me.dapostogasolina.servicos.AbastecerVeiculo.Combustivel;

public class CombustivelRepository{
    private ArrayList<Combustivel> combustiveis;

    public CombustivelRepository(){
        combustiveis = new ArrayList<>();
    };

    public ArrayList<Combustivel> buscar(){
        return combustiveis;
    };
    
    public void salvar(Combustivel combustivel){
        combustiveis.add(combustivel);
    };
}
