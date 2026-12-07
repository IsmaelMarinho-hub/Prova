package arvores;

import java.util.Scanner;

public class binariaBusca {
    public static class ArvoreBinariaBusca {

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

        public void imprimePreOrdem() {
            StringBuilder sb = new StringBuilder();
            this.preOrdem(this.raiz, sb);
            System.out.println("Pre.: " + sb.toString().trim());
        }

        public void imprimePosOrdem() {
            StringBuilder sb = new StringBuilder();
            this.posOrdem(this.raiz, sb);
            System.out.println("Post: " + sb.toString().trim());
        }

        public void imprimeEmOrdem() {
            StringBuilder sb = new StringBuilder();
            this.emOrdem(this.raiz, sb);
            System.out.println("In..: " + sb.toString().trim());
        }

        private void preOrdem(Nodo nodo, StringBuilder sb) {
            if (nodo == null)
                return;

            sb.append(nodo.elemento).append(" ");
            this.preOrdem(nodo.esquerdo, sb);
            this.preOrdem(nodo.direito, sb);
        }

        private void posOrdem(Nodo nodo, StringBuilder sb) {
            if (nodo == null)
                return;

            this.posOrdem(nodo.esquerdo, sb);
            this.posOrdem(nodo.direito, sb);
            sb.append(nodo.elemento).append(" ");
        }

        private void emOrdem(Nodo nodo, StringBuilder sb) {
            if (nodo == null)
                return;

            this.emOrdem(nodo.esquerdo, sb);
            sb.append(nodo.elemento).append(" ");
            this.emOrdem(nodo.direito, sb);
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

        private Nodo maiorElemento(Nodo nodo) {
            while (nodo.direito != null) {
                nodo = nodo.direito;
            }
            return nodo;
        }

        private Nodo menorElemento(Nodo nodo) {
            while (nodo.esquerdo != null) {
                nodo = nodo.esquerdo;
            }
            return nodo;
        }

        public boolean remove(int elemento) {
            return this.remove(elemento, this.raiz) != null;
        }

        private Nodo remove(int elemento, Nodo nodo) {

            if (nodo == null) {
                System.out.println("Valor não encontrado");
                return null;
            }

            if (elemento < nodo.elemento) {
                nodo.esquerdo = this.remove(elemento, nodo.esquerdo);
            } else if (elemento > nodo.elemento) {
                nodo.direito = this.remove(elemento, nodo.direito);
            } else {
                if (nodo.esquerdo == null) {
                    this.nElementos--;
                    return nodo.direito;
                } else if (nodo.direito == null) {
                    this.nElementos--;
                    return nodo.esquerdo;
                } else {
                    Nodo substituto = this.menorElemento(nodo.direito);
                    nodo.elemento = substituto.elemento;
                    this.remove(substituto.elemento, nodo.direito);
                }
            }

            return nodo;
        }

        public boolean busca(int elemento) {
            return this.busca(elemento, this.raiz);
        }

        public boolean busca(int elemento, Nodo nodo) {

            if (nodo == null) {
                return false;
            }

            if (elemento < nodo.elemento) {
                return this.busca(elemento, nodo.esquerdo);
            } else if (elemento > nodo.elemento) {
                return this.busca(elemento, nodo.direito);
            } else {
                return true;
            }
        }

        private int altura(Nodo nodo) {

            if (nodo == null) {
                return -1;
            }

            int alturaEsquerda = this.altura(nodo.esquerdo) + 1;
            int alturaDireita = this.altura(nodo.direito) + 1;

            return alturaEsquerda > alturaDireita ? alturaEsquerda : alturaDireita;
        }

        public int altura() {
            return this.altura(this.raiz);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int C = sc.nextInt();

        for (int caso = 1; caso <= C; caso++) {
            int N = sc.nextInt();
            ArvoreBinariaBusca arvore = new ArvoreBinariaBusca();

            for (int i = 0; i < N; i++) {
                arvore.insere(sc.nextInt());
            }

            System.out.println("Case " + caso + ":");
            arvore.imprimePreOrdem();
            arvore.imprimeEmOrdem();
            arvore.imprimePosOrdem();
            System.out.println();
        }

        sc.close();
    }
}