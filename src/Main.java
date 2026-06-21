
void main () {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);
    Produto produto = new Produto();
    int opc;

    IO.println("Cadastrar produto:");
    IO.print("Digite um nome: ");
    produto.nome = sc.nextLine();
    IO.print("Digite a quantidade disponivel no estoque: ");
    produto.quantidade = sc.nextInt();
    IO.print("Digite o preco: ");
    produto.preco = sc.nextDouble();

    IO.println("escolha uma alternativa:");
    IO.println("1 = consultar informações do produto");
    IO.println("2 = adicionar produtos ao estoque");
    IO.println("3 = remover produtos do estoque");
    IO.println("0 = Encerrar programa");
    opc = sc.nextInt();

    while (opc != 0) {
        if (opc == 1){
            IO.println("informacoes sobre o produto: ");

            IO.println("Nome: "+produto.nome);
            IO.println("Qtd no Estoque: "+produto.quantidade);
            IO.println("Preco: "+produto.preco);
            IO.println("Valor Total do Estoque: " + produto.valorTotalEstoque());
        } else if (opc == 2){
            IO.println("Estoque atual: "+produto.quantidade);
            IO.println("Quantos produtos gostaria de adicionar ao estoque?");
            int add = sc.nextInt();
            produto.addProduto(add);
            IO.println("Qtd no estoque atualizada para: " + produto.quantidade);
        } else if (opc == 3){
            IO.println("Estoque atual: "+produto.quantidade);
            IO.println("Quantos produtos gostaria de remover do estoque?");
            int rmv = sc.nextInt();
            produto.rmvProduto(rmv);
            IO.println("Qtd no estoque atualizada para: " + produto.quantidade);
        } else {
            IO.println("Opcao invalida digite uma alternativa valida:");
            IO.println("1 = consultar informações do produto");
            IO.println("2 = adicionar produtos ao estoque");
            IO.println("3 = remover produtos do estoque");
            IO.println("0 = Encerrar programa");

        }
        IO.print("Escolha outra alternativa:");
        opc = sc.nextInt();
    }

    sc.close();
}