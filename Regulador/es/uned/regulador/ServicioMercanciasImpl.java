package es.uned.regulador;

import java.rmi.RemoteException;
import java.util.HashMap;
import java.util.Map;

import es.uned.common.Oferta;
import es.uned.common.ServicioMercanciasInterface;

public class ServicioMercanciasImpl implements ServicioMercanciasInterface {
	
	private Map<Integer, String> demandas = new HashMap<Integer, String>();
	private Map<Integer, Oferta> ofertas = new HashMap<Integer, Oferta>();

	@Override
	public void registrarDemanda(int id, String tipo) throws RemoteException {
		demandas.put(id, tipo);
	}

	@Override
	public void registarOferta(int id, Oferta oferta) throws RemoteException {
		ofertas.put(id, oferta);
	}

}
