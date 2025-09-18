package controller;

import java.util.concurrent.Semaphore;

public class CarroThread extends Thread{

	private int idCarro;
	private int escudeira;
	
	private static Semaphore semaforoSorteio = new Semaphore(5);	
	
	public CarroThread(int idCarro, int escudeira) {
		this.idCarro = idCarro;
		this.escudeira = escudeira;
	}
	
	@Override
	public void run() {
		sorteiaCarros();
	}

	private void sorteiaCarros() {
		
		
	}
	
	
	
	
	
}
