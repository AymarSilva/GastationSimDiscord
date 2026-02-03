package me.dapostogasolina.inputs;

import java.util.List;
import java.util.Map;

import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

public class CombustivelRegister extends ComandoRegister{
    public CombustivelRegister() {
        super("combustivel", "Gerenciar combustiveis");
        adicionarOpcoes( criarOpcoes() );
    }

    @Override
    protected List<OptionData> criarOpcoes() {
 
        Map<String, String> combustivelChoices = Map.of(
            "Adicionar", "adicionar",
            "Listar","listar"
        );
        
        OptionData typeOption = opcao("Lista acoes disponiveis para combustivel", "acao", OptionType.STRING, combustivelChoices);

        return List.of(typeOption);
    }
}
