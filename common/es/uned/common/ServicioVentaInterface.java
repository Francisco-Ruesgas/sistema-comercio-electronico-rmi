package es.uned.common;

import java.rmi.RemoteException;

public interface ServicioVentaInterface {

	public void realizarVenta(int id, String producto, Float kilos) throws RemoteException;
}
