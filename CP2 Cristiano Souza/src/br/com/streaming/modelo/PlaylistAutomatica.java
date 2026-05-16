package br.com.streaming.modelo;

import java.util.ArrayList;

/**
 * Playlist gerada automaticamente conforme critérios específicos.
 * Atualiza seu conteúdo dinamicamente baseado em regras de recomendação.
 */
public class PlaylistAutomatica extends Playlist {
    private String criterio;

    public PlaylistAutomatica(String nome, String criterio) {
        super(nome);
        this.criterio = criterio;
    }

   @Override
    public void reproduzir() {
        System.out.println("🤖 Playlist Automática: " + titulo); // CORRIGIDO AQUI
        System.out.println("📊 Critério: " + criterio);
        super.reproduzir();
    }

    // Simulação do preenchimento automático
    public void atualizar(ArrayList<Musica> todasMusicas) {
        musicas.clear();
        
        if (criterio.equals("Top 10 Mais Tocadas")) {
            for (int i = 0; i < Math.min(10, todasMusicas.size()); i++) {
                musicas.add(todasMusicas.get(i));
            }
        } else if (criterio.equals("Recomendadas para Você")) {
            for (Musica m : todasMusicas) {
                // Lógica simples: recomenda Rock ou Pop
                if (m.getGenero().equals("Pop") || m.getGenero().equals("Rock")) {
                    musicas.add(m);
                }
            }
        } else if (criterio.equals("Adicionadas Recentemente")) {
            for (int i = Math.max(0, todasMusicas.size() - 5); i < todasMusicas.size(); i++) {
                musicas.add(todasMusicas.get(i));
            }
        }
    }

    public String getCriterio() {
        return criterio;
    }

    public void setCriterio(String criterio) {
        this.criterio = criterio;
    }
}
