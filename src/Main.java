// Davi Sollar - Exercício 4 - Lista 0 - Programação Modular - PUC Minas

import java.util.Scanner;

public class Main {
    static String[] uniao(String[] vetor1, String[] vetor2) {
        String[] resultado = new String[vetor1.length + vetor2.length];
        int indiceResultado = 0;

        for (String valorVetor1 : vetor1) {
            resultado[indiceResultado] = valorVetor1;
            indiceResultado++;
        }

        for (String valorVetor2 : vetor2) {
            resultado[indiceResultado] = valorVetor2;
            indiceResultado++;
            for (int i = 0; i < indiceResultado-1; i++) {
                if (valorVetor2.equals(resultado[i])){
                    indiceResultado--;
                    resultado[indiceResultado] = null;
                    i = indiceResultado;
                }
            }
        }

        return resultado;
    }

    static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite o tamanho do vetor X:");
        int n = entrada.nextInt();
        entrada.nextLine();

        String[] x = new String[n];

        System.out.println("\nDigite os valores do vetor X:");
        for (int i = 0; i < n; i++) {
            x[i] = entrada.nextLine();
        }

        System.out.println("\nDigite o tamanho do vetor Y:");
        int m = entrada.nextInt();
        entrada.nextLine();

        String[] y = new String[m];

        System.out.println("\nDigite os valores do vetor Y:");
        for (int i = 0; i < m; i++) {
            y[i] = entrada.nextLine();
        }

        String[] z = uniao(x, y);

        System.out.println("\nUnião dos vetores:");
        for (String valorUniao : z) if(valorUniao != null) System.out.println(valorUniao);
    }
}