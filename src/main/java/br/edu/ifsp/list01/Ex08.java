package br.edu.ifsp.list01;
import java.util.Scanner;

public class Ex08 {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int qtdLimoes = scanner.nextInt();
        int precoPrimeiroLimao = scanner.nextInt();

        Ex08 computar = new Ex08();
        System.out.println(computar.compute(qtdLimoes, precoPrimeiroLimao));
    }

    int compute(int qtdLimoes, int precoPrimeiroLimao) {
        int valorTotal = 0;
        int precoAtualLimao = precoPrimeiroLimao;
        //put your logic here
        for (int i = 0; i < qtdLimoes; i++){
            valorTotal += precoAtualLimao;

            if (precoAtualLimao > 1){
                precoAtualLimao--;
            }
        }
        return valorTotal;
    }
}
