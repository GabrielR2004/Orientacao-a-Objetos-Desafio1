public class Produto {
    String nome;
    int quantidade;
    double preco;

    public int valorTotalEstoque() {
        return (int) (preco*quantidade);
    }
    public void addProduto(int add) {
        quantidade = quantidade+add;
    }

    public void rmvProduto(int rmv) {
        quantidade = quantidade - rmv;
    }
}
