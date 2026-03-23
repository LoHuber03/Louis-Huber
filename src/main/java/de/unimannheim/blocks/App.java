package de.unimannheim.blocks;

import java.io.IOException;
import java.net.URL;

import de.unimannheim.blocks.util.SceneManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    
	@Override
	public void start(Stage stage) throws IOException {
		FXMLLoader loader = new FXMLLoader(
				App.class.getResource("/de/unimannheim/blocks/fxml/welcome-view.fxml")
		);
		Parent root = loader.load();

		Scene scene = new Scene(root, 800, 600);
		URL cssUrl = App.class.getResource("/de/unimannheim/blocks/css/app.css");
		if (cssUrl != null) {
			scene.getStylesheets().add(cssUrl.toExternalForm());
		}

		stage.setTitle("AnyBloks");
		stage.setScene(scene);
		stage.setResizable(true);
		stage.setMinWidth(400);
		stage.setMinHeight(300);
		SceneManager.setStage(stage);
		stage.show();
	}

	public static void main(String[] args) {
		launch(args);
	}
}
