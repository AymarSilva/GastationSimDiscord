package me.dapostogasolina.utils.menus;

import java.awt.Color;

public class MenuGerente extends MenuBot{
    @Override
        protected void configurar() {
            embed.setTitle("📊 Setor administrativo");
            embed.setDescription("Comandos disponíveis:");
            embed.addField("/combustivel", "Gerencia combustiveis.", false);
            embed.setFooter("Nivel de acesso: GERENTE");
        }

    @Override
        protected void setColorByNivelAcesso(){
            embed.setColor(Color.RED);
        };
}
