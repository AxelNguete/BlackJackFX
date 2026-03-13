package levi.blackjackfx.model;

public enum Figura {
    ASSO(" A", 1), DUE(" 2", 2), TRE(" 3", 3), QUATTRO(" 4", 4), CINQUE(" 5", 5),
    SEI(" 6", 6), SETTE(" 7", 7), OTTO(" 8", 8), NOVE(" 9", 9), DIECI("10", 10),
    JACK(" J", 11), QUEEN(" Q", 12), KING(" K", 13);
    private String simbolo;
    private int valore;

    Figura(String simbolo, int valore){
        this.simbolo = simbolo;
        this.valore = valore;
    }

    public int getValore() {
        return valore;
    }

    public String getSimbolo() {
        return simbolo;
    }
}
