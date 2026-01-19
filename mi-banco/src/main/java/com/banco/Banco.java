package com.banco;

public class Banco {
	private String nombre;
	private double capital;
	private String direccion;
	
	public Banco(String nombre, double capital, String direccion) {
		this.nombre = nombre;
		this.capital = capital;
		capital = 5200000;
		this.direccion = direccion;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public double getCapital() {
		return capital;
	}
	
	public void setCapital(double capital) {
		this.capital = capital;
	}
	
	public String getDireccion() {
		return direccion;
	}
	
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	
	public String toString() {
		return "Direccion: " + getDireccion() + ", Capital: " + getCapital() + " y Nombre: " + getNombre();
	}
}
