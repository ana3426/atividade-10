package atividade10;

import java.util.Scanner;

public class exercicio_09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int NUM_PRODUTOS = 10;
        int[] previsoes = new int[NUM_PRODUTOS];
        for (int i = 0; i < NUM_PRODUTOS; i++) {
            System.out.printf("Digite a previsão de demanda do produto %d: ", i + 1);
            previsoes[i] = sc.nextInt();
        }
        sc.close();
        double soma = 0;
        for (int previsao : previsoes) {
            soma += previsao;
        }
        double previsaoMedia = soma / NUM_PRODUTOS;
        System.out.printf("\nPrevisão média de vendas para os %d produtos: %.2f unidades.%n", NUM_PRODUTOS, previsaoMedia);
    }
}
