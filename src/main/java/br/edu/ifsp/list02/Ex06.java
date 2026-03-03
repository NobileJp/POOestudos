package br.edu.ifsp.list02;

import java.util.Scanner;

/*
    Faça um programa que leia um valor inteiro N. Após isso, leia dois vetores A e B de tamanho N. Em seguida, o programa
    deve criar um vetor C com os elementos de A e B intercalados.
*/
public class Ex06 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        int[] arrayA = new int[n];
        int[] arrayB = new int[n];

        for (int i = 0; i < n; i++)
            arrayA[i] = scanner.nextInt();

        for (int i = 0; i < n; i++)
            arrayB[i] = scanner.nextInt();

        Ex06 ex = new Ex06();
        System.out.println(ex.compute(arrayA, arrayB));
    }

    String compute(int[] arrayA, int[] arrayB) {

        if (arrayA == null || arrayB == null || arrayA.length != arrayB.length)
            return "Erro";

        StringBuilder resultado = new StringBuilder();

        for (int i = 0; i < arrayA.length; i++) {
            resultado.append(arrayA[i]).append(" ").append(arrayB[i]);
            if (i < arrayA.length - 1)
                resultado.append(" ");
        }

        return resultado.toString();
    }
}