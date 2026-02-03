package me.dapostogasolina.inputs;

import java.util.List;

import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

public class HelperComandoRegister extends ComandoRegister{

    public HelperComandoRegister() {
        super("help", "Exibe menu de opcoes");
    }

    @Override
    protected List<OptionData> criarOpcoes() {
        
        OptionData typeOption = opcao("Escolha de opcoes", "opcoesServico", OptionType.INTEGER, null);

        return List.of(typeOption);
    }
}
