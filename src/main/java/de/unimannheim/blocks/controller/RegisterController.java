package de.unimannheim.blocks.controller;
import de.unimannheim.blocks.util.SceneManager;
import javafx.fxml.FXML;

public class RegisterController{

    @FXML
    public void onCreateAccountClick(){    
    }
    @FXML
    public void onBackClick(){
        SceneManager.switchScene("/de/unimannheim/blocks/fxml/login-view.fxml");
    }
} 