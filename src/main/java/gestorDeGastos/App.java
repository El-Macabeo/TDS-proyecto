package gestorDeGastos;


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

/**
 * JavaFX App
 */
public class App extends Application {

	private BorderPane root;


	@Override
	public void start(Stage stage) {
		root = new BorderPane();

		Scene scene = new Scene(root, 800, 600);
		stage.setScene(scene);
		stage.setTitle("TDS: JavaFx Gestor de gastos");
		stage.show();
	}

	public static void main(String[] args) {
		launch(args);
	}

}