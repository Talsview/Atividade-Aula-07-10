public class Main {
    public static void main(String[] args) {

        Produto produto = new Produto("Camiseta", 59.90, 20);

        produto.exibirInfo();

        produto.setPreco(49.90);
        System.out.println("\nPreço atualizado (via setter): R$ " + produto.getPreco());

        produto.venderProduto(5);
        produto.venderProduto(50);

        System.out.println("\nApós as vendas:");
        produto.exibirInfo();

        produto.nome = "Camiseta Estampada";
        produto.quantidade = 10;

        System.out.println("\nInformações Atualizadas");
        produto.exibirInfo();
    }
}