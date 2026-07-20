package Exercicio1;

public sealed abstract class Ingresso permits Meia, Familia{

    private String nomeFilme;
    private String idioma;
    private double preco;
    private int quantidade;
    private String tipoIngresso;

    public Ingresso(String nomeFilme, String idioma, double preco, int quantidade, String tipoIngresso) {
        this.nomeFilme = nomeFilme;
        this.idioma = idioma;
        this.preco = preco;
        this.quantidade = quantidade;
        this.tipoIngresso = tipoIngresso;
    }


    public String getNomeFilme() {
        return nomeFilme;
    }

    public void setNomeFilme(String nomeFilme) {
        this.nomeFilme = nomeFilme;
    }

    public String isDublado() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public String getTipoIngresso() {
        return tipoIngresso;
    }

    public void setTipoIngresso(String tipoIngresso) {
        this.tipoIngresso = tipoIngresso;
    }


    public void validarQuantidadeIngressos(){

        if(quantidade <= 0) {
            System.out.println("Pemitido a partir de uma unidade");
        }

    }

    public void escolhaIdioma() {
        if (idioma.equalsIgnoreCase("dublado")) {
            System.out.println("Filme dublado.");
        } else if (idioma.equalsIgnoreCase("legendado")) {
            System.out.println("Filme legendado.");
        } else {
            System.out.println("Idioma inválido.");
        }
    }

    public abstract double definirValorEntrada();


    @Override
    public String toString() {
        return "Filme: " + nomeFilme +
                "\nIdioma: " + idioma +
                "\nPreço unitário: R$ " + preco +
                "\nQuantidade: " + quantidade +
                "\nTipo de ingresso: " + tipoIngresso +
                "\nValor bruto: R$ " + (preco * quantidade) +
                "\nValor a pagar: R$ " + definirValorEntrada();
    }


}
