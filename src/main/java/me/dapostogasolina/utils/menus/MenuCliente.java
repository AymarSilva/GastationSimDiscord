package me.dapostogasolina.utils.menus;

import java.awt.Color;

public class MenuCliente extends MenuBot{
    @Override
    protected void configurar() {
        embed.setTitle("⛽ Setor de compras");
        embed.setDescription("Comandos disponíveis:");
        embed.addField("/servicos", "Escolhe entre um dos servicos.", false);
        embed.setFooter("Nivel de acesso: CLIENTE");
    }

    @Override
        protected void setColorByNivelAcesso(){
            embed.setColor(Color.YELLOW);
        };
}
