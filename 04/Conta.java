public class Conta {

    private double saldo;
    private double limite;

    public Conta(double saldoInicial, double limite) {
        this.saldo = saldoInicial;
        this.limite = limite;
    }

    public void depositar(double valor) {
        saldo += valor;
        System.out.println("Deposito de R$ " + valor + " realizado. Saldo atual: R$ " + saldo);
    }

    public void sacar(double valor) {
        if ((saldo + limite) >= valor) {
            saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado. Saldo atual: R$ " + saldo);
        } else {
            System.out.println("Saque de R$ " + valor + " negado. Saldo disponivel insuficiente.");
        }
    }

    public void exibirStatus() {
        System.out.println("\n=== Status da Conta ===");
        System.out.println("Saldo:  R$ " + saldo);
        System.out.println("Limite: R$ " + limite);
        if (saldo < 0) {
            System.out.println("ATENCAO: Conta usando o cheque especial! Valor utilizado: R$ " + (-saldo));
        } else {
            System.out.println("Conta sem uso do cheque especial.");
        }
    }

    public static void main(String[] args) {
        Conta conta = new Conta(500.0, 300.0);

        System.out.println("=== Conta criada ===");
        System.out.println("Saldo inicial: R$ 500.0 | Limite: R$ 300.0");

        System.out.println("\n--- Operacoes ---");
        conta.depositar(200.0);
        conta.sacar(400.0);
        conta.sacar(500.0);  // usa parte do cheque especial
        conta.sacar(250.0);  // deve ser negado (saldo=-100, limite=300, disponivel=200 < 250)

        conta.exibirStatus();
    }
}
