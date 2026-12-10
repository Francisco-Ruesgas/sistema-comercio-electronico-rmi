package es.uned.cliente;

import java.rmi.RemoteException;

import es.uned.common.GUI;
import es.uned.usuario.Usuario;

public class Cliente extends Usuario{
	
	public static void main(String[] args) throws Exception {
		tipo = "cliente";
		inicializar();
		guiAutenticar();
		guiCliente();
	}
	
	private static void guiCliente() throws RemoteException {
		int opcion = 0;
		
		do {
			opcion = GUI.menu("Menú principal:", 
							   new String[]{ "Introducir Demanda.",
									   		 "Recibir ofertas.",
									   		 "Comprar mercancía.",
									   		 "Darse de baja en el sistema.",
									   		 "Salir" });
			switch (opcion) {
			case 1: introducirDemanda(); break;
			case 2: recibirOfertas(); break;
			case 3: comprarMercancia(); break;
			case 4: realizarBaja(); break;
			}
		} while (opcion != 5);
	}

	private static void introducirDemanda() {
		// TODO Auto-generated method stub
		
	}

	private static void recibirOfertas() {
		// TODO Auto-generated method stub
		
	}

	private static void comprarMercancia() {
		// TODO Auto-generated method stub
		
	}
}
