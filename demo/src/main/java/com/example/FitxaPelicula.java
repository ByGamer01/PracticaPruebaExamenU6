package com.example;

import java.awt.GridLayout;
import java.awt.Font;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

/**
 * EXAMEN PRÀCTIC - Gestió de fitxes de pel·lícules
 * 
 * CONEXIÓN CON LOS EJERCICIOS DE PREPARACIÓN:
 * 
 * Ej.1 (Comptador de Clics) → JButton + JLabel + ActionListener
 *     Se usa en: botón "Mostrar Ficha" y botón "Contar Vocales"
 * 
 * Ej.2 (Mirall de Text) → JTextField para entrada de datos
 *     Se usa en: campo de texto del título de la película
 * 
 * Ej.7 (Selector de Font amb JSlider) → JSlider + ChangeListener
 *     Se usa en: slider para seleccionar el año de estreno
 * 
 * Ej.9 (Salutació Personalitzada amb ComboBox) → JComboBox + JOptionPane
 *     Se usa en: combo del género, combo de vocales, y diálogo de aviso de Terror
 * 
 * Ej.5 (Sumadora Express) → Lógica de procesamiento + mostrar resultado en JLabel
 *     Se usa en: contar vocales y mostrar la ficha
 */
public class FitxaPelicula extends JFrame implements ActionListener, ChangeListener {

    // --- Atributos de clase ---
    // Necesitamos acceder a estos componentes desde los métodos de eventos
    private JTextField txtTitulo;
    private JComboBox<String> comboGenero;
    private JSlider sliderAnyo;
    private JLabel lblAnyoSeleccionado;
    private JLabel lblFicha;
    private JComboBox<String> comboVocal;
    private JLabel lblVocales;

