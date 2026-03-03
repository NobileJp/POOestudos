package br.edu.ifsp.list02;

import java.util.Scanner;

/*
    Uma loja especializada em vendas pela internet está desenvolvendo drones para entrega de caixas com as compras dos
    clientes. Cada caixa tem a forma de um paralelepípedo reto retângulo.

    O drone consegue colocar a caixa através da janela somente quando uma das faces da caixa está paralela à janela,
    mas consegue virar e rotacionar a caixa antes de passá-la pela janela.

    Faça um programa que lê cinco números inteiros, cada um em uma linha.
    As três primeiras linhas representam A, B e C.
    As duas últimas linhas representam H e L.
    Seu programa deve escrever "S" se a caixa passa pela janela e "N" caso contrário.
 */
public class Ex09 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();
        int h = scanner.nextInt();
        int l = scanner.nextInt();

        Ex09 ex = new Ex09();
        System.out.println(ex.compute(a, b, c, h, l));
    }

    String compute(int a, int b, int c, int h, int l) {

        if (a <= 0 || b <= 0 || c <= 0 || h <= 0 || l <= 0)
            return "N";

        int[][] faces = {
                {a, b},
                {a, c},
                {b, c}
        };

        for (int[] face : faces) {

            int lado1 = face[0];
            int lado2 = face[1];

            if ((lado1 <= h && lado2 <= l) || (lado1 <= l && lado2 <= h))
                return "S";
        }

        return "N";
    }
}