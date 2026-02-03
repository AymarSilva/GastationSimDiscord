package me.dapostogasolina;

import java.util.List;

import net.dv8tion.jda.api.requests.GatewayIntent;

public class AvailableGateways {
    final private List<GatewayIntent> gateways;

    public AvailableGateways(){
       gateways = List.of(
            GatewayIntent.GUILD_MESSAGES,
            GatewayIntent.MESSAGE_CONTENT
        );
    };

    public List<GatewayIntent> fetch(){
        return this.gateways;
    };
}
