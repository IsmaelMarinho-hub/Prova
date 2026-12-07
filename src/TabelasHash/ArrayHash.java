package TabelasHash;
import java.util.Scanner;

public class ArrayHash {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        for (int caso = 0; caso < N; caso++) {
            int L = sc.nextInt();
            int hashTotal = 0;

            for (int elemento = 0; elemento < L; elemento++) {
                String linha = sc.next();

                for (int posicao = 0; posicao < linha.length(); posicao++) {
                    char c = linha.charAt(posicao);
                    int posicaoAlfabeto = c - 'A';

                    hashTotal += posicaoAlfabeto + elemento + posicao;
                }
            }

            System.out.println(hashTotal);
        }

        sc.close();
    }
}
