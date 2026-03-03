package br.edu.ifsp.list02;

/*
    Faça um programa que construa dois vetores A e B de 5 posições, lendo e
    adicionando valores inteiros a esses vetores. Crie um terceiro vetor C,
    composto pela soma dos elementos de A e B. Por exemplo:

    C[0] = A[0] + B[0]
    C[1] = A[1] + B[1]

    Após isso, escreva o conteúdo do vetor C, separados por vírgula.
    Qualquer situação fora do domínio de entrada resulta em saída uma “Erro”.

    Exemplos de entrada e saída esperada:

    Entrada = 2 5 8 34 5               | Saída = 10, 56, 10, 50, 10
              8 51 2 16 5
    Entrada = -10 0 10 20 30           | Saída = 90, 50, 10, -30, -70
              100 50 0 -50 -100
*/

import java.util.StringJoiner;

public class Ex02 {

    public static final int NUM_VALUES = 5;

    String compute(int[] arrayA, int[] arrayB) {

        if (arrayA == null || arrayB == null
                || arrayA.length != NUM_VALUES
                || arrayB.length != NUM_VALUES) {
            return "Erro";
        }

        int[] arrayResultado = new int[NUM_VALUES];

        for (int indice = 0; indice < NUM_VALUES; indice++) {

            if (somaGeraOverflowOuUnderflow(arrayA[indice], arrayB[indice])) {
                return "Erro";
            }

            arrayResultado[indice] = arrayA[indice] + arrayB[indice];
        }

        StringJoiner valoresFormatados = new StringJoiner(", ");

        for (int valor : arrayResultado) {
            valoresFormatados.add(String.valueOf(valor));
        }

        return valoresFormatados.toString();
    }

    private boolean somaGeraOverflowOuUnderflow(int primeiroValor, int segundoValor) {
        long resultado = (long) primeiroValor + segundoValor;
        return resultado > Integer.MAX_VALUE || resultado < Integer.MIN_VALUE;
    }
}