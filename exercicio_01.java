package atividade10;

import java.util.Random;
import java.util.Scanner;

public class exercicio_01 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int numeroMaquinas = 100;
        int[] eficiencias = new int[numeroMaquinas];
        Random random = new Random();
        int somaEficiencias = 0;
        System.out.println("Eficiência das 100 máquinas:");
        for (int i = 0; i < numeroMaquinas; i++) {
            eficiencias[i] = random.nextInt(101);
            somaEficiencias += eficiencias[i];
            System.out.print(eficiencias[i] + " ");
        }
        System.out.println();
        double mediaEficiencia = (double) somaEficiencias / numeroMaquinas;
        System.out.printf("Média de eficiência: %.2f%%\n", mediaEficiencia);
    }
}
