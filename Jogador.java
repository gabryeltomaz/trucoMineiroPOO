import java.util.ArrayList;
import java.util.List;

public class Jogador {
    private String nome;
    private List<Carta> mao;
    private boolean podeJogarCarta;
    private boolean podeTrucar;
    private boolean podeAceitarTruco;
    private boolean podeRecusarTruco;
    private boolean podePedirSeis;
    private boolean podePedirNove;
    private boolean podePedirDoze;

    public Jogador(String nome) {
        this.nome = nome;
        this.mao = new ArrayList<>();
        resetarAcoes();
    }

    public String getNome() {
        return nome;
    }

    public List<Carta> getMao() {
        return mao;
    }

    public void receberCarta(Carta carta) {
        mao.add(carta);
    }

    public void limparMao() {
        mao.clear();
    }

    public Carta descartar(int indice) {
        if (indice >= 0 && indice < mao.size()) {
            return mao.remove(indice);
        }
        return null;
    }

    public boolean isPodeJogarCarta() {
        return podeJogarCarta;
    }

    public void setPodeJogarCarta(boolean pode) {
        this.podeJogarCarta = pode;
    }

    public boolean isPodeTrucar() {
        return podeTrucar;
    }

    public void setPodeTrucar(boolean pode) {
        this.podeTrucar = pode;
    }

    public boolean isPodeAceitarTruco() {
        return podeAceitarTruco;
    }

    public void setPodeAceitarTruco(boolean pode) {
        this.podeAceitarTruco = pode;
    }

    public boolean isPodeRecusarTruco() {
        return podeRecusarTruco;
    }

    public void setPodeRecusarTruco(boolean pode) {
        this.podeRecusarTruco = pode;
    }

    public boolean isPodePedirSeis() {
        return podePedirSeis;
    }

    public void setPodePedirSeis(boolean pode) {
        this.podePedirSeis = pode;
    }

    public boolean isPodePedirNove() {
        return podePedirNove;
    }

    public void setPodePedirNove(boolean pode) {
        this.podePedirNove = pode;
    }

    public boolean isPodePedirDoze() {
        return podePedirDoze;
    }

    public void setPodePedirDoze(boolean pode) {
        this.podePedirDoze = pode;
    }

    public void resetarAcoes() {
        this.podeJogarCarta = false;
        this.podeTrucar = false;
        this.podeAceitarTruco = false;
        this.podeRecusarTruco = false;
        this.podePedirSeis = false;
        this.podePedirNove = false;
        this.podePedirDoze = false;
    }

    public void exibirMao() {
        System.out.println("\n--- Cartas de " + nome + " ---");
        for (int i = 0; i < mao.size(); i++) {
            Carta carta = mao.get(i);
            String forcaInfo = carta.isManilha() ? " (MANILHA)" : "";
            System.out.println((i + 1) + ". " + carta + forcaInfo);
        }
    }

    public void exibirAcoesDisponiveis() {
        System.out.println("\nAções disponíveis:");
        if (podeJogarCarta) {
            System.out.println("J - Jogar carta");
            System.out.println("   Cartas disponíveis:");
            for (int i = 0; i < mao.size(); i++) {
                System.out.println("      " + (i + 1) + ". " + mao.get(i));
            }
        }
        if (podeTrucar) System.out.println("T - Trucar (3 pontos)");
        if (podeAceitarTruco) System.out.println("A - Aceitar truco");
        if (podeRecusarTruco) System.out.println("R - Recusar truco (correr)");
        if (podePedirSeis) System.out.println("6 - Pedir seis (6 pontos)");
        if (podePedirNove) System.out.println("9 - Pedir nove (9 pontos)");
        if (podePedirDoze) System.out.println("12 - Pedir doze (12 pontos)");
    }

    @Override
    public String toString() {
        return nome;
    }
}