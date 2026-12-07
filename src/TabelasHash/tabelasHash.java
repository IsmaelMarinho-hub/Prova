package TabelasHash;
import java.util.Scanner;

public class tabelasHash {
    static class TabelaHash {

        class Nodo {
            public int chave;
            public Nodo proximo;

            public Nodo(int chave) {
                this.chave = chave;
                this.proximo = null;
            }
        }

        private Nodo[] tabela;
        private int tamanho;

        public TabelaHash(int m) {
            this.tamanho = m;
            this.tabela = new Nodo[m];
        }

        private int funcaoHash(int chave) {
            return chave % this.tamanho;
        }

        public void insere(int chave) {
            int indice = funcaoHash(chave);
            Nodo novo = new Nodo(chave);

            if (this.tabela[indice] == null) {
                this.tabela[indice] = novo;
            } else {
                Nodo cursor = this.tabela[indice];
                while (cursor.proximo != null) {
                    cursor = cursor.proximo;
                }
                cursor.proximo = novo;
            }
        }

        public void imprime() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < this.tamanho; i++) {
                sb.append(i).append(" -> ");
                Nodo cursor = this.tabela[i];
                while (cursor != null) {
                    sb.append(cursor.chave).append(" -> ");
                    cursor = cursor.proximo;
                }
                sb.append("\\\n");
            }
            System.out.print(sb.toString());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        for (int caso = 0; caso < N; caso++) {
            if (caso > 0) {
                System.out.println();
            }

            int M = sc.nextInt();
            int C = sc.nextInt();

            TabelaHash hash = new TabelaHash(M);

            for (int i = 0; i < C; i++) {
                hash.insere(sc.nextInt());
            }

            hash.imprime();
        }

        sc.close();
    }
}
