package com.example.model;

import com.example.EjemploTicketMaster;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.ThreadLocalRandom;

public class FanGrupo extends Thread {

	private static final Logger logger = LoggerFactory.getLogger(FanGrupo.class);
	final WebCompraConciertos webCompra;
	int numeroFan;
	private String tabuladores = "\t\t\t\t";
	int entradasCompradas = 0;

	public FanGrupo(WebCompraConciertos web, int numeroFan) {
		//Nombre del hilo
		super("Fan-" + numeroFan);
		this.numeroFan = numeroFan;
		this.webCompra = web;
	}
	
	@Override
	public void run() {
		//Saludo
		logger.info("{}|{} Fan {}: Hola!", System.currentTimeMillis(), tabuladores, numeroFan);

		//Mientras el fan pueda comprar entradas y haya entradas disponibles
		while ((entradasCompradas < EjemploTicketMaster.MAX_ENTRADAS_POR_FAN) && (webCompra.hayEntradas() || webCompra.ventaActiva())) {
			logger.info("{}|{} Fan {}: Intento comprar entrada", System.currentTimeMillis(), tabuladores, numeroFan);

			//Intento de compra
			if (webCompra.comprarEntrada()) {
				entradasCompradas++;
				logger.info("{}|{} Fan {}: Compré! Llevo {}", System.currentTimeMillis(), tabuladores, numeroFan, entradasCompradas);

				logger.info("{}|{} Fan {}: (dormir zzzz)", System.currentTimeMillis(), tabuladores, numeroFan);

				//A mimir
				try {
					Thread.sleep(ThreadLocalRandom.current().nextInt(1000, 3000));
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
			}
		}
		//Fin del hilo
		logger.info("{}|{} Fan {}: - Termino -", System.currentTimeMillis(), tabuladores, numeroFan);
	}

	public void muestraEntradasCompradas() {
		logger.info("{}|{} Fan {}: Sólo he conseguido: {}", System.currentTimeMillis(), tabuladores, numeroFan, entradasCompradas);
	}
}
