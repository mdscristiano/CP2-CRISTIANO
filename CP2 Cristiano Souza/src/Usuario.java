import java.util.ArrayList;

class Usuario {
    String nome;
    ArrayList<PlayList> playlists = new ArrayList<>(); // Usei playlists em minúsculo aqui para o nome da variável

    void criarPlaylist(String nome) {
        PlayList nova = new PlayList();
        nova.nome = nome;
        this.playlists.add(nova);
    }

    PlayList getPlaylist(int indice) {
        if (indice >= 0 && indice < playlists.size()) return playlists.get(indice);
        return null;
    }

    void listarPlaylists() {
        if (playlists.isEmpty()) System.out.println("Nenhuma playlist criada.");
        for (int i = 0; i < playlists.size(); i++) {
            System.out.println((i + 1) + ". " + playlists.get(i).nome);
        }
    }
}