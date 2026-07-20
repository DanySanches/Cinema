package Exercicio1;

import java.util.Locale;
import java.util.Scanner;

public class Cinema {
    /*Crie uma hierarquia de classes para tratar os tipos de ingresso que podem ser comercializados em um cinema.
     O ingresso deve ter um valor, nome do filme e informar se é dublado ou legendado.
     A partir desse ingresso devem ser criados os tipos Meia entrada e ingresso família.
     Cada ingresso deve ter um metodo que retorna o seu valor real ( baseado no valor informado na criação do ingresso)
     para os de meia entrada o seu valor deve ser de metade do valor, para os ingressos família deve-se retornar o
     valor multiplicado pelo número de pessoas e fornecer um desconto de 5% quando o número de pessoas for maior que 3*/


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("Digite o nome do Filme: ");
        String nomeFilme = sc.nextLine();

        System.out.println("O filme é Dublado ou Legendado ");
        String idioma = sc.nextLine().toLowerCase(Locale.ROOT);

        System.out.println("Digte o valor do Ingresso:");
        double preco = sc.nextDouble();
        sc.nextLine();

        System.out.println("Digite quantidade de Ingressos: ");
        int quantidade = sc.nextInt();
        sc.nextLine();

        System.out.println("Digite o tipo do Ingress (Meia/Família)");
        String tipoIngresso = sc.nextLine().toLowerCase(Locale.ROOT);

        if(tipoIngresso.equals("meia")){
            Meia meia = new Meia(nomeFilme, idioma, preco, quantidade, "Meia");
            System.out.println(meia);
        } else if (tipoIngresso.equals("família")){
            Familia familia = new Familia(nomeFilme,idioma, preco, quantidade,"Família");
            System.out.println(familia);
        }





        sc.close();



    }


}
