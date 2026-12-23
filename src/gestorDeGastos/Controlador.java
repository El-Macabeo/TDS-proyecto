package gestorDeGastos;

import gestorDeGastos.filtro.*;
import gestorDeGastos.persistencia.repositorios.*;

public enum Controlador {
	INSTANCE;
	
	private RepositorioAlertas repAlertas;
	private RepositorioNotificaciones repNots;
	private RepositorioGastos repGastos;
	private RepositorioCategorias repCateg;
	private RepositorioCuentas repCuentas;
	private FiltroGasto filtro;

	
}
