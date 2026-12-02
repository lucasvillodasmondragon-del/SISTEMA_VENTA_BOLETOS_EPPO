package Patrones.Estructurales;

import javax.swing.JOptionPane;

/** Implementación concreta Bridge para mostrar el boleto en una ventana Swing. */
public class EmisionDialogo implements CanalEmision {
    @Override public void enviar(String contenido) {
        JOptionPane.showMessageDialog(null, contenido, "Boleto EPPO", JOptionPane.INFORMATION_MESSAGE);
    }
}
