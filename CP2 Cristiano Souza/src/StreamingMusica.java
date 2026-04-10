import java.util.ArrayList;
import java.util.Scanner;

// --- CLASSE PRINCIPAL ---
public class StreamingMusica {

    // Uso do construtor parametrizado para garantir o estado válido inicial
    private static ArrayList<Musica> listaGeral = new ArrayList<>();
    private static Usuario usuarioPrincipal = new Usuario("Cris");

    private static final String[] GENEROS_VALIDOS = {"Pop", "Rock", "Jazz", "Eletrônica", "Hip-Hop", "Clássica"};
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Removida a linha usuarioPrincipal.nome = "Cris" pois definir na linha 9
        adicionarMusicasTeste();

        int opcao;
        do {
            exibirMenu();
            opcao = lerOpcao();
            processarOpcao(opcao);
        } while (opcao != 0);

        // Uso do getter para acessar o nome privado
        System.out.println("\n🎵 Até logo, " + usuarioPrincipal.getNome() + "! 🎵");
        scanner.close();
    }

    public static void exibirMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("🎵 SISTEMA DE STREAMING - CP3 🎵");
        System.out.println("=".repeat(50));
        System.out.println("1. Cadastrar música");
        System.out.println("2. Listar todas as músicas");
        System.out.println("3. Buscar música");
        System.out.println("4. Criar playlist");
        System.out.println("5. Gerenciar playlists");
        System.out.println("6. Exibir estatísticas");
        System.out.println("0. Sair");
        System.out.print("Escolha: ");
    }

    public static int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void processarOpcao(int opcao) {
        switch (opcao) {
            case 1 -> cadastrarMusica();
            case 2 -> listarMusicas();
            case 3 -> buscarMusica();
            case 4 -> criarPlaylist();
            case 5 -> gerenciarPlaylists();
            case 6 -> exibirEstatisticas();
        }
    }

    public static void cadastrarMusica() {
        try {
            System.out.print("Título: ");
            String titulo = scanner.nextLine();
            System.out.print("Artista: ");
            String artista = scanner.nextLine();
            System.out.print("Duração (s): ");
            int duracao = Integer.parseInt(scanner.nextLine());

            System.out.println("Escolha o gênero (1-6):");
            for (int i = 0; i < GENEROS_VALIDOS.length; i++) System.out.println((i + 1) + ". " + GENEROS_VALIDOS[i]);
            int g = Integer.parseInt(scanner.nextLine());
            String genero = GENEROS_VALIDOS[g - 1];

            // Criando o objeto através do construtor parametrizado para garantir validações
            Musica m = new Musica(titulo, artista, duracao, genero);

            listaGeral.add(m);
            System.out.println("✅ Música cadastrada!");
        } catch (Exception e) {
            System.out.println("❌ Erro no cadastro. Verifique se os dados seguem as regras (Duração < 3600s).");
        }
    }

    public static void listarMusicas() {
        System.out.println("\n--- TODAS AS MÚSICAS ---");
        for (Musica m : listaGeral) m.exibir();
    }

    public static void buscarMusica() {
        System.out.print("Buscar por título ou artista: ");
        String busca = scanner.nextLine();
        for (Musica m : listaGeral) {
            if (m.contemTitulo(busca) || m.contemArtista(busca)) m.exibir();
        }
    }

    public static void criarPlaylist() {
        System.out.print("Nome da playlist: ");
        String nome = scanner.nextLine();
        usuarioPrincipal.criarPlaylist(nome);
        System.out.println("✅ Playlist criada!");
    }

    public static void gerenciarPlaylists() {
        System.out.println("\n--- MINHAS PLAYLISTS ---");
        usuarioPrincipal.listarPlaylists();

        // Uso de getter para verificar se a lista de playlists está vazia
        if (usuarioPrincipal.getPlaylists().isEmpty()) return;

        System.out.print("Selecione o número da playlist: ");
        int idx = lerOpcao() - 1;
        PlayList p = usuarioPrincipal.getPlaylist(idx);

        if (p != null) {
            System.out.println("1. Adicionar música | 2. Listar | 0. Voltar");
            int subOpcao = lerOpcao();
            if (subOpcao == 1) {
                listarMusicas();
                System.out.print("Número da música para adicionar: ");
                int mIdx = lerOpcao() - 1;
                if (mIdx >= 0 && mIdx < listaGeral.size()) {
                    p.adicionarMusica(listaGeral.get(mIdx));
                    System.out.println("✅ Adicionada!");
                }
            } else if (subOpcao == 2) {
                p.listarMusicas();
            }
        }
    }

    public static void exibirEstatisticas() {
        int total = listaGeral.size();
        int duracaoTotal = 0;
        for (Musica m : listaGeral) {
            // Acesso via getter para o atributo privado
            duracaoTotal += m.getDuracaoSegundos();
        }

        System.out.println("Total: " + total + " músicas");
        System.out.println("Duração Total: " + (duracaoTotal / 60) + " minutos");
    }

    public static void adicionarMusicasTeste() {
        // Uso do novo construtor para as músicas de teste
        listaGeral.add(new Musica("Bohemian Rhapsody", "Queen", 354, "Rock"));
        listaGeral.add(new Musica("Billie Jean", "Michael Jackson", 293, "Pop"));
    }
}