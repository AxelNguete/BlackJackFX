package levi.blackjackfx.model;

public class Carta {
    private Seme seme;
    private Figura figura;
    private int valore;

    public Carta(Seme seme, Figura figura) {
        this.seme = seme;
        this.figura = figura;
        this.valore = figura.getValore(); 
    }

    public Seme getSeme() {
        return seme;
    }

    public Figura getFigura() {
        return figura;
    }

    public int getValore() {
        return valore;
    }

    @Override
    public String toString(){
        return figura.getSimbolo() + seme.getSimbolo();
    }
}
