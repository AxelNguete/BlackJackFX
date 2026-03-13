package levi.blackjackfx.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import levi.blackjackfx.MainApplication;
import levi.blackjackfx.model.Carta;
import levi.blackjackfx.model.Partita;
import levi.blackjackfx.modelFX.PartitaFX;

public class MainController {

    private PartitaFX partita;

    public MainController(){
        Image imgMazzo = new Image(MainApplication.class.getResource("imgs/cards.png").toExternalForm());
        Image back = new Image(MainApplication.class.getResource("imgs/card_back.png").toExternalForm());

        partita = new PartitaFX(back, imgMazzo);
    }

    public void initialize(){
        NewBtn.setDisable(false);
        StandBtn.setDisable(true);
        HitBtn.setDisable(true);
        mano.setText("Carte giocatore:");
        banco.setText("Carte banco:");
    }

    public void aggiorna(){
        player.getChildren().clear();
        bancoH.getChildren().clear();

        punti.setText("Punti Giocatore: " + partita.getPuntiGiocatore() + "\tPunti Banco: " + partita.getPuntiBanco());

        messaggio.setText(partita.getMessaggio());
        if (partita.isInGame()){
            StandBtn.setDisable(false);
            HitBtn.setDisable(false);
            NewBtn.setDisable(true);
        }else{
            StandBtn.setDisable(true);
            HitBtn.setDisable(true);
            NewBtn.setDisable(false);
        }
        for(Carta carta: partita.getMano().getCarte()){
            ImageView cardImage = partita.getCarta(carta);
            player.getChildren().add(cardImage);
        }
        for(Carta carta: partita.getBanco().getCarte()){
            ImageView cardImage = partita.getCarta(carta);
            bancoH.getChildren().add(cardImage);
        }
    }

    @FXML
    private Label punti;
    @FXML
    private Label mano;
    @FXML
    private Label banco;
    @FXML
    private Button NewBtn;
    @FXML
    private Button StandBtn;
    @FXML
    private Button HitBtn;
    @FXML
    private Label messaggio;
    @FXML
    private HBox bancoH;
    @FXML
    private HBox player;

    @FXML
    public void onNewClick() {
        partita.nuovaMano();
        aggiorna();
    }

    @FXML
    public void onHitClick(){
        partita.hit();
        aggiorna();
    }

    @FXML
    public void onStandClick(){
        partita.stand();
        aggiorna();
    }
}