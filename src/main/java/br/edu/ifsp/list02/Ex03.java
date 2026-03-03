package br.edu.ifsp.list02;

import java.util.Scanner;

/*
    Leia um conjunto de cinco números inteiros não repetidos em uma única linha e os armazene em um vetor de 10 posições.
    A partir daí, leia um número por vez. Se o número ainda não estiver no conjunto, faça a inclusão após o último número.
    Caso ele esteja no conjunto, remova o número e libere espaço no array. A cada iteração imprima o vetor. O programa
    acaba quando o array ficar totalmente cheio ou vazio. Veja o exemplo na imagem anexa.

    Qualquer valor fora do domínio de entrada tem como saída esperada a String "Erro".
 */
public class Ex03 {

    public static final int CAPACITY = 10;
    public static final int INITIAL_SIZE = 5;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] primeirosCinco = new int[INITIAL_SIZE];

        for (int i = 0; i < INITIAL_SIZE; i++) {
            if (!scanner.hasNextInt()) {
                System.out.println("Erro");
                return;
            }
            primeirosCinco[i] = scanner.nextInt();
        }

        int[] demaisNumeros = new int[CAPACITY];
        int quantidadeDemais = 0;

        while (scanner.hasNextInt() && quantidadeDemais < CAPACITY) {
            demaisNumeros[quantidadeDemais++] = scanner.nextInt();
        }

        int[] entradaFinal = new int[quantidadeDemais];
        for (int i = 0; i < quantidadeDemais; i++)
            entradaFinal[i] = demaisNumeros[i];

        Ex03 ex = new Ex03();
        System.out.println(ex.compute(primeirosCinco, entradaFinal));
    }

    String compute(int[] firstFive, int[] otherInts) {

        if (firstFive == null || otherInts == null || firstFive.length != INITIAL_SIZE)
            return "Erro";

        for (int i = 0; i < INITIAL_SIZE; i++)
            for (int j = i + 1; j < INITIAL_SIZE; j++)
                if (firstFive[i] == firstFive[j])
                    return "Erro";

        int[] conjunto = new int[CAPACITY];
        int tamanhoAtual = INITIAL_SIZE;

        for (int i = 0; i < INITIAL_SIZE; i++)
            conjunto[i] = firstFive[i];

        StringBuilder resultado = new StringBuilder();
        appendEstado(resultado, conjunto, tamanhoAtual);

        for (int numero : otherInts) {

            int indiceEncontrado = indexOf(conjunto, tamanhoAtual, numero);

            if (indiceEncontrado >= 0) {
                for (int i = indiceEncontrado; i < tamanhoAtual - 1; i++)
                    conjunto[i] = conjunto[i + 1];
                tamanhoAtual--;
            } else {
                if (tamanhoAtual == CAPACITY)
                    break;
                conjunto[tamanhoAtual++] = numero;
            }

            if (tamanhoAtual == 0)
                break;

            resultado.append("\n");
            appendEstado(resultado, conjunto, tamanhoAtual);
        }

        return resultado.toString();
    }

    private int indexOf(int[] array, int tamanho, int valor) {
        for (int i = 0; i < tamanho; i++)
            if (array[i] == valor)
                return i;
        return -1;
    }

    private void appendEstado(StringBuilder sb, int[] array, int tamanho) {
        for (int i = 0; i < tamanho; i++) {
            sb.append(array[i]);
            if (i < tamanho - 1)
                sb.append(" ");
        }
    }
}