package me.dapostogasolina;

public class App 
{
    static BotPostoGasolina botApplication = new BotPostoGasolina();

    public static void main( String[] args ) throws InterruptedException
    {
        System.out.println("Iniciando o bot...");
        botApplication.start();
    }
}
