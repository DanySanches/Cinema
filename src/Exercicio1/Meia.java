package Exercicio1;

public non-sealed class Meia extends Ingresso {

    public Meia(String nomeFilme, String idioma, double preco, int quantidade, String tipoIngresso) {
        super(nomeFilme, idioma, preco, quantidade, tipoIngresso);
    }

    @Override
    public double definirValorEntrada(){

        double total  = getPreco() * getQuantidade();

        return total / 2;
    }
}
