package gestorDeGastos.filtro;

import java.time.LocalDate;

import gestorDeGastos.modelo.Gasto;

public class FiltroFechas implements FiltroGasto {
	private LocalDate fecha1;		// límite inferior
	private LocalDate fecha2;		// límite superior
	
	
	public FiltroFechas(LocalDate fecha1, LocalDate fecha2) {
		this.fecha1 = fecha1;
		this.fecha2 = fecha2;
	}


	@Override
	public boolean cumple(Gasto g) {
		
		// posible violación del patrón experto, no se me ocurre a las 14:50 del 23/12 cómo solucionarlo
		return g.getFecha().isAfter(fecha1) && g.getFecha().isBefore(fecha2);
	}

}
