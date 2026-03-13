module levi.blackjackfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens levi.blackjackfx to javafx.fxml;
    exports levi.blackjackfx;
    exports levi.blackjackfx.controller;
    opens levi.blackjackfx.controller to javafx.fxml;
}