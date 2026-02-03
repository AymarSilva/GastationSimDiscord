package me.dapostogasolina.inputs;

import java.util.List;
import java.util.Map;

import me.dapostogasolina.servicos.Servicos;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

public class ServicoRegister extends ComandoRegister{
    public ServicoRegister() {
        super("servicos", "Lista os servicos disponiveis");
        adicionarOpcoes( criarOpcoes() );
    }

    @Override
    protected List<OptionData> criarOpcoes() {
 
        Map<String, String> servicoChoices = Map.of(
            "Abastecer", Servicos.ABASTECER.toString(),
            "Lavar", Servicos.LAVAR.toString()
        );
        
        OptionData typeOption = opcao("Escolha uma acao disponivel", "acao", OptionType.STRING, servicoChoices);

        return List.of(typeOption);
    }
}
