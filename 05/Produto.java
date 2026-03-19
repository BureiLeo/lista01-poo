public class Produto {

    private String nome;
    private double precoCusto;
    private double precoVenda;
    private int qtdEstoque;

    public Produto(String nome, double precoCusto, double precoVenda, int qtdEstoque) {
        this.nome = nome;
        this.precoCusto = precoCusto;
        this.precoVenda = precoVenda;
        this.qtdEstoque = qtdEstoque;
    }

    public double lucroPresumido() {
        return (precoVenda - precoCusto) * qtdEstoque;
    }

    public void vender(int qtd) {
        if (qtd > qtdEstoque) {
            System.out.println("Estoque insuficiente. Solicitado: " + qtd + " | Disponivel: " + qtdEstoque);
        } else {
            qtdEstoque -= qtd;
            System.out.println("Venda de " + qtd + " unidade(s) de \"" + nome + "\" realizada. Estoque restante: " + qtdEstoque);
        }
    }

    public void exibirInfo() {
        System.out.println("\n=== Produto: " + nome + " ===");
        System.out.println("Preco de custo:  R$ " + precoCusto);
        System.out.println("Preco de venda:  R$ " + precoVenda);
        System.out.println("Estoque:         " + qtdEstoque + " unidades");
        System.out.println("Lucro presumido: R$ " + lucroPresumido());
    }

    public static void main(String[] args) {
        Produto p = new Produto("Teclado Mecanico", 150.0, 280.0, 10);

        p.exibirInfo();

        System.out.println("\n--- Operacoes de venda ---");
        p.vender(3);
        p.vender(5);
        p.vender(4); // deve falhar: restam apenas 2 unidades

        p.exibirInfo();
    }
}
