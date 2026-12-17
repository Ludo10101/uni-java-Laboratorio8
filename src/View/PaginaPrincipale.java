package View;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class PaginaPrincipale extends JFrame {
    private static final long serialVersionUID = 1L;
    
    private JButton btnStampaImmagineRaster;
    private JButton btnStampaImmagineVettoriale;
    private DefaultTableModel tableModel;
    private JTable tabellaLivelli;

    public PaginaPrincipale() {
        // 1. Impostazioni di base della finestra
        super("Gestione Stampante");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // 2. Pannello principale con un po' di margine interno (padding)
        JPanel pannelloPrincipale = new JPanel(new BorderLayout(10, 10));
        pannelloPrincipale.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 3. Creazione tabella e modello non editabile
        String[] colonne = {"Colore Cartuccia", "Livello"};
        tableModel = new DefaultTableModel(colonne, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabellaLivelli = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tabellaLivelli);

        // 4. Creazione bottoni e pannello dedicato per tenerli affiancati in basso
        JPanel pannelloBottoni = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnStampaImmagineRaster = new JButton("Stampa immagine raster");
        btnStampaImmagineVettoriale = new JButton("Stampa immagine vettoriale");
        pannelloBottoni.add(btnStampaImmagineRaster);
        pannelloBottoni.add(btnStampaImmagineVettoriale);

        // 5. Aggiunta dei componenti nelle posizioni corrette del BorderLayout
        pannelloPrincipale.add(scrollPane, BorderLayout.CENTER);
        pannelloPrincipale.add(pannelloBottoni, BorderLayout.SOUTH);

        // Aggiunta del pannello principale al JFrame
        setContentPane(pannelloPrincipale);

        // 6. Dimensionamento e posizionamento
        setSize(500, 300); // Oppure usa pack() se preferisci dimensioni automatiche
        setLocationRelativeTo(null); // Centra la finestra sullo schermo
        setVisible(true);
    }

    public void aggiornaTabella(List<Object[]> righe) {
        tableModel.setRowCount(0);
        for (Object[] o : righe) {
            tableModel.addRow(o);
        }
    }
    public void addListenerStampaRaster(ActionListener l) {
    	btnStampaImmagineRaster.addActionListener(l);
    }
    public void addListenerStampaVettoriale(ActionListener l) {
    	btnStampaImmagineVettoriale.addActionListener(l);
    }

    // Getter utili per il Controller
    public JButton getBtnStampaImmagineRaster() {
        return btnStampaImmagineRaster;
    }

    public JButton getBtnStampaImmagineVettoriale() {
        return btnStampaImmagineVettoriale;
    }
    
}