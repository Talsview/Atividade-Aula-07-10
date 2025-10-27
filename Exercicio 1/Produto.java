public class Produto {

    public String nome;
    private double preco;
    protected int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void venderProduto(int unidades) {
        if (unidades <= quantidade) {
            quantidade -= unidades;
            System.out.println("Venda realizada, Unidades vendidas: " + unidades);
        } else {
            System.out.println("Erro: Quantidade disponível: " + quantidade);
        }
    }

    public void exibirInfo() {
        System.out.println("Nome: " + nome);
        System.out.println("Quantidade em estoque: " + quantidade);
    }
}