 package de.unimannheim.blocks.controller;

import de.unimannheim.blocks.util.SceneManager;
import javafx.fxml.FXML;


public class mainMenuController {
    
    @FXML
    public void LogOutclicked(){
        SceneManager.switchScene("/de/unimannheim/blocks/fxml/welcome-view.fxml");
    }
    @FXML
    public void ProfileClicked(){
        SceneManager.switchScene("/de/unimannheim/blocks/fxml/profil-view.fxml");
    }
    @FXML
    public void settingsClicked(){
        SceneManager.switchScene("/de/unimannheim/blocks/fxml/settings-view.fxml");
    }
    @FXML
    public void createGameClicked(){
        SceneManager.switchScene("/de/unimannheim/blocks/fxml/createGame-view.fxml");
    }

    @FXML
    public void joinGameClicked(){
     SceneManager.switchScene("/de/unimannheim/blocks/fxml/joinGame-view.fxml");
    }
}
