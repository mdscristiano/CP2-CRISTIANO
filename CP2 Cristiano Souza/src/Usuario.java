import java.util.ArrayList;

public class Usuario {
    private String nome;
    private ArrayList<PlayList> playlists = new ArrayList<>();

    public Usuario(String nome) {
        setNome(nome);
    }

    public String getNome() { return nome; }
    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome.trim();
        }
    }

    public ArrayList<PlayList> getPlaylists() { return playlists; }

    public void criarPlaylist(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.playlists.add(new PlayList(nome));
        }
    }

    public PlayList getPlaylist(int indice) {
        if (indice >= 0 && indice < playlists.size()) return playlists.get(indice);
        return null;
    }

    public void listarPlaylists() {
        if (playlists.isEmpty()) System.out.println("Nenhuma playlist criada.");
        for (int i = 0; i < playlists.size(); i++) {
            System.out.println((i + 1) + ". " + playlists.get(i).getNome());
        }
    }
}