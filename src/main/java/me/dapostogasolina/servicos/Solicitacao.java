package me.dapostogasolina.servicos;

import java.time.LocalDateTime;

import me.dapostogasolina.utils.Data;
import me.dapostogasolina.utils.NivelDeAcesso;

public class Solicitacao {
    private final Servicos tipoServico;
    private final NivelDeAcesso solicitador;
    private final Data data;

    public Solicitacao(Servicos tipoServico, NivelDeAcesso solicitador) {
        this.tipoServico = tipoServico;
        this.solicitador = solicitador;
        this.data = new Data( LocalDateTime.now() );
    }

    public Servicos getTipoServico() {
        return tipoServico;
    }

    public NivelDeAcesso getSolicitador() {
        return solicitador;
    }

    public Data getData(){
        return data;
    };

    @Override
    public String toString() {
        return "Solicitacao - tipo: "+tipoServico+" solicitador: "+solicitador+" data: "+data.obterData()+" "+data.obterHora();
    }
}

