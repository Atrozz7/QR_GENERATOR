package es.project.clases;

import java.awt.Image;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

public class Modelo 
{
	public BufferedImage generarCodigoQR(String enlace, int ancho, int alto) throws Exception 
	{
		QRCodeWriter qrCodeWriter = new QRCodeWriter();
		BitMatrix bitMatrix = qrCodeWriter.encode(enlace, BarcodeFormat.QR_CODE, ancho, alto);
		return MatrixToImageWriter.toBufferedImage(bitMatrix);
	}

	// !!! AÑADIDO: El método guardarQr vive aquí y recibe la imagen y la ventana de la Vista !!!
	public void guardarQr(BufferedImage imagen, Vista vista)
	{
		JFileChooser fc = new JFileChooser();
		fc.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY); 
		fc.setDialogTitle("Selecciona la carpeta de destino para el QR");

		if (fc.showSaveDialog(vista) == JFileChooser.APPROVE_OPTION) 
		{
			File carpetaLocal = fc.getSelectedFile();
			String nombreFichero = "codigo_qr.png"; 
			String rutaLocalCompleta = carpetaLocal.getAbsolutePath() + "/" + nombreFichero;

			try 
			{
				File archivoFinal = new File(rutaLocalCompleta);

				if (ImageIO.write(imagen, "png", archivoFinal)) 
				{
					JOptionPane.showMessageDialog(vista, "QR guardado con éxito en:\n" + rutaLocalCompleta);
				}
				else 
				{
					JOptionPane.showMessageDialog(vista, "No se pudo guardar el código QR.", "Error", JOptionPane.ERROR_MESSAGE);
				}
			} 
			catch (java.io.IOException e) 
			{
				JOptionPane.showMessageDialog(vista, "Error de escritura: " + e.getMessage());
				e.printStackTrace();
			}
		}
	}

	public void copiarAlPortapapeles(BufferedImage imagen, Vista vista) 
	{
		try 
		{
			// Usamos la clase interna de abajo para envolver la imagen
			MiContenedorDeImagen seleccionable = new MiContenedorDeImagen(imagen);

			// La mandamos al portapapeles del sistema
			java.awt.Toolkit.getDefaultToolkit().getSystemClipboard().setContents(seleccionable, null);

			JOptionPane.showMessageDialog(vista, "¡Código QR copiado al portapapeles!");
		} 
		catch (Exception ex) 
		{
			JOptionPane.showMessageDialog(vista, "Error al copiar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
			ex.printStackTrace();
		}
	}

	private class MiContenedorDeImagen implements Transferable 
	{
		private Image img;

		public MiContenedorDeImagen(Image img) 
		{
			this.img = img;
		}

		@Override
		public DataFlavor[] getTransferDataFlavors() 
		{
			return new DataFlavor[] 
			{ 
					DataFlavor.imageFlavor 
			};
		}

		@Override
		public boolean isDataFlavorSupported(DataFlavor flavor) 
		{
			return DataFlavor.imageFlavor.equals(flavor);
		}

		@Override
		public Object getTransferData(DataFlavor flavor) throws UnsupportedFlavorException, IOException 
		{
			if (isDataFlavorSupported(flavor)) 
			{
				return img;
			} 
			else 
			{
				throw new UnsupportedFlavorException(flavor);
			}
		}
	}
}