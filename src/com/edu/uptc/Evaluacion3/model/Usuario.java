package com.edu.uptc.Evaluacion3.model;

public class Usuario {
	private String name;
	private String contraseña;
	public Usuario(String name, String contraseña) {
		super();
		this.name = name;
		this.contraseña = contraseña;
	}
	public Usuario() {
		super();
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getContraseña() {
		return contraseña;
	}
	public void setContraseña(String contraseña) {
		this.contraseña = contraseña;
	}
	
	
}
