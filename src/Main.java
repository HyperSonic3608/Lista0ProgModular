// Davi Sollar - Exercício 5 - Lista 0 - Programação Modular - PUC Minas

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int idadeMaior = 0;
        int idadeMenor = 2026;
        int individuos = 0;

        System.out.println("Digite as informações do habitante:");
        System.out.print("Idade: ");
        int idade = entrada.nextInt();
        entrada.nextLine();

        while (idade != -1) {
            System.out.print("Sexo: ");
            char sexo = entrada.nextLine().charAt(0);

            System.out.print("Cor dos olhos: ");
            String olhos = entrada.nextLine();

            System.out.print("Cor dos cabelos: ");
            String cabelos = entrada.nextLine();

            if (idade > idadeMaior) idadeMaior = idade;
            if (idade < idadeMenor) idadeMenor = idade;
            if (sexo == 'F' && idade >= 18 && idade <= 35 && olhos.equals("verdes") && cabelos.equals("louros")) individuos++;

            System.out.println("Digite as informações do habitante:");
            System.out.print("Idade: ");
            idade = entrada.nextInt();
            entrada.nextLine();
        }

        System.out.println("Maior idade entre os habitantes: " + idadeMaior);
        System.out.println("Menor idade entre os habitantes: " + idadeMenor);
        System.out.println("Quantidade de indivíduos do sexo feminino cuja idade está entre 18 e 35 anos inclusive e que tenham olhos verdes e cabelos louros: " + individuos);
    }
}