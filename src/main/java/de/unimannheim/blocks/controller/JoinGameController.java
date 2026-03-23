package de.unimannheim.blocks.controller;

import de.unimannheim.blocks.util.SceneManager;
import javafx.fxml.FXML;

public class JoinGameController {

    @FXML
    public void backToMenuClicked(){
        SceneManager.switchScene("/de/unimannheim/blocks/fxml/mainMenu-view.fxml");
    }

    @FXML
    public void onSearchClicked() {
        // Placeholder for search/filter logic.
    }

    @FXML
    public void onRefreshClicked() {
        // Placeholder for refreshing lobby list.
    }

    @FXML
    public void onJoinClicked() {
        // Placeholder for joining selected lobby.
    }
}
