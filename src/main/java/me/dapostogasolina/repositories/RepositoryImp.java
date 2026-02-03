package me.dapostogasolina.repositories;

import java.util.ArrayList;

import me.dapostogasolina.servicos.Solicitacao;

public interface RepositoryImp {
    
    void excluir();
    void salvar(Solicitacao servico);
    ArrayList<Solicitacao> buscar();
}
