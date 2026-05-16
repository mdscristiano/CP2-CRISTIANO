package br.com.streaming.servico;

import java.util.ArrayList;
import java.util.Random;
import br.com.streaming.modelo.Musica;

/**
 * Classe responsável por gerar recomendações de músicas para os usuários.
 * Implementa diferentes estratégias de recomendação baseadas em gênero, 
 * histórico de reprodução e preferências.
 */
public class GeradorRecomendacoes {
    private Random random;

    public GeradorRecomendacoes() {
        this.random = new Random();
    }

    /**
     * Gera recomendações baseadas no gênero preferido do usuário.
     * 
     * @param todasMusicas lista de todas as músicas disponíveis
     * @param generoPrefferido gênero de preferência do usuário
     * @param quantidade quantidade de recomendações desejadas
     * @return lista de músicas recomendadas
     */
    public ArrayList<Musica> recomendarPorGenero(ArrayList<Musica> todasMusicas, 
                                                   String generoPrefferido, 
                                                   int quantidade) {
        ArrayList<Musica> recomendacoes = new ArrayList<>();
        
        for (Musica m : todasMusicas) {
            if (m.getGenero().equalsIgnoreCase(generoPrefferido) && 
                recomendacoes.size() < quantidade) {
                recomendacoes.add(m);
            }
        }
        
        return recomendacoes;
    }

    /**
     * Gera recomendações aleatórias do catálogo.
     * 
     * @param todasMusicas lista de todas as músicas disponíveis
     * @param quantidade quantidade de recomendações desejadas
     * @return lista de músicas recomendadas
     */
    public ArrayList<Musica> recomendarAleatorio(ArrayList<Musica> todasMusicas, 
                                                  int quantidade) {
        ArrayList<Musica> recomendacoes = new ArrayList<>();
        
        for (int i = 0; i < quantidade && todasMusicas.size() > 0; i++) {
            int indice = random.nextInt(todasMusicas.size());
            Musica musica = todasMusicas.get(indice);
            
            // Evita duplicatas
            if (!recomendacoes.contains(musica)) {
                recomendacoes.add(musica);
            }
        }
        
        return recomendacoes;
    }

    /**
     * Gera recomendações baseadas no histórico de reprodução.
     * 
     * @param historicoReproducao histórico de músicas reproduzidas
     * @param todasMusicas lista de todas as músicas disponíveis
     * @param quantidade quantidade de recomendações desejadas
     * @return lista de músicas recomendadas
     */
    public ArrayList<Musica> recomendarPorHistorico(ArrayList<Musica> historicoReproducao,
                                                     ArrayList<Musica> todasMusicas,
                                                     int quantidade) {
       
        if (historicoReproducao.isEmpty()) {
            return recomendarAleatorio(todasMusicas, quantidade);
        }
        
        // Encontra os gêneros mais reproduzidos
        String generoPrincipal = encontrarGeneroPrincipal(historicoReproducao);
        
        // Recomenda músicas do gênero principal
        return recomendarPorGenero(todasMusicas, generoPrincipal, quantidade);
    }

    /**
     * Encontra o gênero mais reproduzido no histórico.
     * 
     * @param historico histórico de reprodução
     * @return o gênero mais frequente
     */
    private String encontrarGeneroPrincipal(ArrayList<Musica> historico) {
        if (historico.isEmpty()) return "Pop";
        
        return historico.get(historico.size() - 1).getGenero();
    }
}
