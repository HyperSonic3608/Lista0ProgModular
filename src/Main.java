// Davi Sollar - Exercício 2 - Lista 0 - Programação Modular - PUC Minas

import java.util.Scanner;

public class Main {
    static int maior(int[] vetor) {
        int maior = Integer.MIN_VALUE;

        for (int numero : vetor) {
            if (maior < numero) maior = numero;
        }

        return maior;
    }

    static int menor(int[] vetor) {
        int menor = Integer.MAX_VALUE;

        for (int numero : vetor) {
            if (menor > numero) menor = numero;
        }

        return menor;
    }

    static boolean dentroDoIntervalo(int numero, int extremoMenor, int extremoMaior){
        return extremoMenor <= numero && numero <= extremoMaior;
    }

    static boolean divisivel(int dividendo, int divisor) {
        return dividendo % divisor == 0;
    }

    static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] numeros = new int[3];

        System.out.println("Digite três números inteiros:");
        for (int i = 0; i < 3; i++) {
            numeros[i] = entrada.nextInt();
        }

        int maior = maior(numeros);
        int menor = menor(numeros);
        boolean dentroDoIntervalo = dentroDoIntervalo(numeros[0], numeros[1], numeros[2]);
        boolean divisivel = divisivel(numeros[0], numeros[1]) && divisivel(numeros[0], numeros[2]);

        System.out.println("Maior: " + maior);
        System.out.println("Menor: " + menor);
        System.out.println(numeros[0] + " está dentro do intervalo [" + numeros[1] + "," + numeros[2] + "]? " + (dentroDoIntervalo ? "sim" : "não"));
        System.out.println(numeros[0] + " está fora do intervalo [" + numeros[1] + "," + numeros[2] + "]? " + (dentroDoIntervalo ? "não" : "sim"));
        System.out.println(numeros[0] + " é divisível por " + numeros[1] + " e por " + numeros[2] + "? " + (divisivel ? "sim" : "não"));
    }
}