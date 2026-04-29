class Produto {
    String nome;
    double preco;
    int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public void exibirInfo() {
        System.out.println("Nome: " + this.nome);
        System.out.println("Preço: " + this.preco);
        System.out.println("Quantidade em estoque: " + this.quantidade);
        System.out.println("---------------------------");
    }

    public double calcularValorTotalEmEstoque() {
        return this.preco * this.quantidade;
    }

    public void adicionarEstoque(int quantidade) {
        this.quantidade += quantidade;
    }
}

public class TesteProduto {
    public static void main(String[] args) {
        Produto produto1 = new Produto("Notebook", 3500.00, 10);
        Produto produto2 = new Produto("Monitor", 1200.00, 15);

        produto1.exibirInfo();
        produto2.exibirInfo();

        System.out.println("Valor total do Notebook em estoque: R$ " + produto1.calcularValorTotalEmEstoque());
        System.out.println("---------------------------");

        produto1.adicionarEstoque(5);
        produto1.exibirInfo();
    }
}
