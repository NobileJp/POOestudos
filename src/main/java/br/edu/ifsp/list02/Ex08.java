package br.edu.ifsp.list02;

import java.util.Scanner;

/*
    Todos os Natais o Papai Noel se prepara para embarcar em seu trenó todos os N presentes a serem entregues.
    A área em que os presentes ficam no trenó pode ser dividida em dois lados: o lado A e o lado B. Para que o trenó
    fique equilibrado, a diferença da soma dos pesos dos presentes que estão no lado A e no lado B não pode ser maior
    que 5kg.

    Você recebeu a tarefa de ajudar o Papai Noel este ano. Dados N presentes, você deve descobrir se existe uma
    maneira de dividi-los nos lados A e B, de tal forma que o trenó nunca fique desequilibrado.

    Faça um programa que leia o número de presentes N que o Papai Noel deve entregar. Após isso, leia N números
    inteiros P, representando o peso de cada presente. Os presentes devem ser alocados um por vez, na ordem em que
    são lidos, e em nenhum momento o trenó deve ficar desequilibrado. Seu programa deve imprimir "S" se for possível
    equilibrar todos os presentes no trenó e "N" caso contrário.
 */
public class Ex08 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] pesos = new int[n];

        for (int i = 0; i < n; i++)
            pesos[i] = scanner.nextInt();

        Ex08 ex = new Ex08();
        System.out.println(ex.compute(pesos));
    }

    String compute(int[] giftsWeights) {

        if (giftsWeights == null)
            return "N";

        return podeDistribuir(giftsWeights, 0, 0, 0) ? "S" : "N";
    }

    private boolean podeDistribuir(int[] pesos, int indice, int somaA, int somaB) {

        if (Math.abs(somaA - somaB) > 5)
            return false;

        if (indice == pesos.length)
            return true;

        int pesoAtual = pesos[indice];

        if (podeDistribuir(pesos, indice + 1, somaA + pesoAtual, somaB))
            return true;

        if (podeDistribuir(pesos, indice + 1, somaA, somaB + pesoAtual))
            return true;

        return false;
    }
}