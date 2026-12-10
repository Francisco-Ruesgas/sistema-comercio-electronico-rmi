package es.uned.common;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ServicioDatosInterface extends Remote{

	public int registrarUsuario() throws RemoteException;
	
	public void registrarOferta() throws RemoteException;
	
	public void registrarDemanda() throws RemoteException;
}
