import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] tabela = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P"};
        for (int i = 0; i < 15; i++) {
            int m = entrada.nextInt();
            int n = entrada.nextInt();

            if (0 > n || n > 20 || 0 > m || m > 20 || m == n) {
                System.out.println("Placar inválido!\nDigite novamente");
                i--;
                continue;
            }

            boolean primeiroGanhou = m > n;

            int pulo = 16, desvio = 14;

            if (i < 8) {
                pulo = 2;
                desvio = 0;
            }
            else if (i < 12) {
                pulo = 4;
                desvio = 8;
            }
            else if (i < 14) {
                pulo = 8;
                desvio = 12;
            }

            if (!primeiroGanhou) {
                tabela[pulo * (i-desvio)] = tabela[pulo * (i-desvio) + (pulo/2)];
            }
        }

        System.out.println(tabela[0]);
    }
}