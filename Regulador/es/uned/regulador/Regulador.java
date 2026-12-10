package es.uned.regulador;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

import es.uned.common.GUI;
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
		System.in.read();
		autenticador.showUsers();
		registry.unbind("Autenticador");
		registry.unbind("Mercancias");
		UnicastRemoteObject.unexportObject(autenticador, true);
		UnicastRemoteObject.unexportObject(mercancias, true);
	}
	
	private static void guiRegulador() throws RemoteException {
		int opcion = 0;
		
		do {
			opcion = GUI.menu("Menú principal:", 
							   new String[]{ "Listar ofertas actuales.",
									   		 "Listar demandas actuales.",
									   		 "Listar clientes.",
									   		 "Listar distribuidores.",
									   		 "Salir" });
			switch (opcion) {
			case 1: listarOfertas(); break;
			case 2: listarDemandas(); break;
			case 3: listarClientes(); break;
			case 4: listarDistribuidores(); break;
			}
		} while (opcion != 5);
	}

	private static void listarOfertas() {
		// TODO Auto-generated method stub
		
	}

	private static void listarDemandas() {
		// TODO Auto-generated method stub
		
	}

	private static void listarClientes() {
		// TODO Auto-generated method stub
		
	}

	private static void listarDistribuidores() {
		// TODO Auto-generated method stub
		
	}
}
