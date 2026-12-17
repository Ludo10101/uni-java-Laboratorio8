package model.forme;

import model.esercizio.ColorRGB;
import model.esercizio.ETipoForme;
import model.esercizio.Forma;

public class Cerchio extends Forma {
	private double raggio;
	public Cerchio(ColorRGB col, double raggio) {
		super(col,ETipoForme.CERCHIO);
		this.raggio=raggio;
		
	}
	
	@Override
	public double area() {
		return (Math.PI*Math.pow(raggio,2));
	}
	
	@Override
	public double perimetro() {
		return 2*Math.PI*raggio;
	}
	
	
	//getter
	public double getRaggio() {
		return raggio;
	}
	//setter
	
	public void setRaggio(double a) {
		raggio=a;
	}

}
