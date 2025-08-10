package com.example.model;

import com.example.EjemploTicketMaster;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.ThreadLocalRandom;

public class PromotoraConciertos extends Thread {

	private static final Logger logger = LoggerFactory.getLogger(PromotoraConciertos.class);
	final WebCompraConciertos webCompra;

	public PromotoraConciertos(WebCompraConciertos webCompra) {
		//Nombre del hilo
		super("Promotor");
		this.webCompra = webCompra;
	}

	@Override
	public void run() {
		int totalRepuesto = 0;

		//Mientras no se haya alcanzado el total
		while (totalRepuesto < EjemploTicketMaster.TOTAL_ENTRADAS) {
			//Para no reponer mas entradas de las necesarias
			int aReponer = Math.min(EjemploTicketMaster.REPOSICION_ENTRADAS,
					EjemploTicketMaster.TOTAL_ENTRADAS - totalRepuesto);

			logger.info("{}| Promotora: Repongo {}", System.currentTimeMillis(), aReponer);
			webCompra.reponerEntradas(aReponer);
			totalRepuesto += aReponer;

			//A mimir
			try {
				Thread.sleep(ThreadLocalRandom.current().nextInt(3000, 8000));
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
		//Fin del hilo
		webCompra.cerrarVenta();
		logger.info("{}| Promotora: Ya se han terminado las entradas, qué pena. Vendí: {}", System.currentTimeMillis(), EjemploTicketMaster.TOTAL_ENTRADAS);
	}
}
