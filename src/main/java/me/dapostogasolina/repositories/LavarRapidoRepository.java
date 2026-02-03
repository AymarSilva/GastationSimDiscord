package me.dapostogasolina.repositories;

import java.util.ArrayList;

import me.dapostogasolina.servicos.Solicitacao;

public class LavarRapidoRepository implements RepositoryImp{
    private ArrayList<Solicitacao> repository;

    public LavarRapidoRepository(){
        this.repository = new ArrayList<>();
    };

    @Override
    public ArrayList<Solicitacao> buscar(){
        return repository;
    };
    
    @Override
    public void salvar(Solicitacao lavagem){
        repository.add(lavagem);
    };

    @Override
    public void excluir(){
        repository.remove(0);
    };
}
