//Faça um Programa que peça um número e então mostre a mensagem:
//O número informado foi [número].

//scanner
import java.util.Scanner;

public class Exercicio_01 {
    public static void main(String[] args) {
        //teclado
        Scanner teclado = new Scanner(System.in);

        //entrada
        System.out.print("Digite um número: ");
        int numero = teclado.nextInt();

        //saida
        System.out.println("O número digitado foi: " + numero);

        //fechar teclado
        teclado.close();
    }
}