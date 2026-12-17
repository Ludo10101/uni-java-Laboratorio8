package Main;

import Controller.Controller;
import View.PaginaPrincipale;
import model.esercizio.ColorRGB;
import model.esercizio.ImmagineRaster;
import model.esercizio.ImmagineVettoriale;
import model.esercizio.Pixel;
import model.esercizio.Stampante;
import model.forme.Quadrato;

public class Main {
	public static void main(String[] args) {
		Stampante model = new Stampante(5,5,1000,1000,1000);
		
		
		// Creo delle immagini vettoriali e raster e le carico nel model:
		ImmagineVettoriale immagineVettoriale= new ImmagineVettoriale(3);
		immagineVettoriale.aggiungiForma(new Quadrato(new ColorRGB(2,3,4),3));
		
		Pixel[][] matricePixel= new Pixel[2][2];
		double areaPixel=2;
		matricePixel[0][0]=new Pixel(new ColorRGB(2,3,4),areaPixel);
		matricePixel[0][1]=new Pixel(new ColorRGB(2,3,4),areaPixel);
		matricePixel[1][0]=new Pixel(new ColorRGB(2,3,4),areaPixel);
		matricePixel[1][1]=new Pixel(new ColorRGB(2,3,4),areaPixel);
		
		ImmagineRaster immagineRaster=new ImmagineRaster(2,2,3);
		
		
		immagineRaster.setMatricePixel(matricePixel);
		model.aggiungiImmagineRaster(immagineRaster);
		model.aggiungiImmagineVettoriali(immagineVettoriale);
		
		System.out.println("Le immagini vettoriali attuali sono:" +model.getNumeroImmaginiVettorialiAttuale());
		
		
		PaginaPrincipale view= new PaginaPrincipale();
		Controller controller=new Controller(view,model);
		
		view.setVisible(true);
		
	}

}
