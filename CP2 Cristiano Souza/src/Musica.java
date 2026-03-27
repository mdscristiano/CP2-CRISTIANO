class Musica {
    String titulo;
    String artista;
    int duracaoSegundos;
    String genero;

    void exibir() {
        System.out.printf("Título: %-20s | Artista: %-15s | Duração: %s | Gênero: %s%n",
                this.titulo, this.artista, getDuracaoFormatada(), this.genero);
    }

    String getDuracaoFormatada() {
        int minutos = this.duracaoSegundos / 60;
        int segundos = this.duracaoSegundos % 60;
        return String.format("%02d:%02d", minutos, segundos);
    }

    boolean contemTitulo(String busca) {
        return this.titulo.toLowerCase().contains(busca.toLowerCase());
    }

    boolean contemArtista(String busca) {
        return this.artista.toLowerCase().contains(busca.toLowerCase());
    }
}