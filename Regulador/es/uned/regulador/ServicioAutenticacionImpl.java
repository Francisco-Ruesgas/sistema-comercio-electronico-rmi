package es.uned.regulador;

import java.rmi.RemoteException;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import es.uned.common.ServicioAutenticacionInterface;

public class ServicioAutenticacionImpl implements ServicioAutenticacionInterface{

	private Map<String, Integer> nombre_id = new HashMap<String, Integer>();
	private Map<Integer, String> id_nombre = new HashMap<Integer, String>();
	
	
	@Override
	public int registrar(String nombre) throws RemoteException {
		if (nombre_id.containsKey(nombre)) {
			throw new RuntimeException("Nombre ya registrado");
		}
		
		int id = asignarId();
		nombre_id.put(nombre, id);
		id_nombre.put(id, nombre);
		return id;
	}

	@Override
	public int autenticar(String nombre) throws RemoteException {
		if (!nombre_id.containsKey(nombre)) {
			throw new RuntimeException("Usuario no registrado");
		}
		return nombre_id.get(nombre);
	}

	private static int lastId = new Random().nextInt();
	
	private static int asignarId() {
		return ++lastId;
	}

	public void showUsers() {
	    for (Map.Entry<String, Integer> entrada : nombre_id.entrySet()) {
	        System.out.println("Nombre: " + entrada.getKey()
	                + " | ID: " + entrada.getValue());
	    }
	}
}
