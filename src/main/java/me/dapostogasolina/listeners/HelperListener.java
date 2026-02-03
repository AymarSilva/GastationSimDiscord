package me.dapostogasolina.listeners;

import org.jetbrains.annotations.NotNull;

import me.dapostogasolina.utils.ErrorThrower;
import me.dapostogasolina.utils.NivelDeAcesso;
import me.dapostogasolina.utils.User;
import me.dapostogasolina.utils.menus.MenuBot;
import me.dapostogasolina.utils.menus.MenuCliente;
import me.dapostogasolina.utils.menus.MenuFrentista;
import me.dapostogasolina.utils.menus.MenuGerente;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class HelperListener extends ListenerAdapter {
    private User user;

    public HelperListener(User u) {
        this.user = u;
    }

    @Override
    public void onSlashCommandInteraction(@NotNull SlashCommandInteractionEvent event) {
        if (!event.getName().equals("help"))
            return;

        NivelDeAcesso perfil = user.getPerfil();

        MenuBot menu;

        switch (perfil) {
            case GERENTE:
                menu = new MenuGerente();
                break;
            case FRENTISTA:
                menu = new MenuFrentista();
                break;
            case CLIENTE:
                menu = new MenuCliente();
                break;
            default:
                new ErrorThrower(new String[] { "Perfil nao disponivel: ", perfil.toString() })
                        .acessoInesperado(event);
                return;
        }

        menu.enviar(event);
    }
}
