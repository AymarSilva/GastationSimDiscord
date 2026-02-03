package me.dapostogasolina.listeners;

import java.util.ArrayList;

import org.jetbrains.annotations.NotNull;

import me.dapostogasolina.repositories.SolicitacaoRepository;
import me.dapostogasolina.servicos.Solicitacao;
import me.dapostogasolina.utils.ErrorThrower;
import me.dapostogasolina.utils.NivelDeAcesso;
import me.dapostogasolina.utils.User;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class PendenciasListener extends ListenerAdapter{
    private final SolicitacaoRepository SOLICITACAO_REPOSITORY;
    private final User USER;

    PendenciasListener(ListenerManager l, User u){
        this.USER = u;
        this.SOLICITACAO_REPOSITORY = l.getSolicitacaoRepository();
    };
    
    @Override
    public void onSlashCommandInteraction(@NotNull SlashCommandInteractionEvent event){
        if (!event.getName().equals("pendencias")) return;

        event.deferReply().queue();

        if (USER.getPerfil() != NivelDeAcesso.FRENTISTA) new ErrorThrower().naoAutorizado(event);

        String listaSolicitacoes = "";

        for (ArrayList<Solicitacao> lista : SOLICITACAO_REPOSITORY.exibirSolicitacoes()) {

            if (lista.size() > 0) {
                listaSolicitacoes += "\n"+ "Servico:\n";
            }

            for (Solicitacao solicitacao : lista) {
                listaSolicitacoes += solicitacao.toString() + "\n";
            }

        }

        event.getHook().sendMessage( listaSolicitacoes ).queue();
    };
}
