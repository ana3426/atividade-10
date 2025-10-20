package atividade10;

import java.util.Scanner;

public class exercicio_06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int NUMERO_DE_MATERIAIS = 50;
        double[] consumoMensal = new double[NUMERO_DE_MATERIAIS];
        System.out.println("Por favor, insira o consumo mensal para 50 tipos de materiais:");
        for (int i = 0; i < NUMERO_DE_MATERIAIS; i++) {
            System.out.print("Consumo do material " + (i + 1) + ": ");
            consumoMensal[i] = sc.nextDouble();
        }
        sc.close();
        double somaConsumo = 0;
        for (int i = 0; i < NUMERO_DE_MATERIAIS; i++) {
            somaConsumo += consumoMensal[i];
        }
        double mediaConsumo = somaConsumo / NUMERO_DE_MATERIAIS;
        System.out.println("\nConsumo de materiais: " + java.util.Arrays.toString(consumoMensal));
        System.out.println("Média do consumo: " + mediaConsumo);
    }
}
