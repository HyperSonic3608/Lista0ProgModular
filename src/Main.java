// Davi Sollar - Exercício 6 - Lista 0 - Programação Modular - PUC Minas

import java.util.Scanner;

class Aluno {
    private int numero;
    private int nota;

    public Aluno(int numero){
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getNota() {
        return nota;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }

    @Override
    public String toString() {
        return "Número: " + numero + "; Nota: " + nota;
    }
}

public class Main {
    static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        char[] gabarito = new char[8];

        System.out.println("Digite o gabarito:");
        for (int i = 0; i < gabarito.length; i++) {
            System.out.print((i+1) + "ª questão: ");
            char resposta = entrada.nextLine().charAt(0);
            gabarito[i] = resposta;
        }

        Aluno[] alunos = new Aluno[10];
        int aprovados = 0;

        for (int i = 0; i < alunos.length; i++) {
            int nota = 0;

            System.out.println("Digite o número do aluno:");
            int numero = entrada.nextInt();
            entrada.nextLine();

            alunos[i] = new Aluno(numero);

            System.out.println("Digite as respostas do aluno:");
            for (int j = 0; j < gabarito.length; j++) {
                System.out.print((j+1) + "ª questão: ");
                char resposta = entrada.nextLine().charAt(0);
                if (resposta == gabarito[j]) nota++;
            }

            alunos[i].setNota(nota);
            if (nota >= 6) aprovados++;
        }

        System.out.println("Alunos:");
        for (Aluno aluno : alunos) System.out.println(aluno.toString());
        System.out.println("Porcentagem de aprovação: " + (aprovados*100/alunos.length) + "%");

    }
}