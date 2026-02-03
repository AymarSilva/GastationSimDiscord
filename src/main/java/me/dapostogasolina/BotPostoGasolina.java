package me.dapostogasolina;

import io.github.cdimascio.dotenv.Dotenv;

public class BotPostoGasolina {
    private final JavaDiscordApplication jda;
    private final String TOKEN;

    public BotPostoGasolina(){
        this.TOKEN = Dotenv.load().get("TOKEN_BOT");
        this.jda = new JavaDiscordApplication( this.getToken() );
    };

    public String getToken(){
        return this.TOKEN;
    };
     
    public void start() throws InterruptedException{
        this.jda.runApplication();
    };

    
}
