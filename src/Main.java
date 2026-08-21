// Davi Sollar - Exercício 3 - Lista 0 - Programação Modular - PUC Minas

import java.util.Scanner;

public class Main {
    static String[] intersecao(String[] vetor1, String[] vetor2) {
        String[] resultado = new String[vetor1.length > vetor2.length ? vetor1.length : vetor2.length];
        int indiceResultado = 0;

        for (int i = 0; i < vetor1.length; i++) {
            for (int j = 0; j < vetor2.length; j++) {
                if (vetor1[i].equals(vetor2[j])) {
                    resultado[indiceResultado] = vetor1[i];
                    indiceResultado++;
                    j = vetor2.length;
                }
            }
        }

        return resultado;
    }

    static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite o número de alunos:");
        int n = entrada.nextInt();
        entrada.nextLine();

        String[] modular = new String[n];
        String[] calculo = new String[n];

        System.out.println("\nDigite o número de matrícula dos alunos de Programação Modular:");
        for (int i = 0; i < n; i++) {
            modular[i] = entrada.nextLine();
        }

        System.out.println("\nDigite o número de matrícula dos alunos de Cálculo:");
        for (int i = 0; i < n; i++) {
            calculo[i] = entrada.nextLine();
        }

        String[] intersecao = intersecao(modular, calculo);

        System.out.println("\nAlunos matriculados nas duas turmas:");
        for (String matricula : intersecao) if(matricula != null) System.out.println(matricula);
    }
}