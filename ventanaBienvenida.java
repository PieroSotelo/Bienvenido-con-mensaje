package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Objects;

public class ventanaBienvenida extends JFrame {
    private JButton botonSaludo;

    public ventanaBienvenida() {
        setTitle("Bienvenid@");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Carga del ícono desde la carpeta 'resources'
        try {
            // El método getResource busca el archivo en la ruta del classpath,
            // que Maven y IntelliJ ya configuran para que incluya la carpeta resources
            Image icono = new ImageIcon(Objects.requireNonNull(getClass().getResource("/img.png"))).getImage();
            setIconImage(icono);
        } catch (Exception e) {
            System.err.println("No se pudo cargar el ícono: " + e.getMessage());
        }

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 50));
        panel.setBackground(new Color(230, 240, 250));

        botonSaludo = new JButton("Mostrar saludo");
        botonSaludo.setFont(new Font("Arial", Font.BOLD, 16));
        botonSaludo.setBackground(new Color(150, 200, 255));
        botonSaludo.setForeground(Color.WHITE);
        botonSaludo.setFocusPainted(false);

        botonSaludo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                manejadorEventoss.mostrarSaludoPersonalizado(ventanaBienvenida.this);
            }
        });

        panel.add(botonSaludo);
        add(panel);
        setVisible(true);
    }
}