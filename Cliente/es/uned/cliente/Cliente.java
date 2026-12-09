package es.uned.cliente;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

import es.uned.common.ServicioAutenticacionInterface;

public class Cliente {
	
	private static int id = 0;
	private static ServicioAutenticacionInterface autenticador;
	
	public static void main(String[] args) throws Exception {
		Registry registry = LocateRegistry.getRegistry();
		autenticador = (ServicioAutenticacionInterface)registry.lookup("Autenticador");
		
		Scanner teclado = new Scanner(System.in);
		System.out.println("Introduce el nombre: ");
		String nombre = teclado.nextLine();
		registrarse(nombre);
		teclado.close();
	}
	
	private static void registrarse(String nombre) throws RemoteException {
		id = autenticador.registrar(nombre);
		System.out.println("Su id es: " + id);
	}
}
