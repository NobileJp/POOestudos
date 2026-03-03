package br.edu.ifsp.list01;
import java.util.Locale;
import java.util.Scanner;

public class Ex09 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int[] IdadesListaInicial = new int[10];
        int qtdLidas = 0;
        while (true){
            int idade = scanner.nextInt();
            if (idade < 0){
                break;
            }
            if (qtdLidas == IdadesListaInicial.length){
                int[] listaMaior = new int[IdadesListaInicial.length * 2];
                for (int i = 0; i< IdadesListaInicial.length; i++){
                    listaMaior[i] = IdadesListaInicial[i];
                }
                IdadesListaInicial = listaMaior;
            }
            IdadesListaInicial[qtdLidas] = idade;
            qtdLidas ++;
        }
        int[] idadesListaFinal = new int[qtdLidas];
        for(int i = 0; i < qtdLidas; i++){
            idadesListaFinal[i] = IdadesListaInicial[i];
        }

        Ex09 computar = new Ex09();
        System.out.println(computar.compute(idadesListaFinal));
    }

    String compute(int[] listaIdades) {
        int maiores = 0;
        int idosos = 0;
        int soma = 0;
        int qtd = 0;
        for (int idade : listaIdades) {
            if (idade < 0) {
                break;
            }
            soma += idade;
            qtd++;
            if (idade >= 18) {
                maiores++;
            }
            if (idade > 75) {
                idosos++;
            }
        }
        double media = 0.0;
        double pctIdosos = 0.0;
        if (qtd > 0) {
            media = (double) soma / qtd;
            pctIdosos = ((double) idosos / qtd) * 100;
        }
        return String.format(Locale.US, "%.2f %d %.2f%%", media, maiores, pctIdosos);
        }
    }
