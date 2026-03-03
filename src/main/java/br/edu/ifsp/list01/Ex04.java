package br.edu.ifsp.list01;

/*
    Osmar adora chocolates e vai para a loja com N dinheiro no bolso. O preço de cada chocolate é C.
    A loja oferece um desconto: para cada M embalagens que ele dá para a loja, ele ganha um chocolate grátis.
    Quantos chocolates Osmar consegue comer? Por exemplo:

    Para N=10, C=2, M=5, ele pode comprar 5 chocolates por $10 e trocar as 5 embalagens por mais 1 chocolate,
    fazendo com que o número total de chocolates que ele pode comer seja 6.
    Faça um programa que leia inteiros N, C e M e imprima a quantidade de chocolates que Osmar pode comer.
    C e M são inteiros positivos.

    Entrada	Saída
    10      6
    2
    5
 */
import java.util.Scanner;
public class Ex04 {

    public static void main(String[] args) {
        //Leia o input
        //Crie uma variável do tipo deste arquivo. Exemplo: Ex02 ex = new Ex02();
        //Escreva o resultado da chamada do método compute() aqui
        Scanner scanner = new Scanner(System.in);

        int dinheiro = scanner.nextInt();
        int preco = scanner.nextInt();
        int embalagensNecessarias = scanner.nextInt();

        Ex04 computar = new Ex04();
        System.out.println(computar.compute(dinheiro, preco, embalagensNecessarias));
    }

    int compute(int dinheiro, int preco, int embalagensNecessarias) {
        //put your logic here
        int comprados = dinheiro/preco;
        int comidos = comprados;
        int embalagensUsadas = comprados;

        while (embalagensUsadas >= embalagensNecessarias){
            int bonus = embalagensUsadas/embalagensNecessarias;
            comidos += bonus;
            embalagensUsadas = bonus + (embalagensUsadas % embalagensNecessarias);
        }
        return comidos;
    }
}
