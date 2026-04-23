public class UsuarioFree extends Usuario {
    private static final int MAX_PLAYLISTS = 3;
    private int contadorReproducoes;

    // Construtor chamando o super()
    public UsuarioFree(String nome, String email) {
        super(nome, email); // Chama o construtor da superclasse Usuario
        this.contadorReproducoes = 0;
    }

    @Override
    public void reproduzirMusica(Musica musica) {
        contadorReproducoes++;
        
        // A cada 3 músicas, exibe um anúncio
        if (contadorReproducoes % 3 == 0) {
            exibirAnuncio();
        }
        
        // Chama o comportamento padrão de reprodução da classe pai
        super.reproduzirMusica(musica);
    }

    @Override
    public void criarPlaylist(String nome) {
        // Validação específica do usuário Free
        if (playlists.size() >= MAX_PLAYLISTS) {
            System.out.println("❌ Limite de playlists atingido!");
            System.out.println("💎 Assine Premium para playlists ilimitadas!");
            return;
        }
        super.criarPlaylist(nome); // Se não estourou o limite, cria usando o método do pai
    }

    private void exibirAnuncio() {
        System.out.println("\n==================================================");
        System.out.println("📢 ANÚNCIO: Assine Premium e ouça sem interrupções!");
        System.out.println("==================================================\n");
    }
}