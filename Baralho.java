import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Baralho {
    private List<Carta> cartas;

    public Baralho() {
        cartas = new ArrayList<>();
        inicializar();
    }

    private void inicializar() {
        String[] naipes = {"Paus", "Copas", "Espadas", "Ouros"};

        String[] valores = {"4", "7", "Q", "J", "K", "A", "2", "3"};

        for (String naipe : naipes) {
            for (String valor : valores){
                if (devePularCarta(valor, naipe)) {
                    continue;
                }

                String valorCompleto = converterValor(valor);
                cartas.add(new Carta(valorCompleto, naipe));
            }
        }

        System.out.println("Baralho criado com " + cartas.size() + " cartas");
    }

    private boolean devePularCarta(String valor, String naipe) {
        if (valor.equals("6") || valor.equals("5")) {
            return true;
        }

        if (valor.equals("7") && (naipe.equals("Paus") || naipe.equals("Espadas"))) {
            return true;
        }

        if (valor.equals("4") && !naipe.equals("Paus")) {
            return true;
        }

        return false;
    }

    private String converterValor(String valorAbreviado) {
        switch (valorAbreviado) {
            case "Q": return "Dama";
            case "J": return "Valete";
            case "K": return "Rei";
            case "A": return "Ás";
            default: return valorAbreviado;
        }
    }

    public void embaralhar() {
        Collections.shuffle(cartas);
    }

    public Carta comprar() {
        if (cartas.isEmpty()) {
            return null;
        }
        return cartas.remove(0);
    }

    public void distribuir(Jogador jogador) {
        for (int i = 0; i < 3; i++) {
            Carta carta = comprar();
            if (carta != null) {
                jogador.receberCarta(carta);
            }
        }
    }

    public int tamanho() {
        return cartas.size();
    }

    public void reiniciar() {
        cartas.clear();
        inicializar();
        embaralhar();
    }
}