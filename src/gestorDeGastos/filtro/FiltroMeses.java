package gestorDeGastos.filtro;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import gestorDeGastos.modelo.Gasto;

public class FiltroMeses implements FiltroGasto {
	private List<LocalDate> meses;
	
	
	public FiltroMeses(List<LocalDate> mss) {
		meses = new ArrayList<>();
		meses.addAll(mss);
	}


	@Override
	public boolean cumple(Gasto g) {
		
		// de igual modo al entrar aquí en gasto es posible una violación del experto
		return meses.stream().anyMatch(m -> g.getFecha().getMonth().equals(m.getMonth()));
	}

}
