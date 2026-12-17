package model.esercizio;


public abstract class Forma {
	private ColorRGB col;
	private ETipoForme tipo;
	
	public Forma(ColorRGB col, ETipoForme tipo) {
		this.col=col;
		this.setTipo(tipo);
	}

	

	public ColorRGB getCol() {
		return col;
	}

	public void setCol(ColorRGB col) {
		this.col = col;
	}
	
	public abstract double area();
	public abstract double perimetro();
	
	public ETipoForme getTipo() {
		return tipo;
	}
	public void setTipo(ETipoForme tipo) {
		this.tipo = tipo;
	}
	
}
