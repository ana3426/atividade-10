package atividade10;

import java.util.Scanner;

public class exercicio_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o número total de testes realizados: ");
        int numTestes = sc.nextInt();
        System.out.print("Digite o critério mínimo de aprovação (0-100): ");
        int criterioAprovacao = sc.nextInt();
        int aprovadas = 0;
        for (int i = 1; i <= numTestes; i++) {
            System.out.print("Digite o resultado do teste " + i + ": ");
            int resultado = sc.nextInt();
            if (resultado >= criterioAprovacao) {
                aprovadas++;
            }
        }
        sc.close();
        if (numTestes > 0) {
            double porcentagemAprovadas = (double) aprovadas / numTestes * 100;
            System.out.printf("%nTotal de embalagens aprovadas: %.2f%%%n", porcentagemAprovadas);
        } else {
            System.out.println("Nenhum teste foi realizado.");
        }
    }
}