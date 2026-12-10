package es.uned.usuario;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

import es.uned.common.GUI;
import es.uned.common.ServicioAutenticacionInterface;
import es.uned.common.ServicioMercanciasInterface;

public class Usuario {
	
	protected static int id = 0;
	protected static String tipo = "usuario";
	protected static ServicioAutenticacionInterface autenticador;
	protected static ServicioMercanciasInterface mercancias;
	
	protected static void inicializar() throws Exception{
		Registry registry = LocateRegistry.getRegistry();
		autenticador = (ServicioAutenticacionInterface)registry.lookup("Autenticador");
		mercancias = (ServicioMercanciasInterface)registry.lookup("Mercancias");
	}
	
	protected static void guiAutenticar() throws RemoteException {
		int opcion = 0;
		
		do {
			opcion = GUI.menu("Seleccione la opción:", 
							   new String[]{ "Registrar un nuevo usuario.",
									   		 "Autenticarese en el sistema.",
							  				 "Salir"});
			
			switch (opcion) {
			case 1: registrarse(); break;
			case 2: autenticarse(); break;
			}
		} while (opcion != 3);
	}
	
	private static void registrarse() throws RemoteException {
		String nombre = GUI.input("Registrarse", "Introduzca el nombre");
		
		if (nombre != null && !nombre.isEmpty()) {
			id = autenticador.registrar(nombre);
		}
	}
	
	private static void autenticarse() throws RemoteException {
		String nombre = GUI.input("Autenticarse", "Introduzca el nombre");
		
		if (nombre != null && !nombre.isEmpty()) {
			id = autenticador.autenticar(nombre);
		}
	}
	
	protected static void realizarBaja() {
		// TODO Auto-generated method stub
		
	}
}
