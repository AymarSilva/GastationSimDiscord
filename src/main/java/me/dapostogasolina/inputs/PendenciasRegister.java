package me.dapostogasolina.inputs;

import java.util.List;

import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

public class PendenciasRegister extends ComandoRegister{
    public PendenciasRegister() {
        super("pendencias", "Executa acoes sob servicos em aberto");
    }

    @Override
    protected List<OptionData> criarOpcoes() {
        
        OptionData typeOption = opcao("Lista os servicos em aberto", "listar", OptionType.STRING, null);

        return List.of(typeOption);
    }
}
