package me.dapostogasolina.repositories;

import java.util.ArrayList;
import java.util.List;

import me.dapostogasolina.servicos.Servicos;
import me.dapostogasolina.servicos.Solicitacao;

public class SolicitacaoRepository {
    private RepositoryImp abastecerRepository;
    private RepositoryImp lavarRapidoRepository;

    public SolicitacaoRepository() {
        this.abastecerRepository = new AbastecerRepository();
        this.lavarRapidoRepository = new LavarRapidoRepository();
    }

    public void salvarSolicitacao(Solicitacao s) {
        Servicos tipoSolicitacao = identificarServicoSolicitacao(s);

        switch (tipoSolicitacao) {
            case ABASTECER:
                abastecerRepository.salvar(s);
                break;
            case LAVAR:
                lavarRapidoRepository.salvar(s);
                break;
            default:
                break;
        }
    }

    private Servicos identificarServicoSolicitacao(Solicitacao s) {
        return s.getTipoServico();
    };

    public void excluirSolicitacao(Solicitacao s) {
        Servicos tipoSolicitacao = identificarServicoSolicitacao(s);
        
        switch (tipoSolicitacao) {
            case ABASTECER:
                abastecerRepository.excluir();
                break;
            case LAVAR:
                lavarRapidoRepository.excluir();
                break;
            default:
                break;
        }
    };

    public List<ArrayList<Solicitacao>> exibirSolicitacoes(){
        return List.of(
            this.abastecerRepository.buscar(),
            this.lavarRapidoRepository.buscar()
        );
    };
}
