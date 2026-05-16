package br.com.streaming.modelo;

import java.util.ArrayList;

public class Playlist extends ItemReproducao {
    protected ArrayList<Musica> musicas = new ArrayList<>();

    public Playlist(String nome) {
        super(nome, 0); // Passa 0 como duração inicial
    }

    public String getNome() { return titulo; }

    public void adicionarMusica(Musica musica) {
        if (musica != null) {
            this.musicas.add(musica);
            this.duracaoSegundos += musica.getDuracaoSegundos();
        }
    }

    // --- Implementação da Interface Reproduzivel ---
    @Override
    public void reproduzir() {
        System.out.println("🎵 Reproduzindo playlist: " + titulo);
        for (Musica m : musicas) {
            System.out.println(" ▶ " + m.getTitulo());
        }
    }
    
    @Override
    public void pausar() { System.out.println("⏸️ Playlist pausada."); }
    
    @Override
    public void parar() { System.out.println("⏹️ Playlist parada."); }

    // --- Implementação do Método Abstrato ---
    @Override
    public void exibirDetalhes() {
        listarMusicas();
    }

    public void listarMusicas() {
        System.out.println("\n--- Playlist: " + this.titulo + " ---");
        if (musicas.isEmpty()) {
            System.out.println("Playlist vazia.");
        }
        for (int i = 0; i < musicas.size(); i++) {
            System.out.print((i + 1) + ". ");
            musicas.get(i).exibir();
        }
    }

    public ArrayList<Musica> getMusicas() { return musicas; }
}