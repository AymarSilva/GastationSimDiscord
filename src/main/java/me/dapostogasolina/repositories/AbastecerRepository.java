package me.dapostogasolina.repositories;

import java.util.ArrayList;

import me.dapostogasolina.servicos.Solicitacao;

public class AbastecerRepository implements RepositoryImp{
    private ArrayList<Solicitacao> repository;

    public AbastecerRepository(){
        this.repository = new ArrayList<>();
    };

    @Override
    public ArrayList<Solicitacao> buscar(){
        return repository;
    };
    
    @Override
    public void salvar(Solicitacao abastecimento){
        repository.add(abastecimento);
    };

    @Override
    public void excluir(){
        repository.remove(0);
    };
}
