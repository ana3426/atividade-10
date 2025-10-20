package atividade10;

import java.util.Scanner;

public class exercicio_04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalPecas = 200;
        int totalDefeituosas = 0;
        System.out.println("Informe a quantidade de peças defeituosas em cada um dos lotes:");
        for (int i = 1; i <= 10; i++) {
            System.out.print("Lote " + i + ": ");
            int defeituosasNoLote = sc.nextInt();
            totalDefeituosas += defeituosasNoLote;
        }
        double porcentagemDefeituosas = (double) totalDefeituosas / totalPecas * 100;
        System.out.println("Total de peças produzidas: " + totalPecas);
        System.out.println("Total de peças defeituosas: " + totalDefeituosas);
        System.out.printf("Porcentagem de peças defeituosas: %.2f%%\n", porcentagemDefeituosas);
    }
}
