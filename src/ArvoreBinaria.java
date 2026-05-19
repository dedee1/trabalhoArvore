public class ArvoreBinaria {
    No raiz;

    public ArvoreBinaria() {
        this.raiz = new No(null);
        System.out.println("Árvore Binária criada com sucesso!");
    }

    public void inserir(Integer conteudo) {
        No novoNo = new No(conteudo);

        if (estaVazia()) {
            this.raiz = novoNo;
            System.out.println("O nó " + novoNo.getConteudo() + " foi inserido na Árvore.");
        } else {
            inserirRecursivo(novoNo, this.raiz);
        }
    }

    public void inserirRecursivo(No novoNo, No atual) {
        if (atual.getConteudo() > novoNo.getConteudo()) {
            if (atual.getEsquerda() == null) {
                atual.setEsquerda(novoNo);
                System.out.println("O nó " + novoNo.getConteudo() + " foi inserido na Árvore.");
                return;
            } else {
                inserirRecursivo(novoNo, atual.getEsquerda());
            }
        } else if (atual.getConteudo().equals(novoNo.getConteudo())) {
            System.out.println("Não é possível informar nós repetidos.");
            return;
        } else {
            if (atual.getDireita() == null) {
                atual.setDireita(novoNo);
                System.out.println("O nó " + novoNo.getConteudo() + " foi inserido na Árvore.");
                return;
            } else {
                inserirRecursivo(novoNo, atual.getDireita());
            }
        }
    }

    public void remover(Integer conteudo) {
        if (estaVazia()) {
            System.out.println("A árvore está vazia. Não há nós para remover.");
            return;
        }

        if (!buscar(conteudo)) {
            System.out.println("O nó " + conteudo + " não foi encontrado na Árvore.");
            return;
        }

        this.raiz = removerRecursivo(this.raiz, conteudo);

        if (this.raiz == null) {
            this.raiz = new No(null);
        }

        System.out.println("O nó " + conteudo + " foi removido da Árvore.");
    }

    private No removerRecursivo(No atual, Integer conteudo) {
        if (atual == null) {
            return null;
        }

        if (conteudo < atual.getConteudo()) {
            atual.setEsquerda(removerRecursivo(atual.getEsquerda(), conteudo));
            return atual;
        }

        if (conteudo > atual.getConteudo()) {
            atual.setDireita(removerRecursivo(atual.getDireita(), conteudo));
            return atual;
        }

        /*
         * Caso 1:
         * Nó folha, ou seja, não possui filho esquerdo nem filho direito.
         */
        if (atual.getEsquerda() == null && atual.getDireita() == null) {
            return null;
        }

        /*
         * Caso 2:
         * Nó com apenas um filho.
         * O nó removido é substituído diretamente pelo seu único filho.
         */
        if (atual.getEsquerda() == null) {
            return atual.getDireita();
        }

        if (atual.getDireita() == null) {
            return atual.getEsquerda();
        }

        /*
         * Caso 3:
         * Nó com dois filhos.
         * Estratégia usada: sucessor, ou seja, o menor dos maiores.
         */
        No sucessor = menorNo(atual.getDireita());

        atual.setConteudo(sucessor.getConteudo());

        atual.setDireita(removerRecursivo(atual.getDireita(), sucessor.getConteudo()));

        return atual;
    }

    private No menorNo(No atual) {
        if (atual.getEsquerda() == null) {
            return atual;
        }

        return menorNo(atual.getEsquerda());
    }

    public boolean buscar(Integer conteudo) {
        return buscarRecursivo(this.raiz, conteudo);
    }

    private boolean buscarRecursivo(No atual, Integer conteudo) {
        if (atual == null || atual.getConteudo() == null) {
            return false;
        }

        if (conteudo.equals(atual.getConteudo())) {
            return true;
        }

        if (conteudo < atual.getConteudo()) {
            return buscarRecursivo(atual.getEsquerda(), conteudo);
        }

        return buscarRecursivo(atual.getDireita(), conteudo);
    }

    public boolean estaVazia() {
        return this.raiz == null || this.raiz.getConteudo() == null;
    }

    private void preOrdem(No no) {
        if (no == null || no.getConteudo() == null) {
            return;
        }

        System.out.println(no.getConteudo());
        preOrdem(no.getEsquerda());
        preOrdem(no.getDireita());
    }

    private void emOrdem(No no) {
        if (no == null || no.getConteudo() == null) {
            return;
        }

        emOrdem(no.getEsquerda());
        System.out.println(no.getConteudo());
        emOrdem(no.getDireita());
    }

    private void posOrdem(No no) {
        if (no == null || no.getConteudo() == null) {
            return;
        }

        posOrdem(no.getEsquerda());
        posOrdem(no.getDireita());
        System.out.println(no.getConteudo());
    }

    public void exibir(String percurso) {
        switch (percurso) {
            case "Pre":
                preOrdem(this.raiz);
                break;

            case "Em":
                emOrdem(this.raiz);
                break;

            case "Pos":
                posOrdem(this.raiz);
                break;

            default:
                System.out.println("Percurso inválido.");
        }
    }
}