public class Elevador {

    private int andarAtual;
    private double pesoAtual;
    private double pesoMaximo;

    public Elevador(double pesoMaximo) {
        this.andarAtual = 0;
        this.pesoAtual = 0;
        this.pesoMaximo = pesoMaximo;
    }

    public void entrar(double pesoPessoa) {
        pesoAtual += pesoPessoa;
        System.out.println("Pessoa de " + pesoPessoa + " kg entrou. Peso atual: " + pesoAtual + " kg");
    }

    public void sair(double pesoPessoa) {
        if (pesoPessoa > pesoAtual) {
            System.out.println("Operacao invalida: peso informado maior que o peso atual no elevador.");
        } else {
            pesoAtual -= pesoPessoa;
            System.out.println("Pessoa de " + pesoPessoa + " kg saiu. Peso atual: " + pesoAtual + " kg");
        }
    }

    public void subir(int andares) {
        if (pesoAtual > pesoMaximo) {
            System.out.println("ALERTA DE SOBRECARGA! Peso atual (" + pesoAtual
                    + " kg) excede o limite (" + pesoMaximo + " kg). Elevador nao subira.");
        } else {
            andarAtual += andares;
            System.out.println("Elevador subiu " + andares + " andar(es). Andar atual: " + andarAtual);
        }
    }

    public void descer(int andares) {
        if (pesoAtual > pesoMaximo) {
            System.out.println("ALERTA DE SOBRECARGA! Peso atual (" + pesoAtual
                    + " kg) excede o limite (" + pesoMaximo + " kg). Elevador nao descera.");
        } else if (andarAtual - andares < 0) {
            System.out.println("Operacao invalida: nao e possivel descer abaixo do terreo.");
        } else {
            andarAtual -= andares;
            System.out.println("Elevador desceu " + andares + " andar(es). Andar atual: " + andarAtual);
        }
    }

    public void exibirStatus() {
        System.out.println("\n=== Status do Elevador ===");
        System.out.println("Andar atual:  " + andarAtual);
        System.out.println("Peso atual:   " + pesoAtual + " kg");
        System.out.println("Peso maximo:  " + pesoMaximo + " kg");
        System.out.println("Situacao:     " + (pesoAtual > pesoMaximo ? "SOBRECARGA!" : "Normal"));
    }

    public static void main(String[] args) {
        Elevador elevador = new Elevador(200.0);

        System.out.println("=== Elevador criado | Limite: 200 kg ===\n");

        elevador.entrar(80.0);
        elevador.entrar(75.0);
        elevador.subir(3);       // peso = 155 kg, dentro do limite

        elevador.entrar(70.0);   // peso = 225 kg, excede o limite
        elevador.subir(1);       // deve disparar alerta de sobrecarga

        elevador.sair(70.0);     // peso volta a 155 kg
        elevador.subir(2);       // agora pode subir

        elevador.exibirStatus();
    }
}
