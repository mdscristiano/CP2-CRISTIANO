package br.com.streaming.modelo;

import br.com.streaming.servico.Reproduzivel;

public abstract class ItemReproducao implements Reproduzivel {
    protected String titulo;
    protected int duracaoSegundos;

    public ItemReproducao(String titulo, int duracaoSegundos) {
        this.titulo = titulo;
        this.duracaoSegundos = duracaoSegundos;
    }

    public String getTitulo() { return titulo; }
    public int getDuracaoSegundos() { return duracaoSegundos; }

    @Override
    public int getDuracaoTotal() {
        return duracaoSegundos;
    }

    // Método abstrato que as classes filhas devem implementar
    public abstract void exibirDetalhes(); 
}