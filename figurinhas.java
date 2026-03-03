import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int totalFigurinhas = scanner.nextInt();
        int quantidadeCarimbadas = scanner.nextInt();
        int quantidadeCompradas = scanner.nextInt();

        int[] figurinhasCarimbadas = new int[quantidadeCarimbadas];
        for (int i = 0; i < quantidadeCarimbadas; i++) {
            figurinhasCarimbadas[i] = scanner.nextInt();
        }

        int[] figurinhasCompradas = new int[quantidadeCompradas];
        for (int i = 0; i < quantidadeCompradas; i++) {
            figurinhasCompradas[i] = scanner.nextInt();
        }

        int quantidadeFaltando = 0;

        for (int i = 0; i < quantidadeCarimbadas; i++) {
            boolean encontrou = false;

            for (int j = 0; j < quantidadeCompradas; j++) {
                if (figurinhasCarimbadas[i] == figurinhasCompradas[j]) {
                    encontrou = true;
                    break;
                }
            }

            if (!encontrou) {
                quantidadeFaltando++;
            }
        }

        System.out.println(quantidadeFaltando);
    }
}