public class Musica {

    private String titulo;
    private String artista;
    private int duracao;

    public Musica(String titulo, String artista, int duracao) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracao = duracao;
    }

    public String getDuracaoFormatada() {
        int minutos = duracao / 60;
        int segundos = duracao % 60;
        return String.format("%02d:%02d", minutos, segundos);
    }

    public String getTitulo()  { return titulo; }
    public String getArtista() { return artista; }
    public int getDuracao()    { return duracao; }

    public static void main(String[] args) {
        Musica m1 = new Musica("Bohemian Rhapsody", "Queen", 354);
        Musica m2 = new Musica("Blinding Lights", "The Weeknd", 200);
        Musica m3 = new Musica("Shape of You", "Ed Sheeran", 230);
        Musica m4 = new Musica("Intro", "Artista X", 45);

        Musica[] playlist = { m1, m2, m3, m4 };

        System.out.println("=== Playlist ===");
        for (Musica m : playlist) {
            System.out.println("\"" + m.getTitulo() + "\" - " + m.getArtista()
                    + " | Duracao: " + m.getDuracaoFormatada());
        }
    }
}
