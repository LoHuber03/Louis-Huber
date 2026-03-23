 package de.unimannheim.blocks.controller;

import de.unimannheim.blocks.util.SceneManager;
import javafx.fxml.FXML;

public class loginController{

    @FXML
    public void onLogin(){
        SceneManager.switchScene("/de/unimannheim/blocks/fxml/mainMenu-view.fxml");
    }
    @FXML
    public void onBackClick(){
 SceneManager.switchScene("/de/unimannheim/blocks/fxml/welcome-view.fxml");

    }
    @FXML
    public void onCreateAccountClick(){
         SceneManager.switchScene("/de/unimannheim/blocks/fxml/register-view.fxml");


    }
}
