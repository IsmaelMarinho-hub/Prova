package arvores;

import java.util.Scanner;

public class AlturaABB {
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

            public void insere(int elemento, Nodo nodo) {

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

            public int altura() {
                return this.altura(this.raiz);
            }

            private int altura(Nodo nodo) {

                if (nodo == null) {
                    return -1;
                }

                int alturaEsquerda = this.altura(nodo.esquerdo) + 1;
                int alturaDireita = this.altura(nodo.direito) + 1;

                int altura = alturaEsquerda > alturaDireita ? alturaEsquerda : alturaDireita;

                return altura;

            }

        }

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArvoreBinariaBusca abb = new ArvoreBinariaBusca();

        for (int i = 0; i < n; i++) {
            int valor = sc.nextInt();
            abb.insere(valor);
        }

        System.out.println(abb.altura());

        sc.close();
    }
}
