public class Termometro {

    private double temperaturaAtual;

    public void aumentarTemp(double valor) {
        temperaturaAtual += valor;
    }

    public void diminuirTemp(double valor) {
        temperaturaAtual -= valor;
    }

    public double exibirFahrenheit() {
        return temperaturaAtual * 1.8 + 32;
    }

    public static void main(String[] args) {
        Termometro t = new Termometro();

        System.out.println("=== Temperatura inicial ===");
        System.out.println("Celsius:    " + t.temperaturaAtual + " C");
        System.out.println("Fahrenheit: " + t.exibirFahrenheit() + " F");

        t.aumentarTemp(25);
        System.out.println("\n=== Apos aumentarTemp(25) ===");
        System.out.println("Celsius:    " + t.temperaturaAtual + " C");
        System.out.println("Fahrenheit: " + t.exibirFahrenheit() + " F");

        t.aumentarTemp(10);
        System.out.println("\n=== Apos aumentarTemp(10) ===");
        System.out.println("Celsius:    " + t.temperaturaAtual + " C");
        System.out.println("Fahrenheit: " + t.exibirFahrenheit() + " F");

        t.diminuirTemp(8);
        System.out.println("\n=== Apos diminuirTemp(8) ===");
        System.out.println("Celsius:    " + t.temperaturaAtual + " C");
        System.out.println("Fahrenheit: " + t.exibirFahrenheit() + " F");
    }
}
