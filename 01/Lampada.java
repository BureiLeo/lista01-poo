public class Lampada {

    boolean ligada;
    int potencia;

    void ligar() {
        ligada = true;
        potencia = 100;
    }

    void desligar() {
        ligada = false;
        potencia = 0;
    }

    void meiaLuz() {
        ligada = true;
        potencia = 50;
    }

    public static void main(String[] args) {
        Lampada lampada = new Lampada();

        System.out.println("=== Estado inicial ===");
        System.out.println("Ligada: " + lampada.ligada);
        System.out.println("Potencia: " + lampada.potencia + "%");

        lampada.ligar();
        System.out.println("\n=== Apos ligar() ===");
        System.out.println("Ligada: " + lampada.ligada);
        System.out.println("Potencia: " + lampada.potencia + "%");

        lampada.meiaLuz();
        System.out.println("\n=== Apos meiaLuz() ===");
        System.out.println("Ligada: " + lampada.ligada);
        System.out.println("Potencia: " + lampada.potencia + "%");

        lampada.desligar();
        System.out.println("\n=== Apos desligar() ===");
        System.out.println("Ligada: " + lampada.ligada);
        System.out.println("Potencia: " + lampada.potencia + "%");
    }
}
