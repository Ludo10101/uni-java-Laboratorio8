package model.esercizio;

import java.util.ArrayList;
import java.util.List;

public class Stampante {
	private int numeroMaxImmaginiRaster;
	private int numeroImmaginiRasterAttuale=0;
	private int numeroMaxImmaginiVettoriali;
	private int numeroImmaginiVettorialiAttuale=0;
	private Immagine[] vettoreImmaginiRaster;
	private Immagine[] vettoreImmaginiVettoriali;
	private Cartuccia[] vettoreCartucce;
	
	public Stampante(int numeroMaxImmaginiRaster,int numeroMaxImmaginiVettoriali, double colR, double colG, double colB ) {
		this.numeroMaxImmaginiRaster=numeroMaxImmaginiRaster;
		this.numeroMaxImmaginiVettoriali=numeroMaxImmaginiVettoriali;
		vettoreCartucce=new Cartuccia[3];
		vettoreImmaginiRaster=new Immagine[numeroMaxImmaginiRaster];
		vettoreImmaginiVettoriali= new Immagine[numeroMaxImmaginiVettoriali];
		inizializzaCartucce(colR,colG,colB);
	}
	public void aggiungiImmagineRaster(Immagine img) {
		if(numeroImmaginiRasterAttuale<numeroMaxImmaginiRaster) {
			vettoreImmaginiRaster[numeroImmaginiRasterAttuale]=img;
			numeroImmaginiRasterAttuale++;
		}
	}
	public void aggiungiImmagineVettoriali(Immagine img) {
		if(numeroImmaginiVettorialiAttuale<numeroMaxImmaginiVettoriali) {
			vettoreImmaginiVettoriali[numeroImmaginiVettorialiAttuale]=img;
			numeroImmaginiVettorialiAttuale++;
		}
	}
	public void inizializzaCartucce(double colR, double colG, double colB ) {
		vettoreCartucce[Color.RED.ordinal()]= new Cartuccia(colR, Color.RED);
		vettoreCartucce[Color.GREEN.ordinal()]= new Cartuccia(colG, Color.GREEN);
		vettoreCartucce[Color.BLUE.ordinal()]=new Cartuccia(colB, Color.BLUE);
	}
	
