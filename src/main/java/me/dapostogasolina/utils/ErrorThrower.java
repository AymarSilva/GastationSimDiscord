package me.dapostogasolina.utils;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

public class ErrorThrower {
    private String[] mensagem;

    public ErrorThrower(String[] msg) {
        this.mensagem = msg != null ? msg : new String[]{"Mensagem não especificada"};
    }

    public ErrorThrower() {
        this.mensagem = new String[]{"Não autorizado"};
    }

    public void naoAutorizado(SlashCommandInteractionEvent event) {
        enviarMensagem(event, "Acesso não autorizado");
    }

    public void acessoInesperado(SlashCommandInteractionEvent event) {
        enviarMensagem(event, "Acesso inesperado");
    }

    private void enviarMensagem(SlashCommandInteractionEvent event, String tipoMensagem) {
        String mensagemFormatada = formatarMensagem(mensagem, tipoMensagem);
        event.getHook().sendMessage(mensagemFormatada).queue();
    }

    private String formatarMensagem(String[] msg, String tipoMensagem) {
        StringBuilder mensagemFormatada = new StringBuilder(tipoMensagem + ": ");

        for (String item : msg) {
            mensagemFormatada.append(item).append(" ");
        }

        return mensagemFormatada.toString().trim(); // Remover o espaço extra no final
    }
}

