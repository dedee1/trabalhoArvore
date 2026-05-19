public class Main {
    public static void main(String[] args) {
        ArvoreBinaria arvoreBinaria = new ArvoreBinaria();

        arvoreBinaria.inserir(0);
        arvoreBinaria.inserir(-3);
        arvoreBinaria.inserir(-5);
        arvoreBinaria.inserir(-4);
        arvoreBinaria.inserir(5);
        arvoreBinaria.inserir(3);
        arvoreBinaria.inserir(4);
        arvoreBinaria.inserir(10);
        arvoreBinaria.inserir(7);
        arvoreBinaria.inserir(9);

        System.out.println("\nÁrvore em ordem antes das remoções:");
        arvoreBinaria.exibir("Em");

        System.out.println("\nRemovendo nó folha (-4):");
        arvoreBinaria.remover(-4);
        arvoreBinaria.exibir("Em");

        System.out.println("\nRemovendo nó com um filho (7):");
        arvoreBinaria.remover(7);
        arvoreBinaria.exibir("Em");

        System.out.println("\nRemovendo nó com dois filhos (5):");
        arvoreBinaria.remover(5);
        arvoreBinaria.exibir("Em");
    }
}