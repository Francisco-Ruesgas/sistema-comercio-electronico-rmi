package es.uned.common;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ServicioDatosInterface extends Remote{

	public void registrarUsuario(Integer id, String nombre, String tipo) throws RemoteException;
	
	public void registrarOferta() throws RemoteException;
	
	public void registrarDemanda() throws RemoteException;
}
