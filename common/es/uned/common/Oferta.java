package es.uned.common;

import java.io.Serializable;
import java.util.Objects;

public class Oferta implements Serializable{

	private static final long serialVersionUID = -7471562581455475248L;
	private String tipo; 
	private Float precio;
	private Float kilos;
	
	public Oferta(String tipo, Float precio, Float kilos) {
		this.tipo = tipo;
		this.precio = precio;
		this.kilos = kilos;
	}
	
	public String getTipo() {
		return tipo;
	}
	
	public Float getPrecio() {
		return precio;
	}
	
	public Float getKilos() {
		return kilos;
	}
	
	@Override
	public boolean equals(Object other) {
		if (this == other) return true;
		if (other == null || getClass() != other.getClass()) return false;
		Oferta otherOferta = (Oferta)other;
		return tipo == otherOferta.getTipo()
			&& precio == otherOferta.getPrecio()
			&& kilos == otherOferta.getKilos();
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(tipo, precio, kilos);
	}
}
