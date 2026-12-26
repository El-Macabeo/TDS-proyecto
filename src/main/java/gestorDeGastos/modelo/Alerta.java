package gestorDeGastos.modelo;

import java.time.LocalDate;

public class Alerta extends Notificación {
	private float limite;

	public Alerta(String mensaje, LocalDate fecha, float limite) {
		super(mensaje, fecha);
		this.limite = limite;
	}
	
	
}
