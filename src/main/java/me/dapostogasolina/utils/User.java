package me.dapostogasolina.utils;

public class User {

    private NivelDeAcesso perfilAtual;

    public User(){
        this.perfilAtual = NivelDeAcesso.CLIENTE;
    };

    public void setPerfil(NivelDeAcesso perfil) {
        this.perfilAtual = perfil;
    }

    public NivelDeAcesso getPerfil() {
        return perfilAtual;
    };

}
