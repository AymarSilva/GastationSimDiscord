package me.dapostogasolina.listeners;

import org.jetbrains.annotations.NotNull;

import me.dapostogasolina.utils.NivelDeAcesso;
import me.dapostogasolina.utils.User;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class LoginListener extends ListenerAdapter{
    private User user;

    public LoginListener(User u){
        this.user = u;
    };
    @Override
    public void onSlashCommandInteraction(@NotNull SlashCommandInteractionEvent event) {
        if (!event.getName().equals("login")) return;

        event.deferReply().queue();

        NivelDeAcesso perfil = getPerfil(event);
        user.setPerfil(perfil);
        
        event.getHook().sendMessage("Logou como: " + perfil).queue();
    }

    private NivelDeAcesso getPerfil(SlashCommandInteractionEvent event){
        String perfilStr = event.getOption("perfil").getAsString();
        return NivelDeAcesso.valueOf( perfilStr );
    };
}
