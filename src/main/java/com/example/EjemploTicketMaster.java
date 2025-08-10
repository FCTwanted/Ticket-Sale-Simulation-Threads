package com.example;

import com.example.model.FanGrupo;
import com.example.model.PromotoraConciertos;
import com.example.model.WebCompraConciertos;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

public class EjemploTicketMaster {

	private static final Logger logger = LoggerFactory.getLogger(EjemploTicketMaster.class);

	//Total de entradas que se venderan
	public static int TOTAL_ENTRADAS = 100;

	//El numero de entradas que reponera cada vez el promotor
	public static int REPOSICION_ENTRADAS = 20;

	//El numero máximo de entradas por fan
	public static int MAX_ENTRADAS_POR_FAN = 10;

	//El numero total de fans
	public static int NUM_FANS = 35;

	public static void main(String[] args) throws InterruptedException {

		String mensajeInicial = "[ Empieza la venta de tickets. Se esperan %d fans, y un total de %d entradas ]";
		logger.info(String.format(mensajeInicial, NUM_FANS, TOTAL_ENTRADAS));
		WebCompraConciertos webCompra = new WebCompraConciertos();
		PromotoraConciertos liveNacion = new PromotoraConciertos(webCompra);
		List<FanGrupo> fans = new ArrayList<>();

		//Creamos todos los fans
		for (int numFan = 1; numFan <= NUM_FANS; numFan++) {
			FanGrupo fan = new FanGrupo(webCompra, numFan);
			fans.add(fan);
			fan.start();
		}

		//Lanzamos al promotor para que empiece a reponer entradas
		liveNacion.start();

		//Esperamos a que el promotor termine, para preguntar a los fans cu�ntas entradas tienen compradas
		liveNacion.join();

		logger.info("\n [ Terminada la fase de venta - Sondeamos a pie de calle a los compradores ] \n");
		logger.info("Total entradas ofertadas: " + TOTAL_ENTRADAS);
		logger.info("Total entradas disponibles en la web: " + webCompra.entradasRestantes());

		//Les preguntamos a cada uno
		for (FanGrupo fan : fans) {
			fan.muestraEntradasCompradas();
		}
	}

}
