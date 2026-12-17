package Controller;
import View.PaginaPrincipale;
import model.esercizio.Stampante;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class Controller {
	PaginaPrincipale view;
	Stampante model;
	
	public Controller(PaginaPrincipale view, Stampante model) {
		this.view=view;
		this.model=model;
		
		this.view.aggiornaTabella(model.passaCartucce());
		
		this.view.addListenerStampaRaster(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent a) {
				model.stampaImmagineRaster();
				view.aggiornaTabella(model.passaCartucce());
			}
		});
		
		this.view.addListenerStampaVettoriale(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent a) {
				model.stampaImmagineVettoriale();
				view.aggiornaTabella(model.passaCartucce());
			}
		});
	}
	
}
		
	


