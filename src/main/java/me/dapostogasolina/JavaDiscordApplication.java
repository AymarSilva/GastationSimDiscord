package me.dapostogasolina;

import java.util.List;

import me.dapostogasolina.listeners.ListenerManager;
import me.dapostogasolina.utils.User;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.requests.GatewayIntent;

public class JavaDiscordApplication {
    private JDA botApp;
    private User user;
    final private List<GatewayIntent> GATEWAYS;
    final private String TOKEN_BOT;

    JavaDiscordApplication(String tokenBot){
        TOKEN_BOT = tokenBot;
        GATEWAYS = new AvailableGateways().fetch();
        user = new User();
    };

    public void runApplication() throws InterruptedException{
        this.botApp = JDABuilder
        .createLight(TOKEN_BOT, GATEWAYS)
        .addEventListeners( new ListenerManager(user) )
        .build();

        this.botApp.awaitReady();
    };

}
