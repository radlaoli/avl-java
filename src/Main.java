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

        System.out.println();
        System.out.println("Teste de inserção com rebalanceamento:");
        ArvoreAVL<Integer> t1 = new ArvoreAVL<>();
        t1.inserir(10);
        t1.inserir(20);
        System.out.println("Raiz antes: " + t1.getRaiz());
        t1.inserir(30);
        System.out.println("Raiz depois de inserir 30: " + t1.getRaiz());

        System.out.println();
        System.out.println("Teste de remoção com rebalanceamento:");
        ArvoreAVL<Integer> t2 = new ArvoreAVL<>();
        t2.inserir(20);
        t2.inserir(10);
        t2.inserir(30);
        t2.inserir(40);
        System.out.println("Raiz antes: " + t2.getRaiz());
        t2.remover(10);
        System.out.println("Raiz depois de remover 10: " + t2.getRaiz());
    }
}
