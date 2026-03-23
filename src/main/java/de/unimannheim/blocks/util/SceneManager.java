package de.unimannheim.blocks.util;

import java.io.IOException;
import java.net.URL;

import de.unimannheim.blocks.App;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public final class SceneManager {

    private static Stage primaryStage;

    private SceneManager(){
    }

    public static void setStage(Stage stage){
     primaryStage = stage;
    }

    public static void switchScene(String fxmPath){
        if(primaryStage == null){
            throw new IllegalStateException("Primary stage has not been set.");
        }
        try {
           double currentWidth = 800;
           double currentHeight = 600;

           if (primaryStage.getScene() != null) {
               currentWidth = primaryStage.getScene().getWidth();
               currentHeight = primaryStage.getScene().getHeight();
           }

           FXMLLoader loader = new FXMLLoader(App.class.getResource(fxmPath));
            Parent root = loader.load();

            Scene scene = new Scene(root, currentWidth, currentHeight);

            URL cssUrl = App.class.getResource("/de/unimannheim/blocks/css/app.css");
            if (cssUrl != null) {
                scene.getStylesheets().add(cssUrl.toExternalForm());
            }
            primaryStage.setTitle("AnyBloks");
            primaryStage.setScene(scene);
            primaryStage.setResizable(true);
            primaryStage.setMinWidth(400);
            primaryStage.setMinHeight(300);
            primaryStage.show();
            
        } catch (IOException e) {
        e.printStackTrace();
        }
    }
    }
    
