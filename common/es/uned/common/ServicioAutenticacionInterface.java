package es.uned.common;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ServicioAutenticacionInterface extends Remote {
	
	public int registrar(String nombre) throws RemoteException;
	
	public int autenticar(String nombre) throws RemoteException;
}