    public FitxaPelicula() {
        // --- Configuración básica de la ventana ---
        this.setTitle("Ficha de Película");
        this.setSize(400, 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Usamos un GridLayout de 10 filas x 2 columnas para organizar todo
        // (Viene del concepto de Layout Managers que practicamos en varios ejercicios)
        JPanel panel = new JPanel(new GridLayout(10, 2, 5, 5));
        this.add(panel);

        // =====================================================
        // FILA 1: Título de la película (viene del Ej.2 - Mirall de Text)
        // Concepto: JTextField para capturar entrada del usuario
        // =====================================================
        panel.add(new JLabel("Título de la película:"));
        txtTitulo = new JTextField();
        panel.add(txtTitulo);

        // =====================================================
        // FILA 2: Género con JComboBox (viene del Ej.9 - Salutació Personalitzada)
        // Concepto: JComboBox para seleccionar de una lista desplegable
        // =====================================================
        panel.add(new JLabel("Género:"));
        String[] generos = {"Acció", "Comèdia", "Drama", "Terror", "Ciència Ficció"};
        comboGenero = new JComboBox<>(generos);
        panel.add(comboGenero);

        // =====================================================
        // FILAS 3-4: Año con JSlider (viene del Ej.7 - Selector de Font)
        // Concepto: JSlider + ChangeListener para valor dinámico
        // =====================================================
        panel.add(new JLabel("Año de estreno:"));
        sliderAnyo = new JSlider(1900, 2025, 2000);
        sliderAnyo.setMajorTickSpacing(25);    // Marcas grandes cada 25 años
        sliderAnyo.setMinorTickSpacing(5);     // Marcas pequeñas cada 5 años
        sliderAnyo.setPaintTicks(true);        // Mostrar las marcas
        sliderAnyo.setPaintLabels(true);       // Mostrar los números
        sliderAnyo.addChangeListener(this);    // Conectar el ChangeListener
        panel.add(sliderAnyo);

        panel.add(new JLabel("Año seleccionado:"));
        lblAnyoSeleccionado = new JLabel("2000");
        panel.add(lblAnyoSeleccionado);

        // =====================================================
        // FILA 5: Botón "Mostrar Ficha" (viene del Ej.1 - Comptador de Clics)
        // Concepto: JButton + ActionListener para ejecutar acción al hacer clic
        // =====================================================
        panel.add(new JLabel()); // celda vacía para alinear
        JButton btnMostrar = new JButton("Mostrar Ficha");
        btnMostrar.setActionCommand("mostrar");
        btnMostrar.addActionListener(this);
        panel.add(btnMostrar);

        // =====================================================
        // FILA 6: Etiqueta resultado de la ficha (viene del Ej.5 - Sumadora Express)
        // Concepto: JLabel para mostrar el resultado de un procesamiento
        // =====================================================
        lblFicha = new JLabel(" ");
        panel.add(lblFicha);
        panel.add(new JLabel()); // celda vacía

        // =====================================================
        // FILA 7: Selector de vocal (viene del Ej.9 otra vez - JComboBox)
        // =====================================================
        panel.add(new JLabel("Selecciona una vocal:"));
        String[] vocales = {"A", "E", "I", "O", "U"};
        comboVocal = new JComboBox<>(vocales);
        panel.add(comboVocal);

        // =====================================================
        // FILA 8: Botón "Contar Vocales" (Ej.1 de nuevo - ActionListener)
        // =====================================================
        panel.add(new JLabel()); // celda vacía
        JButton btnVocales = new JButton("Contar Vocales");
        btnVocales.setActionCommand("vocales");
        btnVocales.addActionListener(this);
        panel.add(btnVocales);

        // =====================================================
        // FILA 9: Resultado del conteo de vocales
        // =====================================================
        lblVocales = new JLabel("Número de vocales: 0");
        panel.add(lblVocales);
        panel.add(new JLabel()); // celda vacía

        this.setVisible(true);
    }

    // =====================================================
    // ChangeListener para el JSlider (Ej.7 - Selector de Font)
    // Se ejecuta cada vez que el usuario mueve el slider
    // =====================================================
    @Override
    public void stateChanged(ChangeEvent evt) {
        int anyo = sliderAnyo.getValue();
        lblAnyoSeleccionado.setText(String.valueOf(anyo));
    }

    // =====================================================
    // ActionListener para los botones (Ej.1 - Comptador de Clics)
    // Usamos getActionCommand() para saber qué botón se pulsó
    // =====================================================
    @Override
    public void actionPerformed(ActionEvent evt) {
        String comando = evt.getActionCommand();

        if (comando.equals("mostrar")) {
            mostrarFicha();
        } else if (comando.equals("vocales")) {
            contarVocales();
        }
    }

    // =====================================================
    // Método: mostrar la ficha de la película
    // Incluye aviso de Terror con JOptionPane (Ej.9 - Salutació Personalitzada)
    // =====================================================
    private void mostrarFicha() {
        String titulo = txtTitulo.getText();
        String genero = (String) comboGenero.getSelectedItem();
        int anyo = sliderAnyo.getValue();

        // Mostrar la ficha en la etiqueta
        lblFicha.setText("Pel·lícula: " + titulo + " | Gènere: " + genero + " | Any: " + anyo);

        // Si el género es Terror, mostrar aviso con JOptionPane
        // (Concepto del Ej.9: usar JOptionPane para mostrar mensajes emergentes)
        if (genero.equals("Terror")) {
            JOptionPane.showMessageDialog(
                this,
                "⚠ Atenció! Has seleccionat una pel·lícula de Terror!",
                "Avís",
                JOptionPane.WARNING_MESSAGE
            );
        }
    }

    // =====================================================
    // Método: contar vocales en el título (Ej.5 - Sumadora Express)
    // Concepto: procesar datos y mostrar resultado en un JLabel
    // =====================================================
    private void contarVocales() {
        String titulo = txtTitulo.getText().toUpperCase(); // Pasamos a mayúsculas para comparar fácil
        String vocal = (String) comboVocal.getSelectedItem();

        int contador = 0;
        for (int i = 0; i < titulo.length(); i++) {
            if (String.valueOf(titulo.charAt(i)).equals(vocal)) {
                contador++;
            }
        }

        lblVocales.setText("Número de vocales: " + contador);
    }

    // =====================================================
    // Main para ejecutar
    // =====================================================
    public static void main(String[] args) {
        new FitxaPelicula();
    }
}