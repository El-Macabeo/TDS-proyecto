package gestorDeGastos;
import java.io.IOException;

import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
public class Vista1Controller {
	 @FXML private BorderPane Panel1;
	 @FXML private VBox g;
	  
	 
	 
	 @FXML
	 public void cambiarCat(Event e){
	     
	 }
	 
	 @FXML
	 public void filtrar(Event e){
	     
	 }
	 
	 @FXML
	 public void borrar(Event e){
	     
	 }
	 
	 @FXML
	 public void registrar(Event e){
	     
	 }
	 
	 @FXML
	 public void modificar(Event e){
	     
	 }
	 
	 
	 @FXML
	 public void importar(Event e){
	     
	 }
	 
	 
	 @FXML
	 private void gastos() {
		 Panel1.setCenter(g);
	 }

	 @FXML
	 private void alertas() throws IOException {
		 asignaVista("/VistaAlerta.fxml");
	 }

	 @FXML
	 private void categorias() throws IOException {
		 asignaVista("/VistaCategoria.fxml");
	 }

	 @FXML
	 private void cuentas() throws IOException {
		 asignaVista("/VistaCuentas.fxml");
	 }
	 
	 @FXML
	 private void diagramas() throws IOException {
		 asignaVista("/VistaDiagrama.fxml");
	 }
	 
	 @FXML
	 private void notificaciones() throws IOException {
		 asignaVista("/VistaNotificacion.fxml");
	 }


	 
	 private void asignaVista(String cadena) throws IOException {
		 Node vista = FXMLLoader.load(getClass().getResource(cadena));
		 Panel1.setCenter(vista);
	 }
	 
	 
}
