package gestorDeGastos.modelo;

import java.util.List;

public class CuentaPersonal extends Cuenta {
	private float saldo;
	
	
	public CuentaPersonal(float saldoInicial) {
		super();
		saldo = saldoInicial;
	}


	@Override
	public boolean registrarGasto(Gasto g) {
		saldo -= g.getCantidad();
		return super.registrarGasto(g);
	}


	@Override
	public void editarGasto(Gasto g) {
		// TODO Auto-generated method stub
		
	}
 

	@Override
	public boolean eliminarGasto(Gasto g) {
		return super.eliminarGasto(g);
	}


	@Override
	public List<Gasto> getGastos() {
		return super.getGastos();
	}
	
}
