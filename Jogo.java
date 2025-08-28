import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Jogo {
    private Dupla dupla1;
    private Dupla dupla2;
    private Baralho baralho;
    private int valorAposta;
    private List<Carta> cartasMesa;
    private int vazasGanhasDupla1;
    private int vazasGanhasDupla2;
    private Jogador jogadorAtual;
    private boolean trucoAtivo;
    private boolean maoDeDez;
    private int indiceJogadorAtual;
    private Jogador[] ordemJogadores;
    private int jogadasNaVaza;
    private Jogador ultimoDesafiante;
    private Scanner scanner;

    public Jogo(Dupla dupla1, Dupla dupla2) {
        this.dupla1 = dupla1;
        this.dupla2 = dupla2;
        this.baralho = new Baralho();
        this.valorAposta = 1;
        this.cartasMesa = new ArrayList<>();
        this.vazasGanhasDupla1 = 0;
        this.vazasGanhasDupla2 = 0;
        this.trucoAtivo = false;
        this.maoDeDez = false;
        this.jogadasNaVaza = 0;
        this.ultimoDesafiante = null;
        this.scanner = new Scanner(System.in);

        this.ordemJogadores = new Jogador[]{
                dupla1.getJogador1(), dupla2.getJogador1(),
                dupla1.getJogador2(), dupla2.getJogador2()
        };
        this.indiceJogadorAtual = 0;
        this.jogadorAtual = ordemJogadores[0];
    }

    public void iniciarNovaMao() {
        baralho.reiniciar();
        cartasMesa.clear();
        vazasGanhasDupla1 = 0;
        vazasGanhasDupla2 = 0;
        valorAposta = 1;
        trucoAtivo = false;
        jogadasNaVaza = 0;
        ultimoDesafiante = null;

        for (Jogador jogador : ordemJogadores) {
            jogador.limparMao();
            jogador.resetarAcoes();
        }

        for (Jogador jogador : ordemJogadores) {
            baralho.distribuir(jogador);
        }

        maoDeDez = (dupla1.getPontos() >= 10 || dupla2.getPontos() >= 10);

        indiceJogadorAtual = 0;
        jogadorAtual = ordemJogadores[0];

        configurarAcoesJogadorAtual();
    }

    private void configurarAcoesJogadorAtual() {
        jogadorAtual.resetarAcoes();
        jogadorAtual.setPodeJogarCarta(true);

        if (!trucoAtivo && !maoDeDez) {
            jogadorAtual.setPodeTrucar(true);
        }

        if (trucoAtivo) {
            configurarAcoesRespostaTruco();
        }
    }

    private void configurarAcoesRespostaTruco() {
        boolean ehAdversario = !ehParceiro(ultimoDesafiante, jogadorAtual);

        if (ehAdversario) {
            jogadorAtual.setPodeAceitarTruco(true);
            jogadorAtual.setPodeRecusarTruco(true);

            if (valorAposta == 3) {
                jogadorAtual.setPodePedirSeis(true);
            } else if (valorAposta == 6) {
                jogadorAtual.setPodePedirNove(true);
            } else if (valorAposta == 9) {
                jogadorAtual.setPodePedirDoze(true);
            }
        } else {
            jogadorAtual.setPodeJogarCarta(true);
        }
    }

    private boolean ehParceiro(Jogador jogador1, Jogador jogador2) {
        return dupla1.contemJogador(jogador1) && dupla1.contemJogador(jogador2) ||
                dupla2.contemJogador(jogador1) && dupla2.contemJogador(jogador2);
    }

    public void processarTurno() {
        System.out.println("\n=== VEZ DE " + jogadorAtual.getNome().toUpperCase() + " ===");
        System.out.println("Placar: " + dupla1.getNome() + " " + dupla1.getPontos() +
                " x " + dupla2.getPontos() + " " + dupla2.getNome());
        System.out.println("Valor da aposta: " + valorAposta);

        jogadorAtual.exibirMao();
        jogadorAtual.exibirAcoesDisponiveis();

        System.out.print("Escolha uma ação: ");
        String acao = scanner.nextLine();
        processarAcao(acao);
    }

    public void processarAcao(String acao) {
        switch (acao.toUpperCase()) {
            case "J":
                System.out.print("Escolha uma carta (1-" + jogadorAtual.getMao().size() + "): ");
                try {
                    int indiceCarta = Integer.parseInt(scanner.nextLine()) - 1;
                    jogarCarta(indiceCarta);
                } catch (NumberFormatException e) {
                    System.out.println("Entrada inválida! Jogando a primeira carta.");
                    jogarCarta(0);
                }
                break;
            case "T": trucar(); break;
            case "A": aceitarTruco(); break;
            case "R": recusarTruco(); break;
            case "6": aumentarAposta(6); break;
            case "9": aumentarAposta(9); break;
            case "12": aumentarAposta(12); break;
            default:
                System.out.println("Ação inválida! Tente novamente.");
                processarTurno();
                break;
        }
    }

    public void jogarCarta(int indiceCarta) {
        if (indiceCarta < 0 || indiceCarta >= jogadorAtual.getMao().size()) {
            System.out.println("Índice inválido! Jogando a primeira carta.");
            indiceCarta = 0;
        }

        Carta carta = jogadorAtual.descartar(indiceCarta);
        if (carta != null) {
            cartasMesa.add(carta);
            System.out.println(jogadorAtual.getNome() + " jogou: " + carta);
            jogadasNaVaza++;
        } else {
            System.out.println("Erro ao jogar carta!");
        }

        if (jogadasNaVaza == 4) {
            finalizarVaza();
        } else {
            proximoJogador();
        }
    }

    public void trucar() {
        if (maoDeDez && (dupla1.contemJogador(jogadorAtual) && dupla1.getPontos() >= 10 ||
                dupla2.contemJogador(jogadorAtual) && dupla2.getPontos() >= 10)) {
            System.out.println("ERRO: Não pode trucar na mão de dez! Perdeu a mão.");
            Dupla perdedora = dupla1.contemJogador(jogadorAtual) ? dupla1 : dupla2;
            Dupla vencedora = (perdedora == dupla1) ? dupla2 : dupla1;
            vencedora.adicionarPontos(1);
            finalizarMao();
            return;
        }

        trucoAtivo = true;
        ultimoDesafiante = jogadorAtual;

        if (valorAposta == 1) valorAposta = 3;

        System.out.println(jogadorAtual.getNome() + " gritou: TRUCO! (" + valorAposta + " pontos)");
        proximoJogador();
    }

    public void aceitarTruco() {
        System.out.println(jogadorAtual.getNome() + " aceitou o truco!");
        trucoAtivo = false;
        ultimoDesafiante = null;

        for (Jogador jogador : ordemJogadores) {
            jogador.resetarAcoes();
            jogador.setPodeJogarCarta(true);
        }
    }

    public void recusarTruco() {
        System.out.println(jogadorAtual.getNome() + " recusou o truco!");

        int pontosGanhos = 1;
        if (valorAposta == 3) pontosGanhos = 1;
        else if (valorAposta == 6) pontosGanhos = 3;
        else if (valorAposta == 9) pontosGanhos = 6;

        Dupla desafiante = dupla1.contemJogador(ultimoDesafiante) ? dupla1 : dupla2;
        desafiante.adicionarPontos(pontosGanhos);

        System.out.println(desafiante.getNome() + " ganhou " + pontosGanhos + " ponto(s)!");
        finalizarMao();
    }

    public void aumentarAposta(int novoValor) {
        trucoAtivo = true;
        ultimoDesafiante = jogadorAtual;
        valorAposta = novoValor;

        String grito = "";
        if (novoValor == 6) grito = "SEIS";
        else if (novoValor == 9) grito = "NOVE";
        else if (novoValor == 12) grito = "DOZE";

        System.out.println(jogadorAtual.getNome() + " gritou: " + grito + "! (" + valorAposta + " pontos)");
        proximoJogador();
    }

    private void finalizarVaza() {
        Carta cartaVencedora = cartasMesa.get(0);
        int indiceVencedor = 0;

        for (int i = 1; i < cartasMesa.size(); i++) {
            if (cartasMesa.get(i).comparar(cartaVencedora) > 0) {
                cartaVencedora = cartasMesa.get(i);
                indiceVencedor = i;
            }
        }

        Jogador jogadorVencedor = ordemJogadores[indiceVencedor];
        System.out.println(jogadorVencedor.getNome() + " venceu a vaza com " + cartaVencedora);

        if (dupla1.contemJogador(jogadorVencedor)) {
            vazasGanhasDupla1++;
        } else {
            vazasGanhasDupla2++;
        }

        cartasMesa.clear();
        jogadasNaVaza = 0;

        for (int i = 0; i < ordemJogadores.length; i++) {
            if (ordemJogadores[i] == jogadorVencedor) {
                indiceJogadorAtual = i;
                jogadorAtual = ordemJogadores[i];
                break;
            }
        }

        if (vazasGanhasDupla1 >= 2 || vazasGanhasDupla2 >= 2) {
            finalizarMao();
        } else {
            configurarAcoesJogadorAtual();
        }
    }

    private void finalizarMao() {
        Dupla vencedora = null;

        if (vazasGanhasDupla1 > vazasGanhasDupla2) {
            vencedora = dupla1;
        } else if (vazasGanhasDupla2 > vazasGanhasDupla1) {
            vencedora = dupla2;
        } else {
            vencedora = resolverEmpate();
        }

        System.out.println(vencedora.getNome() + " venceu a mão e ganhou " + valorAposta + " pontos!");
        vencedora.adicionarPontos(valorAposta);

        if (dupla1.getPontos() >= 12 || dupla2.getPontos() >= 12) {
            finalizarJogo();
        } else {
            iniciarNovaMao();
        }
    }

    private Dupla resolverEmpate() {
        return dupla1.contemJogador(ordemJogadores[0]) ? dupla2 : dupla1;
    }

    private void finalizarJogo() {
        Dupla vencedora = (dupla1.getPontos() >= 12) ? dupla1 : dupla2;
        vencedora.incrementarQuedasGanhas();
        dupla1.incrementarQuedasJogadas();
        dupla2.incrementarQuedasJogadas();

        System.out.println("\n=== FIM DO JOGO ===");
        System.out.println("Vencedor: " + vencedora.getNome());
        System.out.println("Placar final: " + dupla1.getNome() + " " +
                dupla1.getPontos() + " x " +
                dupla2.getPontos() + " " +
                dupla2.getNome());
    }

    private void proximoJogador() {
        indiceJogadorAtual = (indiceJogadorAtual + 1) % 4;
        jogadorAtual = ordemJogadores[indiceJogadorAtual];
        configurarAcoesJogadorAtual();
    }

    public Dupla getDupla1() { return dupla1; }
    public Dupla getDupla2() { return dupla2; }
    public int getPontosDupla1() { return dupla1.getPontos(); }
    public int getPontosDupla2() { return dupla2.getPontos(); }
    public Jogador getJogadorAtual() { return jogadorAtual; }
    public boolean isTrucoAtivo() { return trucoAtivo; }
    public int getValorAposta() { return valorAposta; }
}