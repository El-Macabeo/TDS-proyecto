package gestorDeGastos.filtro;

import java.util.ArrayList;
import java.util.List;
import gestorDeGastos.modelo.*;


public class FiltroCategoria implements FiltroGasto {
	private List<Categoria> categorias;
	
	
	
	public FiltroCategoria(List<Categoria> cat) {
		this.categorias = new ArrayList<>();
		categorias.addAll(cat);
	}


	@Override
	public boolean cumple(Gasto g) {
		
		return categorias.stream().anyMatch(c -> g.getCategoria().equals(c));
	}

}
