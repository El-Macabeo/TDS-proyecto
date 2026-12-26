package gestorDeGastos.estrategia;

import java.time.LocalDate;

public interface EstrategiaPeriodo {
	public boolean incluye(LocalDate fecha);
	
}
