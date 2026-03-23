
package de.unimannheim.blocks.controller;
import de.unimannheim.blocks.util.SceneManager;
import javafx.fxml.FXML;

public class SettingsController {

    @FXML
    public void backToMenuClicked(){
        SceneManager.switchScene("/de/unimannheim/blocks/fxml/mainMenu-view.fxml");
    }

    
}
