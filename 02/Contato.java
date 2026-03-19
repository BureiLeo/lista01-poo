public class Contato {

    private String nome;
    private String telefone;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        String apenasDigitos = telefone.replaceAll("\\D", "");
        if (apenasDigitos.length() < 8) {
            System.out.println("Numero invalido: \"" + telefone + "\" deve ter pelo menos 8 digitos.");
        } else {
            this.telefone = telefone;
        }
    }

    public static void main(String[] args) {
        Contato contato = new Contato();

        contato.setNome("Ana Paula");
        System.out.println("Nome: " + contato.getNome());

        contato.setTelefone("1234");
        System.out.println("Telefone apos tentativa invalida: " + contato.getTelefone());

        contato.setTelefone("(42) 99816-2107");
        System.out.println("Telefone apos tentativa valida:   " + contato.getTelefone());

        Contato contato2 = new Contato();
        contato2.setNome("Carlos");
        contato2.setTelefone("567");
        System.out.println("\nNome: " + contato2.getNome());
        System.out.println("Telefone: " + contato2.getTelefone());

        contato2.setTelefone("3312-3456");
        System.out.println("Telefone apos correcao: " + contato2.getTelefone());
    }
}
