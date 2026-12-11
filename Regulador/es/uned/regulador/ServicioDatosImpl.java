package es.uned.regulador;

import java.rmi.RemoteException;
import java.util.HashMap;
import java.util.Map;

import es.uned.common.Oferta;
import es.uned.common.ServicioDatosInterface;

public class ServicioDatosImpl implements ServicioDatosInterface {
	
	private Map<Integer, String> clientes = new HashMap<Integer, String>();
	private Map<Integer, String> distribuidores = new HashMap<Integer, String>();
	private Map<Integer, Oferta> ofertas = new HashMap<Integer, Oferta>();
	private Map<Integer, String> demandas = new HashMap<Integer, String>();
	
	@Override
	public void registrarUsuario(Integer id, String nombre, String tipo) throws RemoteException {
		
		if(id == null || nombre == null || tipo == null) {
			throw new IllegalArgumentException("Datos de usuario no válidos.");
		}
		
		if (clientes.containsKey(id) || distribuidores.containsKey(id)) {
			throw new RuntimeException("Usuario ya registrado.");
		}
		
		switch (tipo) {
		case "cliente": clientes.put(id, nombre); break;
		case "distribuidor": distribuidores.put(id, nombre); break;
		default: throw new IllegalArgumentException("Tipo de usuario no reconocido.");
		}
	}

	@Override
	public void registrarOferta() throws RemoteException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void registrarDemanda() throws RemoteException {
		// TODO Auto-generated method stub
		
	}
}
