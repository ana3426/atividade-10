package atividade10;

import java.util.Scanner;

public class exercicio_05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double consumoTotalPorHora = 0.0;
        int numeroMaquinas = 10;
        int horasNoDia = 24;
        System.out.println("Por favor, insira o consumo de energia por hora (em kWh) para cada uma das " + numeroMaquinas + " máquinas:");
        for (int i = 1; i <= numeroMaquinas; i++) {
            System.out.print("Máquina " + i + ": ");
            double consumoMaquina = scanner.nextDouble();
            consumoTotalPorHora += consumoMaquina;
        }
        scanner.close();
        double consumoTotalEm24Horas = consumoTotalPorHora * horasNoDia;
        System.out.println("\nO consumo total de energia das " + numeroMaquinas + " máquinas durante " + horasNoDia + " horas é de: " + consumoTotalEm24Horas + " kWh.");
    }
}
