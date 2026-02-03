package me.dapostogasolina.inputs;

import java.util.List;
import java.util.Map;

import me.dapostogasolina.utils.NivelDeAcesso;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;

public class LoginComandoRegister extends ComandoRegister{
    public LoginComandoRegister() {
        super("login", "Logue-se em um perfil");
        adicionarOpcoes( criarOpcoes() );
    }

    @Override
    protected List<OptionData> criarOpcoes() {
 
        Map<String, String> loginChoices = Map.of(
            "Gerente", NivelDeAcesso.GERENTE.toString(),
            "Frentista", NivelDeAcesso.FRENTISTA.toString() ,
            "Cliente", NivelDeAcesso.CLIENTE.toString()
        );
        
        OptionData typeOption = opcao("Escolha um tipo de perfil", "perfil", OptionType.STRING, loginChoices);

        return List.of(typeOption);
    }
}
