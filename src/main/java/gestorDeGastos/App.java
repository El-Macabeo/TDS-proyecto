package gestorDeGastos;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * JavaFX App
 */
public class App extends Application  {

	@Override
	public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/Vista1.fxml"));

		Scene scene = new Scene(root, 800, 600);
		stage.setScene(scene);
		stage.setTitle("TDS: JavaFx Gestor de gastos");
		stage.show();
	}

	public static void main(String[] args) {
		launch(args);
	}

}