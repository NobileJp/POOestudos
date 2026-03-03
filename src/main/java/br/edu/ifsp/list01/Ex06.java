package br.edu.ifsp.list01;
import java.util.Scanner;
import java.util.Locale;

public class Ex06 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double larguraParede = scanner.nextDouble();
        double alturaParede = scanner.nextDouble();
        double custoTinta = scanner.nextDouble();
        double rendimentoTinta = scanner.nextDouble();

        Ex06 computar = new Ex06();
        System.out.println(computar.compute(larguraParede, alturaParede, custoTinta, rendimentoTinta));
    }

    String compute(double larguraParede, double alturaParede, double custoTinta, double rendimentoTinta) {
        int totalLatas = 0;
        double custoTotal = 0.0;
        double areaTotal = larguraParede * alturaParede;
        while (rendimentoTinta < 1){
            rendimentoTinta *= 10;
            areaTotal *= 10;
        }
        while (areaTotal > 0) {
            areaTotal -= rendimentoTinta;
            custoTotal += custoTinta;
            totalLatas++;
        }
        return String.format(Locale.US, "%d %.2f", totalLatas, custoTotal);
    }
}