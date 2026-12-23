package gestorDeGastos.modelo;

import java.time.LocalDate;

public class Notificación {
	private String mensaje;
	private boolean leida;
	private LocalDate fecha;
	
	
	
	
	
	public Notificación(String mensaje, LocalDate fecha) {
		this.mensaje = mensaje;
		this.leida = false;
		this.fecha = fecha;
	}
	
	public void marcarComoLeida() {
		//básicamente un set
		leida = true;
	}
	
	
}
