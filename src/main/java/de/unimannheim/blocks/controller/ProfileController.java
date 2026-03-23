 package de.unimannheim.blocks.controller;

import de.unimannheim.blocks.util.SceneManager;
import javafx.fxml.FXML;

public class ProfileController {

    @FXML
    public void onBackClick(){
        SceneManager.switchScene("/de/unimannheim/blocks/fxml/mainMenu-view.fxml");
    }
}
