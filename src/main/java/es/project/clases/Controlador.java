package es.project.clases;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class Controlador implements ActionListener 
{
	private Vista vista;
	private Modelo modelo;

	public Controlador(Vista vista, Modelo modelo) 
	{
		this.vista = vista;
		this.modelo = modelo;

		this.vista.btnGenerar.addActionListener(this);
		this.vista.btnGenerarNuevo.addActionListener(this);
		this.vista.btnGuardar.addActionListener(this);
		this.vista.btnPortapapeles.addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) 
	{
		// ACCIÓN: BOTÓN GENERAR
		if(e.getSource().equals(vista.btnGenerar))
		{
			String textoIngresado = vista.txtUrl.getText().trim();

			if(textoIngresado.isEmpty() || textoIngresado.equals("https://www.ejemplo.com"))
			{
				JOptionPane.showMessageDialog(vista, "¡Escribe una URL primero!");
				return;
			}
			else
			{
				int exito = 1; 

				try 
				{
					new java.net.URL(textoIngresado).toURI();
				} 
				catch (Exception ex) 
				{
					exito = 0; 
				}

				if (exito == 0)
				{
					JOptionPane.showMessageDialog(vista, "Ha ocurrido un error con el enlace. Pruebe de nuevo");
					vista.txtUrl.setText("");
					vista.txtUrl.requestFocus();
					return;
				}
				
				try 
				{
					int ancho = vista.lblQrResultado.getWidth();
					int alto = vista.lblQrResultado.getHeight();

					BufferedImage imagenQr = modelo.generarCodigoQR(textoIngresado, ancho, alto);

					vista.lblQrResultado.setVisible(true);
					vista.lblQrResultado.setIcon(new ImageIcon(imagenQr));
					
					vista.btnGenerarNuevo.setVisible(true);
					vista.btnGuardar.setVisible(true);
					vista.btnPortapapeles.setVisible(true);
				}
				catch (Exception ex) 
				{
					JOptionPane.showMessageDialog(vista, "Error al generar el QR: " + ex.getMessage());
				}
			}
		}
		
		// ACCIÓN: BOTÓN GENERAR NUEVO
		if(e.getSource().equals(vista.btnGenerarNuevo))
		{
			vista.btnGenerarNuevo.setVisible(false);
			vista.btnGuardar.setVisible(false);
			vista.btnPortapapeles.setVisible(false);
			vista.lblQrResultado.setVisible(false);
			vista.txtUrl.setText("");
			vista.txtUrl.requestFocus();
		}
		
		// !!! CORRECCIÓN: El controlador extrae el contenido de la vista real y llama al modelo !!!
		if(e.getSource().equals(vista.btnGuardar))
		{
			if (vista.lblQrResultado.getIcon() == null) 
			{
				JOptionPane.showMessageDialog(vista, "No hay ningún QR para guardar.");
				return;
			}

			// Recuperamos la imagen de la vista real
			ImageIcon icono = (ImageIcon) vista.lblQrResultado.getIcon();
			BufferedImage imagen = (BufferedImage) icono.getImage();

			// Le mandamos la imagen y la vista al modelo para que haga el proceso de guardado
			modelo.guardarQr(imagen, vista);
			
			vista.btnGenerarNuevo.setVisible(false);
			vista.btnGuardar.setVisible(false);
			vista.lblQrResultado.setVisible(false);
			vista.txtUrl.setText("");
			vista.txtUrl.requestFocus();
		}
		
		if(e.getSource().equals(vista.btnPortapapeles))
		{
			if (vista.lblQrResultado.getIcon() == null) 
			{
				JOptionPane.showMessageDialog(vista, "No hay ningún QR para copiar.");
				return;
			}

			// Extraemos la imagen de la vista real
			ImageIcon icono = (ImageIcon) vista.lblQrResultado.getIcon();
			BufferedImage imagen = (BufferedImage) icono.getImage();

			// ¡Le decimos al modelo que se encargue de todo!
			modelo.copiarAlPortapapeles(imagen, vista);
		}
	}
}