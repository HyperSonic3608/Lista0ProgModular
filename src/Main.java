// Davi Sollar - Exercício 7 - Lista 0 - Programação Modular - PUC Minas

import java.util.Scanner;

public class Main {
    static String mesExtenso(int mes){
        switch (mes) {
            case 1: return "janeiro";
            case 2: return "fevereiro";
            case 3: return "março";
            case 4: return "abril";
            case 5: return "maio";
            case 6: return "junho";
            case 7: return "julho";
            case 8: return "agosto";
            case 9: return "setembro";
            case 10: return "outubro";
            case 11: return "novembro";
            case 12: return "dezembro";
            default: return "";
        }
    }

    static int indiceMaior(float[] vetor) {
        float maior = Float.MIN_VALUE;
        int indice = 0;

        for (int i = 0; i < vetor.length; i++) {
            if (maior < vetor[i]) {
                maior = vetor[i];
                indice = i;
            }
        }

        return indice;
    }

    static int indiceMenor(float[] vetor) {
        float menor = Float.MAX_VALUE;
        int indice = 0;

        for (int i = 0; i < vetor.length; i++) {
            if (menor > vetor[i]) {
                menor = vetor[i];
                indice = i;
            }
        }

        return indice;
    }

    static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        float[] temperaturas = new float[12];

        for (int i = 0; i < temperaturas.length; i++) {
            System.out.print("Temperatura média de " + mesExtenso(i+1) + ": ");
            temperaturas[i] = entrada.nextFloat();
        }

        System.out.println("Maior temperatura: " + mesExtenso(indiceMaior(temperaturas)+1) + " - " + temperaturas[indiceMaior(temperaturas)] + "°C");
        System.out.println("Menor temperatura: " + mesExtenso(indiceMenor(temperaturas)+1) + " - " + temperaturas[indiceMenor(temperaturas)] + "°C");
    }
}