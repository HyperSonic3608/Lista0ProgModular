// Davi Sollar - Exercício 1 - Lista 0 - Programação Modular - PUC Minas

import java.util.Scanner;

public class Main {
    static long fatorial(int numero){
        if (numero <= 1) return 1;
        else return numero * fatorial(numero-1);
    }

    static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite um número inteiro:");
        int numero = entrada.nextInt();

        if (numero >= 0) {
            long fatorial = fatorial(numero);
            System.out.println(numero + "! = " + fatorial);
        }
        else System.out.println("Não existe fatorial de número negativo!");
    }
}