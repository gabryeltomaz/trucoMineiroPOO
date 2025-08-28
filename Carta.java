public class Carta {
    private String valor;
    private String naipe;
    private int forca;

    public Carta(String valor, String naipe) {
        this.valor = valor;
        this.naipe = naipe;
        this.forca = calcularForca();
    }

    private int calcularForca(){
        if (valor.equals("4") && naipe.equals("Paus")) return 14;
        if (valor.equals("7") && naipe.equals("Copas")) return 13;
        if (valor.equals("Ás") && naipe.equals("Espadas")) return 12;
        if (valor.equals("7") && naipe.equals("Ouros")) return 11;

        switch(valor) {
            case "3": return 10;
            case "2": return 9;
            case "Ás": return 8;
            case "Rei": return 7;
            case "Valete": return 6;
            case "Dama": return 5;
            case "7": return 4;
            default: return 0;
        }
    }

    public int getForca() {
        return forca;
    }

    public String getValor() {
        return valor;
    }

    public String getNaipe() {
        return naipe;
    }

    @Override
    public String toString() {
        return valor + " de " + naipe;
    }

    public int comparar(Carta outra) {
        return Integer.compare(this.forca, outra.forca);
    }

    public boolean isManilha() {
        return forca >= 11;
    }
}