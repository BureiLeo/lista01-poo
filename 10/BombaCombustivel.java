public class BombaCombustivel {

    private String tipoCombustivel;
    private double valorLitro;
    private double quantidadeCombustivel;

    public BombaCombustivel(String tipoCombustivel, double valorLitro, double quantidadeCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
        this.valorLitro = valorLitro;
        this.quantidadeCombustivel = quantidadeCombustivel;
    }

    public void abastecerPorValor(double valor) {
        double litrosSolicitados = valor / valorLitro;
        if (litrosSolicitados > quantidadeCombustivel) {
            System.out.printf("Combustivel insuficiente. Solicitado: %.2f L | Disponivel: %.2f L%n",
                    litrosSolicitados, quantidadeCombustivel);
        } else {
            quantidadeCombustivel -= litrosSolicitados;
            System.out.printf("Abastecido R$ %.2f -> %.2f litros de %s. Saldo na bomba: %.2f L%n",
                    valor, litrosSolicitados, tipoCombustivel, quantidadeCombustivel);
        }
    }

    public void abastecerPorLitro(double litros) {
        if (litros > quantidadeCombustivel) {
            System.out.printf("Combustivel insuficiente. Solicitado: %.2f L | Disponivel: %.2f L%n",
                    litros, quantidadeCombustivel);
        } else {
            double valorTotal = litros * valorLitro;
            quantidadeCombustivel -= litros;
            System.out.printf("Abastecido %.2f litros de %s -> R$ %.2f. Saldo na bomba: %.2f L%n",
                    litros, tipoCombustivel, valorTotal, quantidadeCombustivel);
        }
    }

    public void exibirStatus() {
        System.out.println("\n=== Bomba de Combustivel ===");
        System.out.println("Tipo:       " + tipoCombustivel);
        System.out.printf("Valor/Litro: R$ %.2f%n", valorLitro);
        System.out.printf("Quantidade:  %.2f L%n", quantidadeCombustivel);
    }

    public static void main(String[] args) {
        BombaCombustivel bomba = new BombaCombustivel("Gasolina", 6.29, 500.0);

        bomba.exibirStatus();

        System.out.println("\n--- Abastecimentos ---");
        bomba.abastecerPorValor(100.0);   // R$ 100 -> ~15.90 L
        bomba.abastecerPorLitro(30.0);    // 30 L -> R$ 188.70
        bomba.abastecerPorLitro(500.0);   // deve falhar: sem estoque suficiente
        bomba.abastecerPorValor(2800.0);  // deve falhar: ~445 L, mas so ha ~454 L disponivel (passa)
        bomba.abastecerPorValor(3000.0);  // deve falhar: ~477 L > disponivel

        bomba.exibirStatus();
    }
}
