package de.unimannheim.blocks.controller;

import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;

public class InGameController {

    @FXML
    private GridPane gameBoard;

    @FXML
    private void initialize() {
        if (gameBoard != null) {
            fillGameBoard();
        }
    }

    private void fillGameBoard() {
       
        for (int row = 0; row < 20; row++) {
            for (int col = 0; col < 20; col++) {
                Pane cellPane = new Pane();
                cellPane.setStyle("-fx-border-color: transparent;");
                cellPane.getStyleClass().add("game-cell");
                
                // Färbe nur die einzelnen Eckenfelder für die Spieler-Startpositionen
                if (row == 0 && col == 0) {
                    // Oben-Links: Spieler 1 (Rot)
                    cellPane.getStyleClass().add("player-1-start");
                } else if (row == 0 && col == 19) {
                    // Oben-Rechts: Spieler 2 (Blau)
                    cellPane.getStyleClass().add("player-2-start");
                } else if (row == 19 && col == 0) {
                    // Unten-Links: Spieler 3 (Gelb)
                    cellPane.getStyleClass().add("player-3-start");
                } else if (row == 19 && col == 19) {
                    // Unten-Rechts: Spieler 4 (Grün)
                    cellPane.getStyleClass().add("player-4-start");
                }
               
                GridPane.setRowIndex(cellPane, row);
                GridPane.setColumnIndex(cellPane, col);
                
                gameBoard.getChildren().add(cellPane);
            }
        }
    }
}
