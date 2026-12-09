package es.uned.regulador;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

import es.uned.common.ServicioAutenticacionInterface;
import es.uned.common.ServicioMercanciasInterface;
import es.uned.common.Utils;

public class Regulador {
	
	public static void main(String args[]) throws Exception {
		Utils.setCodeBase(ServicioAutenticacionInterface.class);
		Utils.setCodeBase(ServicioMercanciasInterface.class);
		ServicioAutenticacionImpl autenticador = new ServicioAutenticacionImpl();
		ServicioMercanciasImpl mercancias = new ServicioMercanciasImpl();
		ServicioAutenticacionInterface autenticadorRemoto = (ServicioAutenticacionInterface)UnicastRemoteObject.exportObject(autenticador, 7780);
		ServicioMercanciasInterface mercanciasRemoto = (ServicioMercanciasInterface)UnicastRemoteObject.exportObject(mercancias, 7781);
		Registry registry = LocateRegistry.createRegistry(1099);
		registry.rebind("Autenticador", autenticadorRemoto);
		System.out.println("Servicio de autenticación listo.");
		registry.rebind("Mercancias", mercanciasRemoto);
		System.out.println("Servicio de mercancias listo.");
		System.out.println("Presionar enter para salir.");
		System.in.read();
		registry.unbind("Autenticador");
		registry.unbind("Mercancias");
		UnicastRemoteObject.unexportObject(autenticador, true);
		UnicastRemoteObject.unexportObject(mercancias, true);
		System.out.println("Servidor cerrado");
	}
}
