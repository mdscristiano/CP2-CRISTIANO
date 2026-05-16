package br.com.streaming.modelo;

import br.com.streaming.util.FormatadorTempo;

public class Musica extends ItemReproducao {
    private String artista;
    private String genero;

    public Musica(String titulo, String artista, int duracaoSegundos, String genero) {
        super(titulo, duracaoSegundos);
        setArtista(artista);
        setGenero(genero);
    }

    public void setTitulo(String titulo) {
        if (titulo != null && !titulo.trim().isEmpty()) {
            this.titulo = titulo.trim(); // Corrigido de 'nome' para 'titulo'
        }
    }

    public String getArtista() { return artista; }
    public void setArtista(String artista) {
        if (artista != null && !artista.trim().isEmpty()) {
            this.artista = artista.trim();
        }
    }

    public String getGenero() { return genero; }
    public void setGenero(String genero) {
        String[] validos = {"Pop", "Rock", "Jazz", "Eletrônica", "Hip-Hop", "Clássica"};
        for (String v : validos) {
            if (v.equalsIgnoreCase(genero)) {
                this.genero = v; 
                return;
            }
        }
    }

    // --- Implementação da Interface Reproduzivel ---
    @Override
    public void reproduzir() {
        System.out.println("🎵 Reproduzindo: " + this.titulo + " - " + this.artista);
    }
    
    @Override
    public void pausar() { System.out.println("⏸️ Pausado: " + this.titulo); }
    
    @Override
    public void parar() { System.out.println("⏹️ Parado: " + this.titulo); }

    // --- Implementação do Método Abstrato de ItemReproducao ---
    @Override
    public void exibirDetalhes() {
        exibir(); 
    }

    public void exibir() {
        // Agora chamando o utilitário corretamente!
        System.out.printf("Título: %-20s | Artista: %-15s | Duração: %s | Gênero: %s%n",
                this.titulo, this.artista, FormatadorTempo.formatarSegundos(this.duracaoSegundos), this.genero);
    }
}