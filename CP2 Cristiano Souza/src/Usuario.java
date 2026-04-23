import java.util.ArrayList;

public class Usuario {
    // Atributos protected para permitir acesso pelas subclasses (Free e Premium)
    protected String nome;
    protected String email;
    protected ArrayList<PlayList> playlists;
    protected ArrayList<Musica> historicoReproducao;

    // Construtor da Superclasse
    public Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
        this.playlists = new ArrayList<>();
        this.historicoReproducao = new ArrayList<>();
    }

    // Método que será sobrescrito/reaproveitado nas subclasses
    public void reproduzirMusica(Musica musica) {
        System.out.println("🎵 Reproduzindo: " + musica.getTitulo());
        historicoReproducao.add(musica);
    }

    public void exibirHistorico() {
        System.out.println("\n--- HISTÓRICO DE REPRODUÇÃO ---");
        if (historicoReproducao.isEmpty()) {
            System.out.println("Nenhuma música reproduzida ainda.");
            return;
        }
        for (Musica m : historicoReproducao) {
            m.exibir();
        }
    }

    // Criar playlist genérico (será adaptado no Free)
    public void criarPlaylist(String nome) {
        this.playlists.add(new PlayList(nome));
        System.out.println("✅ Playlist criada com sucesso!");
    }

    // Getters
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public ArrayList<PlayList> getPlaylists() { return playlists; }
}