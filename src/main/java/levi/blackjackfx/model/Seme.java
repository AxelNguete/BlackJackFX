package levi.blackjackfx.model;

public enum Seme {
    FIORI('♣'), PICCHE('♠'),
    CUORI('♥'), QUADRI('♦');
    private char simbolo;

    Seme(char simbolo){
        this.simbolo = simbolo;
    }

    public char getSimbolo(){
        return simbolo;
    }

}
