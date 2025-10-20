package atividade10;

import java.util.Scanner;

public class exercicio_02 {
    public static void main(String[] args) {
        int totalMinutos = 12 * 60;
        double somaTemperaturas = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Insira as temperaturas do forno a cada minuto durante 12 horas:");
        for (int minuto = 1; minuto <= totalMinutos; minuto++) {
            System.out.print("Digite a temperatura do minuto " + minuto + ": ");
            double temperatura = scanner.nextDouble();
            somaTemperaturas += temperatura;
        }
        double temperaturaMedia = somaTemperaturas / totalMinutos;
        System.out.println("A soma total das temperaturas foi: " + somaTemperaturas + "°C");
        System.out.println("A temperatura média do forno durante 12 horas de operação foi: " + temperaturaMedia + "°C");
        }
    }
