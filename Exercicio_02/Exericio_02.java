//Faça um Programa que peça dois números e imprima a soma,
//a subtração e a multiplicação do primeiro pelo segundo.

//scanner
import java.util.Scanner;

public class Exericio_02 {
    public static void main(String[] args){
        //teclado
        Scanner teclado = new Scanner(System.in);

        //entrada
        System.out.print("Escreva o primeiro número: ");
        int numero1 = teclado.nextInt();

        //entrada
        System.out.print("Escreva o segundo número: ");
        int numero2 = teclado.nextInt();

        //processo
            //soma
        int soma = numero1 + numero2;
        
            //subtracao
        int subtracao = numero1 - numero2;

            //multiplicacao
        int multiplicacao = numero1 * numero2;

        //saida
        System.out.print("A soma é: " + soma + " , a subtracao é: " + subtracao + " , a multiplicacao é: " + multiplicacao);

        //fechar teclado
        teclado.close();
    }
}
