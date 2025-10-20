package atividade10;

import java.util.Scanner;

public class exercicio_03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int DIAS_NO_MES = 30;
        int producaoTotal = 0;
        for (int dia = 1; dia <= DIAS_NO_MES; dia++) {
            System.out.print("Digite a produção do dia " + dia + ": ");
            int producaoDiaria = scanner.nextInt();
            producaoTotal += producaoDiaria; // Adiciona a produção diária ao total
        }
        scanner.close();
        double mediaDiaria = (double) producaoTotal / DIAS_NO_MES;
        System.out.println("Produção total do mês: " + producaoTotal);
        System.out.printf("Média diária de produção: %.2f\n", mediaDiaria);
    }
}
