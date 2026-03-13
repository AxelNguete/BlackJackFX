package levi.blackjackfx.model;

import java.util.ArrayList;
import java.util.Collections;

public class GruppoDiCarte {
    private ArrayList<Carta> carte;

    public GruppoDiCarte() {
        carte = new ArrayList<>();
    }

    public void creaMazzo(){
        carte.clear();
        for(Figura figura : Figura.values()){
            for(Seme seme : Seme.values()){
                carte.add(new Carta(seme, figura));
            }
        }
    }

    public ArrayList<Carta> getCarte() {
        return carte;
    }

    public int getValore(){
        int valore = 0;
        boolean asso = false;
        for(Carta carta: carte){
            valore += carta.getValore();
            if(carta.getFigura() == Figura.ASSO){
                asso = true;
            }
        }
        if(asso && valore <= 10){
            valore += 10;
        }
        return valore;
    }

    public void mescola(){
        Collections.shuffle(carte);
    }

    public static Carta pesca(GruppoDiCarte mazzo){
        return mazzo.carte.remove(0);
    }

    public void assegnaCarte(Carta c){
        carte.add(c);
    }

    public static void start(GruppoDiCarte mano, GruppoDiCarte banco, GruppoDiCarte mazzo){
        mano.carte.clear();
        banco.carte.clear();
        mazzo.carte.clear();
        mazzo.creaMazzo();
    }

}
