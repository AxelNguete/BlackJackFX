package levi.blackjackfx.model;

public class Partita {
    private GruppoDiCarte mazzo;
    private GruppoDiCarte mano;
    private GruppoDiCarte banco;
    private int puntiBanco;
    private int puntiGiocatore;
    private String messaggio;
    private boolean inGame;

    public Partita() {
        mazzo = new GruppoDiCarte();
        mano = new GruppoDiCarte();
        banco = new GruppoDiCarte();
        mazzo.creaMazzo();
        inGame = true;
        puntiGiocatore = 0;
        puntiBanco = 0;
        messaggio = "";
    }

    public void hit(){
        mano.assegnaCarte(GruppoDiCarte.pesca(mazzo));
        if(mano.getValore() > 21){
            messaggio = "Ha vinto il banco :(";
            puntiBanco++;
            inGame = false;
        }else{
            inGame = true;
        }
    }

    public void stand(){
        do{
            banco.assegnaCarte(GruppoDiCarte.pesca(mazzo));
        }while(banco.getValore() < 17);
        if(banco.getValore() > 21){
            messaggio = "Hai vinto :)";
            puntiGiocatore++;
        }else if(banco.getValore() >= mano.getValore()){
            messaggio = "Ha vinto il banco :(";
            puntiBanco++;
        }else{
            messaggio = "Hai vinto :)";
            puntiGiocatore++;
        }
        inGame = false;
    }

    public void nuovaMano(){
        GruppoDiCarte.start(mano, banco, mazzo);
        mazzo.mescola();
        for(int i = 0; i < 2; i++){
            mano.assegnaCarte(GruppoDiCarte.pesca(mazzo));
            banco.assegnaCarte(GruppoDiCarte.pesca(mazzo));
        }
        messaggio = "Seleziona un'opzione";
        inGame = true;
    }

    public GruppoDiCarte getMano() {
        return mano;
    }

    public GruppoDiCarte getBanco() {
        return banco;
    }

    public int getPuntiBanco() {
        return puntiBanco;
    }

    public int getPuntiGiocatore() {
        return puntiGiocatore;
    }

    public boolean isInGame(){
        return inGame;
    }

    public String getMessaggio(){
        return messaggio;
    }

    @Override
    public String toString(){
        String sup = banco.getCarte().toString();
        if(!inGame){
            sup = "[ ??," + sup.substring(6);
        }
        String s = "Mano: " + mano.getCarte() + "\nPunti Giocatore: " + puntiGiocatore + "\n\nBanco: " + sup + "\nPunti Banco: " + puntiBanco;
        return s;
    }

}
