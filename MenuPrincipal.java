import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MenuPrincipal {
    private List<Jogador> jogadores;
    private List<Dupla> duplas;
    private Jogo jogoAtual;
    private Scanner scanner;

    public MenuPrincipal() {
        this.jogadores = new ArrayList<>();
        this.duplas = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public void exibirMenu() {
        int opcao;
        do {
            System.out.println("\n=== MENU PRINCIPAL TRUCO ===");
            System.out.println("1. Cadastrar jogador");
            System.out.println("2. Listar jogadores");
            System.out.println("3. Cadastrar dupla");
            System.out.println("4. Listar duplas");
            System.out.println("5. Iniciar jogo");
            System.out.println("6. Estatísticas");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1: cadastrarJogador(); break;
                case 2: listarJogadores(); break;
                case 3: cadastrarDupla(); break;
                case 4: listarDuplas(); break;
                case 5: iniciarJogo(); break;
                case 6: exibirEstatisticas(); break;
                case 0: System.out.println("Saindo..."); break;
                default: System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void cadastrarJogador() {
        System.out.print("Digite o nome do jogador: ");
        String nome = scanner.nextLine();

        Jogador jogador = new Jogador(nome);
        jogadores.add(jogador);
        System.out.println("Jogador '" + nome + "' cadastrado com sucesso!");
    }

    private void listarJogadores() {
        System.out.println("\n=== JOGADORES CADASTRADOS ===");
        if (jogadores.isEmpty()) {
            System.out.println("Nenhum jogador cadastrado.");
            return;
        }

        for (int i = 0; i < jogadores.size(); i++) {
            System.out.println((i + 1) + ". " + jogadores.get(i).getNome());
        }
    }

    private void cadastrarDupla() {
        if (jogadores.size() < 2) {
            System.out.println("É necessário cadastrar pelo menos 2 jogadores primeiro.");
            return;
        }

        listarJogadores();
        System.out.print("Digite o número do primeiro jogador: ");
        int idx1 = scanner.nextInt() - 1;

        System.out.print("Digite o número do segundo jogador: ");
        int idx2 = scanner.nextInt() - 1;
        scanner.nextLine();

        if (idx1 < 0 || idx1 >= jogadores.size() || idx2 < 0 || idx2 >= jogadores.size() || idx1 == idx2) {
            System.out.println("Índices inválidos!");
            return;
        }

        System.out.print("Digite o nome da dupla: ");
        String nomeDupla = scanner.nextLine();

        Dupla dupla = new Dupla(jogadores.get(idx1), jogadores.get(idx2), nomeDupla);
        duplas.add(dupla);
        System.out.println("Dupla '" + nomeDupla + "' cadastrada com sucesso!");
    }

    private void listarDuplas() {
        System.out.println("\n=== DUPLAS CADASTRADAS ===");
        if (duplas.isEmpty()) {
            System.out.println("Nenhuma dupla cadastrada.");
            return;
        }

        for (int i = 0; i < duplas.size(); i++) {
            Dupla dupla = duplas.get(i);
            System.out.println((i + 1) + ". " + dupla.getNome() +
                    " - " + dupla.getJogador1().getNome() +
                    " & " + dupla.getJogador2().getNome());
        }
    }

    private void iniciarJogo() {
        if (duplas.size() < 2) {
            System.out.println("É necessário cadastrar pelo menos 2 duplas.");
            return;
        }

        listarDuplas();
        System.out.print("Selecione a primeira dupla: ");
        int idx1 = scanner.nextInt() - 1;

        System.out.print("Selecione a segunda dupla: ");
        int idx2 = scanner.nextInt() - 1;
        scanner.nextLine();

        if (idx1 < 0 || idx1 >= duplas.size() || idx2 < 0 || idx2 >= duplas.size() || idx1 == idx2) {
            System.out.println("Seleção inválida!");
            return;
        }

        Dupla dupla1 = duplas.get(idx1);
        Dupla dupla2 = duplas.get(idx2);

        jogoAtual = new Jogo(dupla1, dupla2);
        System.out.println("Jogo iniciado: " + dupla1.getNome() + " vs " + dupla2.getNome());

        jogarPartida();
    }

    private void jogarPartida() {
        jogoAtual.iniciarNovaMao();

        while (jogoAtual.getPontosDupla1() < 12 && jogoAtual.getPontosDupla2() < 12) {
            jogoAtual.processarTurno();

            if (jogoAtual.getPontosDupla1() >= 12 || jogoAtual.getPontosDupla2() >= 12) {
                break;
            }
        }

        System.out.println("\n=== FIM DA PARTIDA ===");
        System.out.println("Placar final: " +
                jogoAtual.getDupla1().getNome() + " " + jogoAtual.getPontosDupla1() +
                " x " +
                jogoAtual.getPontosDupla2() + " " + jogoAtual.getDupla2().getNome());
    }

    private void exibirEstatisticas() {
        System.out.println("\n=== ESTATÍSTICAS ===");

        System.out.println("\nJogadores:");
        for (Jogador jogador : jogadores) {
            System.out.println("- " + jogador.getNome());
        }

        System.out.println("\nDuplas:");
        for (Dupla dupla : duplas) {
            System.out.println("- " + dupla.getNome() +
                    ": " + dupla.getQuedasGanhas() +
                    " vitórias em " + dupla.getQuedasJogadas() + " partidas");
        }
    }

    public static void main(String[] args) {
        MenuPrincipal menu = new MenuPrincipal();
        menu.exibirMenu();
    }
}