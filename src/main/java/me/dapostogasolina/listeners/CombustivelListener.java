package me.dapostogasolina.listeners;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

import org.jetbrains.annotations.NotNull;

import me.dapostogasolina.repositories.CombustivelRepository;
import me.dapostogasolina.servicos.AbastecerVeiculo.Combustivel;
import me.dapostogasolina.utils.ErrorThrower;
import me.dapostogasolina.utils.NivelDeAcesso;
import me.dapostogasolina.utils.User;
import net.dv8tion.jda.api.entities.channel.unions.MessageChannelUnion;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class CombustivelListener extends ListenerAdapter {

    private final CombustivelRepository COMBUSTIVEL_REPOSITORY;
    private final User user;

    private final Map<Integer, Consumer<MessageReceivedEvent>> etapas = new HashMap<>();
    private Combustivel combustivel;

    private boolean emAndamento = false;
    private int etapa = 0;

    public CombustivelListener(ListenerManager l, User u) {
        this.COMBUSTIVEL_REPOSITORY = l.getCombustivelRepository();
        this.user = u;
        inicializarEtapas();
    }

    private void inicializarEtapas() {

        // ETAPA 1 → perguntar nome
        etapas.put(1, e -> {
            enviarMensagemCanal(e.getChannel(), "Insira o nome do combustível:");
            proximaEtapa();
        });

        // ETAPA 2 → ler nome e perguntar preço
        etapas.put(2, e -> {
            combustivel.setNome(inputUsuario(e));
            enviarMensagemCanal(e.getChannel(), "Insira o preço do combustível:");
            proximaEtapa();
        });

        // ETAPA 3 → ler preço e perguntar quantidade
        etapas.put(3, e -> {
            try {
                combustivel.setPreco(Double.parseDouble(inputUsuario(e)));
            } catch (Exception ex) {
                enviarMensagemCanal(e.getChannel(), "Preço inválido, tente novamente:");
                return;
            }
            enviarMensagemCanal(e.getChannel(), "Insira a quantidade inicial em estoque:");
            proximaEtapa();
        });

        // ETAPA 4 → ler qtde e salvar
        etapas.put(4, e -> {
            try {
                combustivel.setEstoque(Double.parseDouble(inputUsuario(e)));
            } catch (Exception ex) {
                enviarMensagemCanal(e.getChannel(), "Quantidade inválida, tente novamente:");
                return;
            }

            COMBUSTIVEL_REPOSITORY.salvar(combustivel);
            enviarMensagemCanal(e.getChannel(), "Combustível salvo com sucesso!");
            emAndamento = false;
            proximaEtapa();
        });
    }

    private void enviarMensagemCanal(MessageChannelUnion c, String p) {
        c.sendMessage(p).queue();
    };

    private void proximaEtapa() {
        if (etapa > 3) {

            etapa = 0;
            return;
            
        };
        etapa++;
    };

    private String inputUsuario(MessageReceivedEvent e) {
        return e.getMessage().getContentRaw();
    };

    @Override
    public void onSlashCommandInteraction(@NotNull SlashCommandInteractionEvent event) {

        if (!event.getName().equals("combustivel")) return;

        if (user.getPerfil() != NivelDeAcesso.GERENTE) new ErrorThrower().naoAutorizado(event);

        event.deferReply().queue();

        String acao = getEventoServico(event);

        switch (acao) {

            case "listar":
                acaoListar(event);
                break;

            case "adicionar":
                acaoAdicionar(event);
                break;

            default:
                new ErrorThrower( new String[] { "acao nao reconhecida" })
                    .acessoInesperado(event);
                break;
        }

    }

    private String getEventoServico(SlashCommandInteractionEvent event) {
        return event.getOption("acao").getAsString();
    };

    private void acaoListar(SlashCommandInteractionEvent e) {
        String listaCombustiveis = "";

        for (Combustivel comb : COMBUSTIVEL_REPOSITORY.buscar()) {
            listaCombustiveis += comb.toString() + "\n";
        };

        e.getHook().sendMessage(listaCombustiveis).queue();
    };

    private void acaoAdicionar(SlashCommandInteractionEvent e) {
        combustivel = new Combustivel();
        emAndamento = true;
        proximaEtapa();

        e.getHook().sendMessage(
                "Vamos adicionar um novo combustível! \n" +
                        "Digite qualquer tecla para comecar")
                .queue();
    };

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {

        if (!emAndamento || event.getAuthor().isBot())
            return;

        Consumer<MessageReceivedEvent> funcao = etapas.get(etapa);

        funcao.accept(event);
    }
}
