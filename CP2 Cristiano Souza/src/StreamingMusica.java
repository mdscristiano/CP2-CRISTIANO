import java.util.ArrayList;
import java.util.Scanner;

public class StreamingMusica {
    private static ArrayList<Musica> listaGeral = new ArrayList<>();
    private static Usuario usuarioPrincipal; // Pode guardar tanto Free quanto Premium!
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        adicionarMusicasTeste();
        
        // 1. Tela de Escolha do Tipo de Conta (Nova Funcionalidade)
        inicializarUsuario();

        // 2. Loop de Menus Dinâmicos
        int opcao;
        do {
            if (usuarioPrincipal instanceof UsuarioPremium) {
                exibirMenuPremium();
                opcao = lerOpcao();
                processarOpcaoPremium(opcao);
            } else {
                exibirMenuFree();
                opcao = lerOpcao();
                processarOpcaoFree(opcao);
            }
        } while (opcao != 0);

        System.out.println("\n🎵 Até logo, " + usuarioPrincipal.getNome() + "! 🎵");
        scanner.close();
    }

    // --- NOVA TELA DE LOGIN ---
    public static void inicializarUsuario() {
        System.out.println("=== BEM-VINDO AO STREAMING ===");
        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();
        System.out.print("Digite seu email: ");
        String email = scanner.nextLine();

        System.out.println("\nEscolha o tipo de conta:");
        System.out.println("1. Free (Gratuito)");
        System.out.println("2. Premium (Pago)");
        System.out.print("Escolha: ");
        int tipo = lerOpcao();

        if (tipo == 2) {
            System.out.println("\nEscolha o plano Premium:");
            System.out.println("1. Mensal (R$ 19,90)\n2. Anual (R$ 199,00)\n3. Familiar (R$ 29,90)");
            System.out.print("Escolha: ");
            int planoOp = lerOpcao();
            String plano = (planoOp == 2) ? "Anual" : (planoOp == 3) ? "Familiar" : "Mensal";
            
            // Instancia a subclasse Premium
            usuarioPrincipal = new UsuarioPremium(nome, email, plano);
            System.out.println("\n✅ Conta Premium criada com sucesso!");
        } else {
            // Instancia a subclasse Free
            usuarioPrincipal = new UsuarioFree(nome, email);
            System.out.println("\n✅ Conta Free criada com sucesso!");
        }
    }

    // --- MENUS ---
    public static void exibirMenuFree() {
        System.out.println("\n--- Menu Free ---");
        System.out.println("1. Reproduzir música");
        System.out.println("2. Ver histórico");
        System.out.println("3. Criar playlist (máx. 3)");
        System.out.println("4. 💎 Fazer upgrade para Premium");
        System.out.println("0. Sair");
        System.out.print("Escolha: ");
    }

    public static void exibirMenuPremium() {
        System.out.println("\n--- Menu Premium ---");
        System.out.println("1. Reproduzir música (Alta Qualidade)");
        System.out.println("2. Ver histórico");
        System.out.println("3. Criar playlist (ilimitado)");
        System.out.println("4. Baixar música");
        System.out.println("5. Ver músicas baixadas");
        System.out.println("0. Sair");
        System.out.print("Escolha: ");
    }

    // --- PROCESSAMENTO ---
    public static void processarOpcaoFree(int opcao) {
        switch (opcao) {
            case 1:
                reproduzirMenu();
                break;
            case 2:
                usuarioPrincipal.exibirHistorico();
                break;
            case 3:
                criarPlaylist();
                break;
            case 4:
                fazerUpgrade();
                break;
        }
    }

    public static void processarOpcaoPremium(int opcao) {
        switch (opcao) {
            case 1:
                reproduzirMenu();
                break;
            case 2:
                usuarioPrincipal.exibirHistorico();
                break;
            case 3:
                criarPlaylist();
                break;
            case 4:
                baixarMusicaMenu();
                break;
            case 5:
                ((UsuarioPremium) usuarioPrincipal).listarMusicasBaixadas();
                break;
        }
    }

    // --- FUNÇÕES DE AÇÃO ---
    public static void reproduzirMenu() {
        listarCatalogo();
        System.out.print("Número da música para reproduzir: ");
        int idx = lerOpcao() - 1;
        if (idx >= 0 && idx < listaGeral.size()) {
            usuarioPrincipal.reproduzirMusica(listaGeral.get(idx)); // O Java decide sozinho se usa o método Free ou Premium (Polimorfismo básico!)
        }
    }

    public static void baixarMusicaMenu() {
        listarCatalogo();
        System.out.print("Número da música para baixar: ");
        int idx = lerOpcao() - 1;
        if (idx >= 0 && idx < listaGeral.size()) {
            // Precisamos fazer um "Cast" para dizer ao Java que temos certeza que ele é Premium aqui
            ((UsuarioPremium) usuarioPrincipal).baixarMusica(listaGeral.get(idx));
        }
    }

    public static void fazerUpgrade() {
        System.out.println("\n💎 Fazendo upgrade para Premium...");
        System.out.println("1. Mensal\n2. Anual\n3. Familiar");
        System.out.print("Escolha o plano: ");
        int p = lerOpcao();
        String plano = (p == 2) ? "Anual" : "Mensal";

        // Cria o novo objeto Premium, passando os dados do antigo
        UsuarioPremium novoUsuario = new UsuarioPremium(usuarioPrincipal.getNome(), usuarioPrincipal.getEmail(), plano);
        // Transfere o histórico e playlists do free para o premium
        novoUsuario.historicoReproducao = usuarioPrincipal.historicoReproducao;
        novoUsuario.playlists = usuarioPrincipal.playlists;
        
        usuarioPrincipal = novoUsuario; // Substitui o usuário atual
        System.out.println("✅ Upgrade concluído! Aproveite o Premium.");
    }

    public static void criarPlaylist() {
        System.out.print("Nome da playlist: ");
        String nome = scanner.nextLine();
        usuarioPrincipal.criarPlaylist(nome);
    }

    public static void listarCatalogo() {
        System.out.println("\n--- CATÁLOGO DE MÚSICAS ---");
        for (int i = 0; i < listaGeral.size(); i++) {
            System.out.print((i + 1) + ". ");
            listaGeral.get(i).exibir();
        }
    }

    public static int lerOpcao() {
        try { return Integer.parseInt(scanner.nextLine()); } 
        catch (NumberFormatException e) { return -1; }
    }

    public static void adicionarMusicasTeste() {
        listaGeral.add(new Musica("Bohemian Rhapsody", "Queen", 354, "Rock"));
        listaGeral.add(new Musica("Billie Jean", "Michael Jackson", 293, "Pop"));
        listaGeral.add(new Musica("Blinding Lights", "The Weeknd", 200, "Pop"));
        listaGeral.add(new Musica("Hotel California", "Eagles", 390, "Rock"));
    }
}