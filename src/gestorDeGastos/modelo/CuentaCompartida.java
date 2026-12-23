package gestorDeGastos.modelo;

import java.util.ArrayList;
import java.util.List;

public class CuentaCompartida extends Cuenta {
	List<Usuario> usuarios;

	public CuentaCompartida() {
		super();
		usuarios = new ArrayList<Usuario>();
	}

	
	
	@Override
	public boolean registrarGasto(Gasto g) {
		return super.registrarGasto(g);
	}

	@Override
	public void editarGasto(Gasto g) {
		
	}

	@Override
	public boolean eliminarGasto(Gasto g) {
		return super.eliminarGasto(g);
	}

	@Override
	public List<Gasto> getGastos() {
		return super.getGastos();
	}



	public List<Usuario> getUsuarios() {
		return usuarios;
	} 
	
	
}
