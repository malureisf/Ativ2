import java.util.Scanner;

public class Ativ23{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] tempos = new double[8];
        double soma = 0;

        // Entrada de dados
        for (int i = 0; i < tempos.length; i++) {
            System.out.print("Digite o tempo da volta " + (i + 1) + " (em segundos): ");
            tempos[i] = sc.nextDouble();
            soma += tempos[i];
        }

        double media = soma / tempos.length;

        double melhorTempo = tempos[0];
        double piorTempo = tempos[0];
        int voltasAbaixoMedia = 0;

        // Análise
        for (int i = 0; i < tempos.length; i++) {
            if (tempos[i] < melhorTempo) {
                melhorTempo = tempos[i];
            }

            if (tempos[i] > piorTempo) {
                piorTempo = tempos[i];
            }

            if (tempos[i] < media) {
                voltasAbaixoMedia++;
            }

            // Bônus de performance
            if (tempos[i] < 60) {
                System.out.println("Bônus de Performance alcançado na volta " + (i + 1));
            }
        }

        // Resultados
        System.out.println("\nMelhor tempo: " + melhorTempo);
        System.out.println("Pior tempo: " + piorTempo);
        System.out.println("Voltas abaixo da média: " + voltasAbaixoMedia);
        System.out.println("Média geral: " + media);

        sc.close();
    }
}