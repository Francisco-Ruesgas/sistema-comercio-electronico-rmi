package es.uned.cliente;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

import es.uned.common.ServicioAutenticacionInterface;
import es.uned.common.ServicioMercanciasInterface;

public class Cliente {
	
	private static int id = 0;
	private static ServicioAutenticacionInterface autenticador;
	private static ServicioMercanciasInterface mercancias;
	
	public static void main(String[] args) throws Exception {
		Registry registry = LocateRegistry.getRegistry();
		autenticador = (ServicioAutenticacionInterface)registry.lookup("Autenticador");
		mercancias = (ServicioMercanciasInterface)registry.lookup("Mercancias");
		
		Scanner teclado = new Scanner(System.in);
		System.out.println("Introduce el nombre: ");
		String nombre = teclado.nextLine();
		registrarse(nombre);
		System.out.println("Introduce el tipo de mercancia: ");
		String tipo = teclado.nextLine();
		registrarDemanda(tipo);
		teclado.close();
	}
	
	private static void registrarse(String nombre) throws RemoteException {
		id = autenticador.registrar(nombre);
		System.out.println("Su id es: " + id);
	}
	
	private static void registrarDemanda(String tipo) throws RemoteException {
		mercancias.registrarDemanda(id, tipo);
		System.out.println("Llamada a registrar demanada hecha, no sé si se habrá publicado.");
	}
}