	public void fornireLivelloCartucce() {
		System.out.println("Il livello delle cartucce è il seguente:");
		System.out.println("Rosso: "+vettoreCartucce[Color.RED.ordinal()].getLivello()+ 
						   "\nVerde: "+vettoreCartucce[Color.GREEN.ordinal()].getLivello()+
						   "\nBlu: "+vettoreCartucce[Color.BLUE.ordinal()].getLivello() );
	}
	public double quantoInchiostro(Color col) {
		return vettoreCartucce[col.ordinal()].getLivello();
	}
	public synchronized void stampaImmagineVettoriale() {
		if(numeroImmaginiVettorialiAttuale>0) {
			// solo se sono sufficienti tutti e 3 i colori stampo altrimenti no
			try {
	            // Simula 30 secondi di stampa (fuori dal synchronized per permettere
	            // alla GUI di chiamare passaCartucce() DURANTE la stampa!)
	            Thread.sleep(30000);
	        } catch (InterruptedException e) {
	            Thread.currentThread().interrupt();
	            return;
	        }
			boolean flag= true;
			for(Color c : Color.values()) {
				if(vettoreCartucce[c.ordinal()].getLivello()<vettoreImmaginiVettoriali[numeroImmaginiVettorialiAttuale-1].utilizzoColorePrimario(c)){
					flag=false;
					break;
				}
			}
			if(flag) {
				for(Color c: Color.values()) {
					vettoreCartucce[c.ordinal()].setLivello(vettoreCartucce[c.ordinal()].getLivello() - vettoreImmaginiVettoriali[numeroImmaginiVettorialiAttuale-1].utilizzoColorePrimario(c));
				}
				numeroImmaginiVettorialiAttuale--;
			}else {
				System.out.println("Ricaricare il livello delle cartucce");
				return;
			}
		}else {
			System.out.println("Non ci sono immagini Vettoriali all'interno della stampante.\n");
		}
	}
	public synchronized void stampaImmagineRaster() {
		if(numeroImmaginiRasterAttuale>0) {
			try {
	            // Simula 30 secondi di stampa (fuori dal synchronized per permettere
	            // alla GUI di chiamare passaCartucce() DURANTE la stampa!)
	            Thread.sleep(60000);
	        } catch (InterruptedException e) {
	            Thread.currentThread().interrupt();
	            return;
	        }
			// solo se sono sufficienti tutti e 3 i colori stampo altrimenti no
			boolean flag= true;
			for(Color c : Color.values()) {
				if(vettoreCartucce[c.ordinal()].getLivello()<vettoreImmaginiRaster[numeroImmaginiRasterAttuale-1].utilizzoColorePrimario(c)){
					flag=false;
					break;
				}
			}
			if(flag) {
				for(Color c: Color.values()) {
					vettoreCartucce[c.ordinal()].setLivello(vettoreCartucce[c.ordinal()].getLivello() - vettoreImmaginiRaster[numeroImmaginiRasterAttuale-1].utilizzoColorePrimario(c));
				}
				numeroImmaginiRasterAttuale--;
			}else {
				System.out.println("Ricaricare il livello delle cartucce");
				return;
			}
		}else {
			System.out.println("Non ci sono Immagini Raster dentro la stampante\n.");
		}
		
	}
	public synchronized  List<Object []> passaCartucce() {
		ArrayList<Object[]> lista=new ArrayList<Object[]>();
		
		for(int i=0;i<3;i++) {
			Object[] stringa=new Object[2];
			stringa[0]=vettoreCartucce[i].getColore().name();
			stringa[1]=vettoreCartucce[i].getLivello();
			lista.add(stringa);
		}
		return lista;
		
		
	}
	public Immagine passaProssimaRaster() {
		return vettoreImmaginiRaster[numeroImmaginiRasterAttuale-1];
	}
	public Immagine passaProssimaVettoriale() {
		return vettoreImmaginiVettoriali[numeroImmaginiVettorialiAttuale-1];
	}
	public void sostituzioneCartuccia(Color col, double quantita) {
		vettoreCartucce[col.ordinal()].setLivello(quantita);
	}
	public int getNumeroMaxImmaginiRaster() {
		return numeroMaxImmaginiRaster;
	}
	public void setNumeroMaxImmaginiRaster(int numeroMaxImmaginiRaster) {
		this.numeroMaxImmaginiRaster = numeroMaxImmaginiRaster;
	}
	public int getNumeroImmaginiRasterAttuale() {
		return numeroImmaginiRasterAttuale;
	}
	public void setNumeroImmaginiRasterAttuale(int numeroImmaginiRasterAttuale) {
		this.numeroImmaginiRasterAttuale = numeroImmaginiRasterAttuale;
	}
	public int getNumeroMaxImmaginiVettoriali() {
		return numeroMaxImmaginiVettoriali;
	}
	public void setNumeroMaxImmaginiVettoriali(int numeroMaxImmaginiVettoriali) {
		this.numeroMaxImmaginiVettoriali = numeroMaxImmaginiVettoriali;
	}
	public int getNumeroImmaginiVettorialiAttuale() {
		return numeroImmaginiVettorialiAttuale;
	}
	public void setNumeroImmaginiVettorialiAttuale(int numeroImmaginiVettorialiAttuale) {
		this.numeroImmaginiVettorialiAttuale = numeroImmaginiVettorialiAttuale;
	}
	public Immagine[] getVettoreImmaginiRaster() {
		return vettoreImmaginiRaster;
	}
	public void setVettoreImmaginiRaster(Immagine[] vettoreImmaginiRaster) {
		this.vettoreImmaginiRaster = vettoreImmaginiRaster;
	}
	public Immagine[] getVettoreImmaginiVettoriali() {
		return vettoreImmaginiVettoriali;
	}
	public void setVettoreImmaginiVettoriali(Immagine[] vettoreImmaginiVettoriali) {
		this.vettoreImmaginiVettoriali = vettoreImmaginiVettoriali;
	}
	public Cartuccia[] getVettoreCartucce() {
		return vettoreCartucce;
	}
	public void setVettoreCartucce(Cartuccia[] vettoreCartucce) {
		this.vettoreCartucce = vettoreCartucce;
	}
	
	
}
