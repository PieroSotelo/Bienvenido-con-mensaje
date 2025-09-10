package org.example;

import javax.swing.*;
import java.util.Locale;

public class manejadorEventoss {
    public static void mostrarSaludoPersonalizado(JFrame parentFrame) {
        String nombre = JOptionPane.showInputDialog(parentFrame, "¿Cuál es tu nombre?", "Ingresar Nombre", JOptionPane.QUESTION_MESSAGE);

        if (nombre == null || nombre.trim().isEmpty()) {
            JOptionPane.showMessageDialog(parentFrame, "¡Operación cancelada o nombre no ingresado!", "Aviso", JOptionPane.WARNING_MESSAGE);
        } else {
            String nombreLimpio = nombre.trim();
            Locale locale = Locale.getDefault();
            String mensaje;
            if (locale.getLanguage().equals("es")) {
                mensaje = String.format("¡Hola, %s! ¡Buen trabajo!", nombreLimpio);
            } else {
                mensaje = String.format("Hello, %s !Good Jod!", nombreLimpio);
            }
            JOptionPane.showMessageDialog(parentFrame, mensaje, "Saludo", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}