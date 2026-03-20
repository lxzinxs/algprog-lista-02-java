//Faça um Programa que peça as 4 notas bimestrais e mostre a média.

//Scanner
import java.util.Scanner;

public class Exercicio_03{
    public static void main(String[] args){
        //teclado
        Scanner teclado = new Scanner(System.in);

        //entrada
        System.out.print("Escreva as suas quatro notas bimestrais: ");
        int nota1 = teclado.nextInt();
        int nota2 = teclado.nextInt();
        int nota3 = teclado.nextInt();
        int nota4 = teclado.nextInt();

        //processo
        double media = (nota1 + nota2 + nota3 + nota4) / 4;

        //saida
        System.out.print("Sua média no semestre foi de: " + media);

        //fechar teclado
        teclado.close();
    }    
}
