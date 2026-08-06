package es.project.clases;

import javax.swing.JFrame;

public class Main {

	public static void main(String[] args) {
		
		Modelo modelo = new Modelo();
		Vista ventana = new Vista();
		
		Controlador controlador = new Controlador(ventana, modelo);
		
		// Acciones básicas para que funcione
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventana.setLocationRelativeTo(null); // Centrar en pantalla
		ventana.setVisible(true); // Mostrar la ventana
		
		ventana.btnGenerarNuevo.setVisible(false);
		ventana.btnGuardar.setVisible(false);
		ventana.btnPortapapeles.setVisible(false);
		
	}

}