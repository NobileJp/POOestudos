package br.edu.ifsp.list01;
import java.util.Locale;
import java.util.Scanner;

/*
    A avenida principal da cidade de Algoritmopolis possui limite de velocidade de L km/h.
    Se o motorista ultrapassar essa velocidade, é aplicado uma multa de R$ M, mais R$ A
    por cada km acima do limite. Faça um programa que leia o limite L, o valor da multa M,
    o valor adicional A e a velocidade V captada pelo radar e informe o valor total da multa.
    Considere L e V sempre como números inteiros. Apresente a resposta com duas casas decimais.

    Exemplos de entrada e saída:
    Entrada	    Saída
    60          200.00
    150.00
    10.00
    65

    Entrada	    Saída
    60          0.00
    150.00
    10.00
    50
*/

public class Ex05 {

    public static void main(String[] args) {
        //Leia o input
        //Crie uma variável do tipo deste arquivo. Exemplo: Ex02 ex = new Ex02();
        //Escreva o resultado da chamada do método compute() aqui
        Scanner scanner = new Scanner(System.in);

        int limiteDeVelocidade = scanner.nextInt();
        double valorMulta = scanner.nextDouble();
        double valorPorKm = scanner.nextDouble();
        int velocidadeAtual = scanner.nextInt();

        Ex05 computar = new Ex05();
        System.out.println(computar.compute(limiteDeVelocidade, valorMulta, valorPorKm, velocidadeAtual));
    }

    String compute(int limiteDeVelocidade, double valorMulta, double valorPorKm, int velocidadeAtual) {
        double totalMulta =  0.0;
        //put your logic here
        if (velocidadeAtual>limiteDeVelocidade){
            int kmExcedidos = velocidadeAtual - limiteDeVelocidade;
            totalMulta = valorMulta + (kmExcedidos * valorPorKm);
        }
        return String.format(Locale.US, "%.2f", totalMulta);
    }
}
