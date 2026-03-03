package br.edu.ifsp.list02;

import java.util.Scanner;

public class Ex01 {

    public static final int TOTAL_DIAS_SEMANA = 7;

    public static void main(String[] args) {

        final int[] temperaturasDaSemana = new int[TOTAL_DIAS_SEMANA];
        final Scanner leitor = new Scanner(System.in);

        for (int indice = 0; indice < temperaturasDaSemana.length; indice++) {
            if (!leitor.hasNextInt()) {
                System.out.println("Erro");
                return;
            }
            temperaturasDaSemana[indice] = leitor.nextInt();
        }

        Ex01 programa = new Ex01();
        System.out.println(programa.compute(temperaturasDaSemana));
    }

    int compute(int[] temperaturasDaSemana) {

        if (temperaturasDaSemana == null || temperaturasDaSemana.length != TOTAL_DIAS_SEMANA) {
            throw new IllegalArgumentException("Erro");
        }

        double somaDasTemperaturas = 0;

        for (int temperaturaAtual : temperaturasDaSemana) {
            somaDasTemperaturas += temperaturaAtual;
        }

        double mediaDasTemperaturas = somaDasTemperaturas / TOTAL_DIAS_SEMANA;

        int quantidadeDiasAcimaDaMedia = 0;

        for (int temperaturaAtual : temperaturasDaSemana) {
            if (temperaturaAtual > mediaDasTemperaturas) {
                quantidadeDiasAcimaDaMedia++;
            }
        }

        return quantidadeDiasAcimaDaMedia;
    }
}