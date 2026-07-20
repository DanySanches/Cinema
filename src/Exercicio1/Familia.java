package Exercicio1;

public non-sealed class Familia extends Ingresso {
    public Familia(String nomeFilme, String idioma, double preco, int quantidade, String tipoIngresso) {
        super(nomeFilme, idioma, preco, quantidade, tipoIngresso);
    }

    @Override
    public double definirValorEntrada() {

        double total = getPreco() * getQuantidade();

        if (getQuantidade() > 3) {
            total = total * 0.95;
        }

        return total;

    }
}
