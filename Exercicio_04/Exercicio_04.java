//Faça um programa que peça o preço do litro da gasolina e solicite quantos litros foi vendido a determinado cliente.
//O programa deve informar quanto o cliente deverá pagar pela gasolina comprada.

//scanner
import java.util.Scanner;

public class Exercicio_04{
    public static void main(String[] args){
        //teclado
        Scanner teclado = new Scanner(System.in);

        //entrada - preco gasolina
        System.out.print("Qual é o preço da gasolina? \n");
        double precoGasolina = teclado.nextDouble();

        //entrada - litros
        System.out.print("Quantos litros você comprou?");
        double litrosGasolina = teclado.nextDouble();

        //processo
        double pagamento = precoGasolina * litrosGasolina;

        //saida
        System.out.print("Você vai pagat o total de R$" + pagamento);

        //fechar teclado
        teclado.close();
    }
}