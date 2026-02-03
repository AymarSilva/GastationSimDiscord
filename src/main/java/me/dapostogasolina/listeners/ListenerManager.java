package me.dapostogasolina.listeners;

import me.dapostogasolina.inputs.ComandoRegister;
import me.dapostogasolina.inputs.CombustivelRegister;
import me.dapostogasolina.inputs.HelperComandoRegister;
import me.dapostogasolina.inputs.LoginComandoRegister;
import me.dapostogasolina.inputs.PendenciasRegister;
import me.dapostogasolina.inputs.ServicoRegister;
import me.dapostogasolina.repositories.CombustivelRepository;
import me.dapostogasolina.repositories.SolicitacaoRepository;
import me.dapostogasolina.utils.User;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.events.session.ReadyEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class ListenerManager extends ListenerAdapter {
    private final User user;

    private final ComandoRegister LOGIN = new LoginComandoRegister();
    private final ComandoRegister HELPER = new HelperComandoRegister();
    private final ComandoRegister SERVICES = new ServicoRegister();
    private final ComandoRegister PENDENCIAS = new PendenciasRegister();
    private final ComandoRegister COMBUSTIVEIS = new CombustivelRegister();

    private final SolicitacaoRepository SOLICITACAO_REPOSITORY = new SolicitacaoRepository();
    private final CombustivelRepository COMBUSTIVEL_REPOSITORY = new CombustivelRepository();

    public ListenerManager(User u){
        this.user = u;
    }

    @Override
    public void onReady(ReadyEvent event) {
        JDA javaDiscordApplication = event.getJDA();
        adicionarComandosBarra(javaDiscordApplication);
        adicionarRespostasComandos(javaDiscordApplication);
        System.out.println("Bot online!");
    }
 
    private void adicionarComandosBarra(JDA javaDiscordApplication){
        javaDiscordApplication
        .updateCommands()
        .addCommands(
            this.LOGIN.getComando(),
            this.HELPER.getComando(),
            this.SERVICES.getComando(),
            this.PENDENCIAS.getComando(),
            this.COMBUSTIVEIS.getComando()
        ).queue();
    };

    private void adicionarRespostasComandos(JDA javaDiscordApplication){
        javaDiscordApplication.addEventListener(
            new HelperListener(user),
            new LoginListener(user),
            new ServicoListener(this, user),
            new PendenciasListener(this, user),
            new CombustivelListener(this, user)
        );
    };
        
    public SolicitacaoRepository getSolicitacaoRepository(){
        return this.SOLICITACAO_REPOSITORY;
    };

    public CombustivelRepository getCombustivelRepository(){
        return this.COMBUSTIVEL_REPOSITORY;
    };
}
