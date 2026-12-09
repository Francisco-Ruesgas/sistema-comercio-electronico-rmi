package es.uned.common;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ServicioMercanciasInterface extends Remote {
	
	public void registrarDemanda(int id, String tipo) throws RemoteException;
	
	public void registarOferta(int id, Oferta oferta) throws RemoteException;
}
