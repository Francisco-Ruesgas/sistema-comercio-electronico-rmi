package es.uned.regulador;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

import es.uned.common.ServicioAutenticacionInterface;
import es.uned.common.Utils;

public class Regulador {
	
	public static void main(String args[]) throws Exception {
		Utils.setCodeBase(ServicioAutenticacionInterface.class);
		ServicioAutenticacionImpl autenticador = new ServicioAutenticacionImpl();
		ServicioAutenticacionInterface autenticadorRemoto = (ServicioAutenticacionInterface)UnicastRemoteObject.exportObject(autenticador, 7780);
		Registry registry = LocateRegistry.createRegistry(1099);
		registry.rebind("Autenticador", autenticadorRemoto);
		System.out.println("Servidor listo, presione enter para salir");
		System.in.read();
		registry.unbind("Autenticador");
		UnicastRemoteObject.unexportObject(autenticador, true);
		System.out.println("Servidor cerrado");
	}
}
