package de.unimannheim.blocks.controller;

import de.unimannheim.blocks.util.SceneManager;

public class GameLobbyController {
    
    public void handleBackToMenu(){
        SceneManager.switchScene("/de/unimannheim/blocks/fxml/mainMenu-view.fxml");
    }
    public void clickedStartGame(){
        SceneManager.switchScene("/de/unimannheim/blocks/fxml/InGame-view.fxml");
    }
}
