package com.example.model;

import com.example.IOperacionesWeb;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WebCompraConciertos implements IOperacionesWeb{

	private static final Logger logger = LoggerFactory.getLogger(WebCompraConciertos.class);
	private int entradasDisponibles = 0;
	private boolean ventaActiva = true;

	public WebCompraConciertos() {
		super();
	}

	@Override
	public synchronized boolean comprarEntrada() {
		//Mientras no haya entradas disponibles y la venta este activa
		while ((entradasDisponibles == 0) && ventaActiva) {
			try {
				logger.info("{}| WebCompra: SOLD OUT! Esperamos a que repongan entradas", System.currentTimeMillis());
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}

		//Venta cerrada
		if (!ventaActiva) {
			logger.info("{}| WebCompra: La venta ha sido cerrada. No se pueden comprar más entradas.", System.currentTimeMillis());
			return false;
		}

		//Compra realizada con exito
		entradasDisponibles--;
		logger.info("{}| WebCompra: Entrada comprada, quedan: {}", System.currentTimeMillis(), entradasDisponibles);
		notifyAll();
		return true;
	}

	@Override
	public synchronized int reponerEntradas(int numeroEntradas) {
		//Mientras haya entradas disponibles
		while (entradasDisponibles > 0) {
			try {
				logger.info("{}| WebCompra: Todavía hay entradas disponibles. El promotor espera para reponer.", System.currentTimeMillis());
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}

		//Reposicion de entradas
		entradasDisponibles += numeroEntradas;
		logger.info("{}| WebCompra: Reposición: Ahora hay {}", System.currentTimeMillis(), entradasDisponibles);
		notifyAll();
		return entradasDisponibles;
	}

	@Override
	public synchronized void cerrarVenta() {
		//Cierro la venta
		ventaActiva = false;
		logger.info("{}| WebCompra: La venta de entradas ha sido cerrada.", System.currentTimeMillis());
		notifyAll();
	}

	@Override
	public synchronized boolean hayEntradas() {
		return entradasDisponibles > 0;
	}

	@Override
	public synchronized int entradasRestantes() {
		return entradasDisponibles;
	}

	@Override
	public synchronized boolean ventaActiva() { return ventaActiva;	}
}
