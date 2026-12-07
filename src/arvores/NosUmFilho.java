package arvores;

import java.util.Scanner;

public class NosUmFilho {
    public static void main(String[] args) {

        class ArvoreBinariaBusca {

            class Nodo {

                public int elemento;
                public Nodo esquerdo;
                public Nodo direito;

                public Nodo(int elemento) {
                    this.elemento = elemento;
                    this.esquerdo = null;
                    this.direito = null;
                }
            }

            public Nodo raiz;
            public int nElementos;

            public ArvoreBinariaBusca() {
                this.raiz = null;
                this.nElementos = 0;
            }

            public int tamanho() {
                return this.nElementos;
            }

            public boolean estaVazia() {
                return this.raiz == null;
            }

            public void insere(int elemento) {
                this.insere(elemento, this.raiz);
            }

            private void insere(int elemento, Nodo nodo) {

                Nodo novo = new Nodo(elemento);

                if (nodo == null) {
                    this.raiz = novo;
                    this.nElementos++;
                    return;
                }

                if (elemento < nodo.elemento) {
                    if (nodo.esquerdo == null) {
                        nodo.esquerdo = novo;
                        this.nElementos++;
                        return;
                    } else {
                        this.insere(elemento, nodo.esquerdo);
                    }
                }

                if (elemento > nodo.elemento) {
                    if (nodo.direito == null) {
                        nodo.direito = novo;
                        this.nElementos++;
                        return;
                    } else {
                        this.insere(elemento, nodo.direito);
                    }
                }
            }

            public int contaNosUmFilho() {
                return this.contaNosUmFilho(this.raiz);
            }

            private int contaNosUmFilho(Nodo nodo) {

                if (nodo == null) {
                    return 0;
                }

                int contador = 0;
                // nó com exatamente um filho (esquerdo OU direito, nunca ambos)
                if ((nodo.esquerdo != null && nodo.direito == null) || (nodo.esquerdo == null && nodo.direito != null)) {
                    contador = 1;
                }

                return contador + this.contaNosUmFilho(nodo.esquerdo)
                        + this.contaNosUmFilho(nodo.direito);
            }

        }

        Scanner sc = new Scanner(System.in);

        ArvoreBinariaBusca abb = new ArvoreBinariaBusca();

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            int valor = sc.nextInt();
            abb.insere(valor);
        }
        System.out.println(abb.contaNosUmFilho());
        sc.close();
    }
}
