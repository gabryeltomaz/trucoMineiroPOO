public class Dupla {
    private Jogador jogador1;
    private Jogador jogador2;
    private int pontos;
    private int quedasJogadas;
    private int quedasGanhas;
    private String nome;

    public Dupla(Jogador jogador1, Jogador jogador2, String nome) {
        this.jogador1 = jogador1;
        this.jogador2 = jogador2;
        this.nome = nome;
        this.pontos = 0;
        this.quedasJogadas = 0;
        this.quedasGanhas = 0;
    }

    public Jogador getJogador1() {
        return jogador1;
    }

    public Jogador getJogador2() {
        return jogador2;
    }

    public int getPontos() {
        return pontos;
    }

    public void adicionarPontos(int pontos) {
        this.pontos += pontos;
    }

    public void resetarPontos() {
        this.pontos = 0;
    }

    public int getQuedasJogadas() {
        return quedasJogadas;
    }

    public void incrementarQuedasJogadas() {
        this.quedasJogadas++;
    }

    public int getQuedasGanhas() {
        return quedasGanhas;
    }

    public void incrementarQuedasGanhas() {
        this.quedasGanhas++;
    }

    public String getNome() {
        return nome;
    }

    public boolean contemJogador(Jogador jogador) {
        return jogador1.equals(jogador) || jogador2.equals(jogador);
    }

    public Jogador getParceiro(Jogador jogador) {
        if (jogador.equals(jogador1)) {
            return jogador2;
        } else if (jogador.equals(jogador2)) {
            return jogador1;
        }
        return null;
    }

    @Override
    public String toString() {
        return nome + " (" + jogador1.getNome() + " e " + jogador2.getNome() + ")";
    }
}