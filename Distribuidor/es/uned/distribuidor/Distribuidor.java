package es.uned.distribuidor;

import java.rmi.RemoteException;

import es.uned.common.GUI;
import es.uned.usuario.Usuario;

public class Distribuidor extends Usuario {
	
	public static void main(String[] args) throws Exception {
		tipo = "distribuidor";
		inicializar();
		guiAutenticar();
		guiDistribuidor();
	}

	private static void guiDistribuidor() throws RemoteException {
		int opcion = 0;
		
		do {
			opcion = GUI.menu("Menú principal:", 
							   new String[]{ "Introducir oferta.",
									   		 "Quitar oferta.",
									   		 "Mostrar ventas.",
									   		 "Darse de baja en el sistema.",
									   		 "Salir" });
			switch (opcion) {
			case 1: introducirOferta(); break;
			case 2: quitarOferta(); break;
			case 3: mostrarVentas(); break;
			case 4: realizarBaja(); break;
			}
		} while (opcion != 5);
	}

	private static void introducirOferta() {
		// TODO Auto-generated method stub
		
	}

	private static void quitarOferta() {
		// TODO Auto-generated method stub
		
	}

	private static void mostrarVentas() {
		// TODO Auto-generated method stub
		
	}
}
