package br.edu.ifsp.list01;
import java.util.Scanner;
import java.util.Locale;

public class Ex07 {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int limiteKm = scanner.nextInt();
        double valorPreLimite = scanner.nextDouble();
        double valorPosLimite = scanner.nextDouble();
        double kmPercorridos = scanner.nextDouble();

        Ex07 computar = new Ex07();
        System.out.printf(Locale.US, "%.2f%n", computar.compute(limiteKm, valorPreLimite, valorPosLimite, kmPercorridos));
    }

        Double compute(int limiteKm, double valorPreLimite, double valorPosLimite, double kmPercorridos) {
            //put your logic here
            if (kmPercorridos <= limiteKm){
                return  kmPercorridos * valorPreLimite;
            } else {
                return kmPercorridos * valorPosLimite;
            }
        }
    }