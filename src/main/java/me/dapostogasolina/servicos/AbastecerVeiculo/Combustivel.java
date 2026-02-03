package me.dapostogasolina.servicos.AbastecerVeiculo;

public class Combustivel {
    final private double qtdeMaxEstoque = 100.0;
    final private double qtdeMinEstoque = 0.0;
    private String nome;
    private double qtdeEmEstoque, preco;

    public Combustivel(){
        this.nome = "";
        this.preco = 0.0;
        this.qtdeEmEstoque = qtdeMinEstoque;
    };

    public void setPreco(double pr){
        this.preco = pr;
    };

    public double setEstoque(double est){

        if (est > 100.0){
            return this.qtdeEmEstoque = this.qtdeMaxEstoque;
        }

        return this.qtdeEmEstoque = est;

    };

    public void setNome(String novoNome){
        this.nome = novoNome.toUpperCase();;
    };

    public String nome(){
        return this.nome;
    };

    public double preco(){
        return this.preco;
    };

    public double emEstoque(){
        return this.qtdeEmEstoque;
    };

    public void incrementarEstoque(double incremento){
        double novoEstoque = this.qtdeEmEstoque += incremento;

        if(novoEstoque > qtdeMaxEstoque){
            this.qtdeEmEstoque = qtdeMaxEstoque;
        };

        this.qtdeEmEstoque = novoEstoque;
    };

    public void decrementarEstoque(double decremento){
        double novoEstoque = this.qtdeEmEstoque -= decremento;

        if(novoEstoque < qtdeMinEstoque){
            this.qtdeEmEstoque = qtdeMinEstoque;
        };

        this.qtdeEmEstoque = novoEstoque;
    };

    @Override
    public String toString() {
        return "Combustivel: " + this.nome + ", Preço p/l: " + this.preco + ", Em Estoque: " + this.emEstoque();
    }

}
