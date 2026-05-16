package br.com.streaming.modelo;

/**
 * Playlist criada manualmente pelo usuário.
 * O usuário pode adicionar e remover músicas livremente.
 */
public class PlaylistPersonalizada extends Playlist {
    
    public PlaylistPersonalizada(String nome) {
        super(nome);
    }

    public void removerMusica(int indice) {
        if (indice >= 0 && indice < musicas.size()) {
            Musica removida = musicas.remove(indice);
            this.duracaoSegundos -= removida.getDuracaoSegundos();
            System.out.println("✅ Música removida: " + removida.getTitulo());
        } else {
            System.out.println("❌ Índice inválido!");
        }
    }

    public void limparPlaylist() {
        musicas.clear();
        this.duracaoSegundos = 0;
        System.out.println("✅ Playlist limpa!");
    }
}
