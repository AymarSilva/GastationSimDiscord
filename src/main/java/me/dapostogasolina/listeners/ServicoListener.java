package me.dapostogasolina.listeners;

import org.jetbrains.annotations.NotNull;

import me.dapostogasolina.repositories.SolicitacaoRepository;
import me.dapostogasolina.servicos.Servicos;
import me.dapostogasolina.servicos.Solicitacao;
import me.dapostogasolina.utils.ErrorThrower;
import me.dapostogasolina.utils.User;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class ServicoListener extends ListenerAdapter{
    private final SolicitacaoRepository solicitacaoRepository;
    private final User USER;

    public ServicoListener(ListenerManager l, User u){
        this.solicitacaoRepository = l.getSolicitacaoRepository();
        this.USER = u;
    };

    @Override
    public void onSlashCommandInteraction(@NotNull SlashCommandInteractionEvent event) {
        if (!event.getName().equals("servicos")) return;

        event.deferReply().queue();

        switch (USER.getPerfil()) {
            case CLIENTE:
                this.requisitarServico(event); 
                break;

            case FRENTISTA:
                this.responderServico(event);
                break;

            default:
                new ErrorThrower()
                .naoAutorizado(event);
                break;
        }
    }

    private void requisitarServico(SlashCommandInteractionEvent event){
        Servicos servicoEscolhido = getEventoServico(event);
        
        Solicitacao s = new Solicitacao(servicoEscolhido, USER.getPerfil());
        solicitacaoRepository.salvarSolicitacao(s);
        
        event.getHook().sendMessage("Solicitacao: "+servicoEscolhido+" realizada.").queue();
    };
    
    private void responderServico(SlashCommandInteractionEvent event){
        Servicos servicoEscolhido = getEventoServico(event);
        
        Solicitacao s = new Solicitacao(servicoEscolhido, USER.getPerfil());
        solicitacaoRepository.excluirSolicitacao(s);

        event.getHook().sendMessage("Solicitacao: "+servicoEscolhido+" finalizada.").queue();
    };

    private Servicos getEventoServico(SlashCommandInteractionEvent event){
        String servStr = event.getOption("acao").getAsString();
        return Servicos.valueOf(servStr);
    };
}
