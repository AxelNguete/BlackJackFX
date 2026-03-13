package levi.blackjackfx.modelFX;

import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import levi.blackjackfx.model.Carta;
import levi.blackjackfx.model.Partita;

public class PartitaFX extends Partita {
    private Image imgBack;
    private Image imgMazzo;

    public PartitaFX(Image imgBack, Image imgMazzo) {
        this.imgBack = imgBack;
        this.imgMazzo = imgMazzo;
    }

    public ImageView getCarta(Carta carta){
        ImageView cartaImg = new ImageView(imgMazzo);
        double w = imgMazzo.getWidth()/13; // width
        double h = imgMazzo.getHeight()/4; // heigth
        int x = carta.getFigura().ordinal(); // posizione Carta (x)
        int y = carta.getSeme().ordinal(); // posizione Carta (y)

        Rectangle2D ritaglio = new Rectangle2D(x*w, y*h, w, h);

        cartaImg.setViewport(ritaglio);

        return cartaImg;
    }

    public ImageView getImgBack() {
        ImageView img = new ImageView(imgBack);
        return img;
    }
}