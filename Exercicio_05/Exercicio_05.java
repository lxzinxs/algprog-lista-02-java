//Faça um programa que peça o valor de uma viagem “eurotrip” que será realizada por um grupo de amigos.
//Os brasileiros sairão com destino a três locais: 1 Alemanha, 2 Portugal e 3 Itália.
//O programa deve solicitar o preço atual de cada viagem, a quantidade de pessoas que irão nessa viagem.
//Após isso, imprimir o valor total da viagem somando a quantidade total de pessoas que visitarão todos os 03 destinos.

//Scanner
import java.util.Scanner;

public class Exercicio_05 {
    public static void main(String[] args){
        //teclado
        Scanner teclado = new Scanner(System.in);

        //entrada - valor - alemanha
        System.out.print("Qual é o preço da viagem para Alemanha? ");
        double valorAlemanha = teclado.nextDouble();

        //entrada - pessoa - alemanha
        System.out.print("Qual é a quantidade de pessoas para Alemanha? ");
        int pessoasAlemanha = teclado.nextInt();

        //entrada portugal
        System.out.print("Qual é o preco da viagem para Portugal? ");
        double valorPortugal = teclado.nextDouble();

        //entrada - pessoa - portugal
        System.out.print("Qual é a quantidade de pessoas para Portugal? ");
        int pessoasPortugal = teclado.nextInt();

        //entrada - Italia
        System.out.print("Qual é o preço da viagem para Italia? ");
        double valorItalia = teclado.nextDouble();

        //entrada - pessoa - italia
        System.out.print("Qual é a quantidade de pessoas para Italia? ");
        int pessoasItalia = teclado.nextInt();

        //processo
            //soma pessoas
        int pessoasTotais = pessoasAlemanha + pessoasItalia + pessoasPortugal;

            //valor total
            double valorTotal = (pessoasAlemanha * valorAlemanha) + (pessoasPortugal * valorPortugal) + (pessoasItalia * valorItalia);

        //saida
        System.out.print("A quantidade de pessoas que vão sera de " + pessoasTotais + " pessoas, e pagarão o total de R$" + valorTotal);

        //fechar teclado
        teclado.close();
    }   
}
