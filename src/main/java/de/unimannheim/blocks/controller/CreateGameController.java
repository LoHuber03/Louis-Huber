 package de.unimannheim.blocks.controller;

import de.unimannheim.blocks.util.SceneManager;
import javafx.fxml.FXML;

public class CreateGameController {

    @FXML
    public void backToMenuClicked(){
        SceneManager.switchScene("/de/unimannheim/blocks/fxml/mainMenu-view.fxml");
    }

    @FXML
    public void createSessionClicked(){
        SceneManager.switchScene("/de/unimannheim/blocks/fxml/GameLobby.fxml");
    }
}