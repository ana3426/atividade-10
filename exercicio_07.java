package atividade10;

import java.util.Scanner;

public class exercicio_07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o número total de soldagens: ");
        int numSoldagens = sc.nextInt();
        System.out.print("Digite o limite de tempo (minutos): ");
        int limiteDeTempo = sc.nextInt();
        int[] temposDeSoldagem = new int[numSoldagens];
        int somaTempos = 0;
        boolean excedeuLimite = false;
        for (int i = 0; i < numSoldagens; i++) {
            System.out.print("Digite o tempo da soldagem " + (i + 1) + " (minutos): ");
            temposDeSoldagem[i] = sc.nextInt();
            somaTempos += temposDeSoldagem[i];
            if (temposDeSoldagem[i] > limiteDeTempo) {
                excedeuLimite = true;
            }
        }
        sc.close();
        if (numSoldagens > 0) {
            double tempoMedio = (double) somaTempos / numSoldagens;
            System.out.printf("%nTempo médio de soldagem: %.2f minutos.%n", tempoMedio);
            if (excedeuLimite) {
                System.out.println("ALERTA: As seguintes soldagens excederam o limite:");
                for (int tempo : temposDeSoldagem) {
                    if (tempo > limiteDeTempo) {
                        System.out.println("- Tempo de " + tempo + " minutos.");
                    }
                }
            } else {
                System.out.println("Nenhum tempo de soldagem excedeu o limite preestabelecido.");
            }
        } else {
            System.out.println("Nenhum tempo de soldagem foi inserido.");
        }
    }
}
