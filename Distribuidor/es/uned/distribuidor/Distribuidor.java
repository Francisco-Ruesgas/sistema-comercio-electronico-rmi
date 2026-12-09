package es.uned.distribuidor;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

import es.uned.common.Oferta;
import es.uned.common.ServicioAutenticacionInterface;
import es.uned.common.ServicioMercanciasInterface;

public class Distribuidor {

	public static int id = 0;
	private static ServicioAutenticacionInterface autenticador;
	private static ServicioMercanciasInterface mercancias;
	
	public static void main(String[] args) throws Exception {
		Registry registry = LocateRegistry.getRegistry();
		autenticador = (ServicioAutenticacionInterface)registry.lookup("Autenticador");
		mercancias = (ServicioMercanciasInterface)registry.lookup("Mercancias");
		
		Scanner teclado = new Scanner(System.in);
		System.out.println("Introduce el nombre de empresa: ");
		String nombre = teclado.nextLine();
		registrarse(nombre);
		System.out.println("Introduce el tipo de mercancia: ");
		String tipo = teclado.nextLine();
		System.out.println("Introduce el tipo de mercancia: ");
		Float precio = Float.parseFloat(teclado.nextLine());
		System.out.println("Introduce el tipo de mercancia: ");
		Float kilos = Float.parseFloat(teclado.nextLine());
		registrarOferta(new Oferta(tipo, precio, kilos));
		teclado.close();
	}
	
	private static void registrarse(String nombre) throws RemoteException {
		id = autenticador.registrar(nombre);
		System.out.println("Su id es: " + id);
	}
	
	private static void registrarOferta(Oferta oferta) throws RemoteException {
		mercancias.registarOferta(id, oferta);
		System.out.println("Hasta aqui bien, no se sabe si se ha publicado");
	}
}
