package gestorDeGastos.modelo;

import java.time.LocalDate;

public class Gasto {
	private float cantidad;
	private LocalDate fecha;
	private Categoria categoria;
	
	
	public float getCantidad() {
		return cantidad;
	}
	public LocalDate getFecha() {
		return fecha;
	}
	public Categoria getCategoria() {
		return categoria;
	}
	
	
	public Gasto(float cantidad, LocalDate fecha, Categoria categoria) {
		this.cantidad = cantidad;
		this.fecha = fecha;
		this.categoria = categoria;
	}
	
	
	/*
	 * public cambiarCategoria(Categoria c){}
	 * 
	 * 
	 * */
	
	
}
