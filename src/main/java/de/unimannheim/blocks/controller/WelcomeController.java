package de.unimannheim.blocks.controller;

import de.unimannheim.blocks.util.SceneManager;
import javafx.animation.Animation;
import javafx.animation.ScaleTransition;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

public class WelcomeController {

    @FXML
    private ImageView logoImage;

    @FXML
    private void initialize() {
        if (logoImage == null) {
            return;
        }

        ScaleTransition pulse = new ScaleTransition(Duration.millis(1800), logoImage);
        pulse.setFromX(1.0);
        pulse.setFromY(1.0);
        pulse.setToX(1.06);
        pulse.setToY(1.06);
        pulse.setAutoReverse(true);
        pulse.setCycleCount(Animation.INDEFINITE);
        pulse.play();
    }

    @FXML
    public void onLoginClick() {
       SceneManager.switchScene("/de/unimannheim/blocks/fxml/login-view.fxml");
    }

    @FXML
    public void onRegisterClick() {
     SceneManager.switchScene("/de/unimannheim/blocks/fxml/register-view.fxml");
    }
}
