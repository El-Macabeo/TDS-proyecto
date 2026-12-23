package gestorDeGastos.modelo;

import java.util.ArrayList;
import java.util.List;

public abstract class Cuenta {
	List<Gasto> gastos;

	
	public Cuenta() {
		gastos = new ArrayList<Gasto>();
		
	}

	
	public boolean registrarGasto(Gasto g){
		return this.gastos.add(g);
	}
	
	public abstract void editarGasto(Gasto g);
		
	
	
	public boolean eliminarGasto(Gasto g) {
		return this.gastos.remove(g);
	}
	



	public List<Gasto> getGastos() {
		return gastos;
	}
	
	
}
