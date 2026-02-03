package me.dapostogasolina.utils.menus;

import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

public abstract class MenuBot {

    protected final EmbedBuilder embed;

    public MenuBot() {
        this.embed = new EmbedBuilder();
        setColorByNivelAcesso();
        configurar();
        embed.addField("/login", "Mostra os perfils disponiveis .", false);
        embed.addField("/help", "Mostra os menus disponiveis.", false);
    }

    protected abstract void configurar();

    protected abstract void setColorByNivelAcesso();

    public EmbedBuilder getMenu() {
        return this.embed;
    }

    public void enviar(SlashCommandInteractionEvent event) {
        event.replyEmbeds(embed.build()).queue();
    }
}

