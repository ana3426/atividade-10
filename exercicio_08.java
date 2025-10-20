package atividade10;

import java.util.Scanner;

public class exercicio_08 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int totalHoras = 0;
        System.out.print("Digite o número de máquinas para o cálculo: ");
        int numMaquinas = sc.nextInt();
        System.out.println("Digite o tempo de operação (horas) de cada máquina:");
        for (int i = 1; i <= numMaquinas; i++) {
            System.out.print("Máquina " + i + ": ");
            int tempoOperacao = sc.nextInt();
            totalHoras += tempoOperacao;
        }
        sc.close();
        System.out.println("\nTempo total de operação de todas as máquinas durante o ano: " + totalHoras + " horas.");
    }
}
