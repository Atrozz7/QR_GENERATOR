package es.project.clases;

import java.awt.Color;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JSeparator;
import javax.swing.JTextField;

public class Vista extends JFrame
{
	private static final long serialVersionUID = -5803178075913995683L;

	public JTextField txtUrl;
	public JButton btnGenerar;
	// !!! AÑADIDO: Declaramos el contenedor para el QR como público !!!
	public JLabel lblQrResultado;
	public JButton btnGuardar, btnGenerarNuevo, btnPortapapeles;

	public Vista() 
	{
		setResizable(false);		
		setTitle("Generador de códigos QR");
		setSize(450, 360); // Ajustamos ligeramente el alto para que el QR respire bien abajo
		getContentPane().setLayout(null);

		JLabel lblPrimero = new JLabel("Introduzca la URL:");
		lblPrimero.setBounds(167, 23, 114, 14);
		getContentPane().add(lblPrimero);

		txtUrl = new JTextField();
		txtUrl.setToolTipText("");
		txtUrl.setBounds(122, 48, 179, 20);
		getContentPane().add(txtUrl);
		txtUrl.setColumns(10);

		txtUrl.setText("https://www.ejemplo.com");
		txtUrl.setForeground(Color.GRAY);

		btnGenerar = new JButton("Generar");
		btnGenerar.setBounds(167, 79, 89, 23);
		getContentPane().add(btnGenerar);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(10, 115, 414, 2); 
		getContentPane().add(separator);

		// !!! AÑADIDO: Inicializamos el contenedor del QR justo debajo de la línea separadora !!!
		lblQrResultado = new JLabel("");
		lblQrResultado.setBounds(42, 129, 200, 200); // Centrado y con buen tamaño para el QR
		lblQrResultado.setHorizontalAlignment(JLabel.CENTER); // Centra la imagen dentro del propio Label
		getContentPane().add(lblQrResultado);
		
		btnGuardar = new JButton("Guardar");
		btnGuardar.setBounds(268, 153, 89, 23);
		getContentPane().add(btnGuardar);
		
		btnGenerarNuevo = new JButton("Generar Nuevo");
		btnGenerarNuevo.setBounds(268, 241, 119, 23);
		getContentPane().add(btnGenerarNuevo);
		
		btnPortapapeles = new JButton("Copiar al portapapeles");
		btnPortapapeles.setBounds(257, 197, 167, 23);
		getContentPane().add(btnPortapapeles);

		txtUrl.addFocusListener(new FocusAdapter() 
		{
			@Override
			public void focusGained(FocusEvent e) 
			{
				if (txtUrl.getText().equals("https://www.ejemplo.com")) {
					txtUrl.setText("");
					txtUrl.setForeground(Color.BLACK);
				}
			}

			@Override
			public void focusLost(FocusEvent e) 
			{
				if (txtUrl.getText().isEmpty()) 
				{
					txtUrl.setText("https://www.ejemplo.com");
					txtUrl.setForeground(Color.GRAY);
				}
			}
		});
	}
}