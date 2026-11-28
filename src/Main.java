public class Main {
    public static void main(String[] args) {
        ArvoreAVL<Integer> arvore = new ArvoreAVL<>();

        System.out.println("Inserindo: 30, 20, 10, 40, 50, 25");
        int[] valores = {30, 20, 10, 40, 50, 25};
        for (int v : valores) {
            arvore.inserir(v);
        }
        System.out.println();

        System.out.println("Árvore em ordem:");
        arvore.exibir();
        System.out.println();

        System.out.println("Pesquisando 25:");
        System.out.println(arvore.pesquisar(25) ? "Encontrado!" : "Não encontrado!");
        System.out.println();

        System.out.println("Removendo 20");
        arvore.remover(20);
        System.out.println();

        System.out.println("Árvore em ordem:");
        arvore.exibir();
        System.out.println();

        System.out.println("Pesquisando 20:");
        System.out.println(arvore.pesquisar(20) ? "Encontrado!" : "Não encontrado!");
        System.out.println();

        System.out.println("Removendo 10 e 25");
        arvore.remover(10);
        arvore.remover(25);
        System.out.println();

        System.out.println("Árvore em ordem:");
        arvore.exibir();
    }
}
