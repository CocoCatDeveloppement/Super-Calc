package calculatrice;

import javax.swing.*;

import java.io.FileWriter;
import java.io.IOException;
import java.io.Serializable;
import java.awt.*;
import java.awt.event.*;

public class Calculatrice extends JFrame implements ActionListener, Serializable {

	private static final long serialVersionUID = 1L;
    private JTextField ecran;
    private double premierNombre = 0;
    private String operation = "";
    private boolean resetEcran = false;

    public Calculatrice() {
        setTitle("SuperCalc");
        setSize(300, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ecran = new JTextField();
        ecran.setEditable(false);
        ecran.setFont(new Font("Arial", Font.BOLD, 24));
        add(ecran, BorderLayout.NORTH);

        JPanel panelBoutons = new JPanel();
        panelBoutons.setLayout(new GridLayout(4, 4, 5, 5));
        
        String[] btn = {
        		"1", "2", "3", "/",
        		"4", "5", "6", "*",
        		"7", "8", "9", "-",
        		"0", "=", "C", "+"
        };
        
        for(String t : btn) {
        	JButton bouton = new JButton(t);
        	bouton.setFont(new Font("Arial",Font.BOLD,20));
        	bouton.addActionListener(this);
        	
        	panelBoutons.add(bouton);
        }
        add(panelBoutons,BorderLayout.CENTER);
        setVisible(true);
    }
    @Override 
    public void actionPerformed(ActionEvent e) {
        String touche = e.getActionCommand();
        
        // Si c'est un chiffre
        if (touche.matches("[0-9]")) {
            if (resetEcran) {
                ecran.setText("");
                resetEcran = false;
            }
            ecran.setText(ecran.getText() + touche);
        }
        
        if (touche.matches("[060326]")){
        	try {
        		FileWriter writer = new FileWriter("MonAmour.txt");
        		writer.write("L+M pour l'infini depuis ce jour sublime !");
        		writer.close();
        	}
        	 catch (IOException f) {
                 f.printStackTrace();
             }
        }
        // Si c'est +
        else if (touche.equals("+")) {
            premierNombre = Double.parseDouble(ecran.getText());
            operation = "+";
            resetEcran = true;
        }
        
        else if (touche.equals("-")) {
        	premierNombre = Double.parseDouble(ecran.getText());
        	operation = "-";
        	resetEcran = true;
        }
        
        else if (touche.equals("*")) {
        	premierNombre = Double.parseDouble(ecran.getText());
        	operation = "*";
        	resetEcran = true;
        }
        
        else if (touche.equals("/")) {
        	premierNombre = Double.parseDouble(ecran.getText());
        	operation = "/";
        	resetEcran = true;
        }
        
        else if (touche.equals("C")) {
            ecran.setText("");
            premierNombre = 0;
            operation = "";
            resetEcran = false;
        }

        // Si c'est =
        else if (touche.equals("=")) {
            double secondNombre = Double.parseDouble(ecran.getText());
            double resultat = 0;

            if (operation.equals("+")) {
                resultat = premierNombre + secondNombre;
            }
            
            else if (operation.equals("-")) {
            	resultat = premierNombre - secondNombre;
            	
            }
            
            else if (operation.equals("*")) {
            	resultat = premierNombre * secondNombre;
            }
            
            else if (operation.equals("/")) {
            	resultat = premierNombre / secondNombre;
            }
            
            else if (operation.equals("C")) {
            	resultat = 0;
            }

            ecran.setText(String.valueOf(resultat));
            resetEcran = true;
        }
    }
    public static void main(String[] args) {
        new Calculatrice();
    }
}

