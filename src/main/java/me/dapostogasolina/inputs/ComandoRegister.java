package me.dapostogasolina.inputs;

import java.util.List;
import java.util.Map;

import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.CommandData;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;
import net.dv8tion.jda.api.interactions.commands.build.SlashCommandData;

public abstract class ComandoRegister {
    private SlashCommandData comando;

    public ComandoRegister(String nomeComando, String descComando) {
        this.comando = comando(nomeComando, descComando);
    }

    private SlashCommandData comando(String nome, String descricao){
        return Commands.slash(nome,descricao);
    };

    protected void adicionarOpcoes(List<OptionData> opcoes) {
        for (OptionData op : opcoes) {
            comando.addOptions(op);
        }
    }

    protected OptionData opcao(String desc, String nome, OptionType tipo, Map<String, String> choices) {
        OptionData option = new OptionData(tipo, nome, desc);
        
        if (choices != null) {
            for (Map.Entry<String, String> entry : choices.entrySet()) {
                option.addChoice(entry.getKey(), entry.getValue());
            }
        }
        return option;
    }

    public CommandData getComando() {
        return comando;
    }

    protected abstract List<OptionData> criarOpcoes();
}
