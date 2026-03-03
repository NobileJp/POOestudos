package br.edu.ifsp.list01;
import java.util.Scanner;

public class Ex10 {
    public static void main(String[] arg) {
        Scanner scanner = new Scanner(System.in);

        int posicao1 = scanner.nextInt();
        int distanciaDeSalto1 = scanner.nextInt();
        int posicao2 = scanner.nextInt();
        int distanciaDeSalto2 = scanner.nextInt();

        Ex10 computar = new Ex10();
        System.out.println(computar.compute(posicao1, distanciaDeSalto1, posicao2, distanciaDeSalto2));
    }

    String compute(int posicao1, int distanciaDeSalto1, int posicao2, int distanciaDeSalto2) {

        if (distanciaDeSalto1 == distanciaDeSalto2) {
            if (posicao1 == posicao2) {
                return ("SIM");
            } else {
                return ("NAO");
            }
        }
        int numerador = posicao2 - posicao1;
        int denominador = distanciaDeSalto1 - distanciaDeSalto2;
        if (numerador % denominador == 0 && numerador / denominador >= 0) {
            return ("SIM");
        }
        return "NAO";
    }}