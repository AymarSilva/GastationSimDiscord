package me.dapostogasolina.utils.menus;

import java.awt.Color;

public class MenuFrentista extends MenuBot{
    @Override
    protected void configurar() {
        embed.setTitle("⛽ Setor de vendas");
        embed.setDescription("Comandos disponíveis:");
        embed.addField("/servicos", "Finaliza um dos servicos.", false);
        embed.addField("/pendencias", "Processo em abertos no sistema.", false);
        embed.setFooter("Nivel de acesso: FRENTISTA");
    }

    @Override
        protected void setColorByNivelAcesso(){
            embed.setColor(Color.DARK_GRAY);
        };
}
