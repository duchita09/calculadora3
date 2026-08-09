package localhost.dvasquez;

import javax.swing.*;
import java.awt.*;

public class Main {

    static double numero1 = 0;
    static String operacion = "";

    public static void main(String[] args) {

        // ventana tamaño
        JFrame ventana = new JFrame("Calculadora");
        ventana.setSize(300, 420);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);


        // pantalla de la calculadora .
        JTextField pantalla = new JTextField();
        pantalla.setFont(new Font("Arial", Font.BOLD, 22));
        pantalla.setHorizontalAlignment(JTextField.RIGHT);
        pantalla.setEditable(false);


        //panel para los botones
        JPanel botones = new JPanel();
        botones.setOpaque(false);
        botones.setLayout(new GridLayout(5, 4, 4, 4));

        // botones
        JButton ac = new JButton("AC");
        JButton del = new JButton("DEL");
        JButton porcentaje = new JButton("%");
        JButton division = new JButton("÷");

        JButton siete = new JButton("7");
        JButton ocho = new JButton("8");
        JButton nueve = new JButton("9");
        JButton multiplicacion = new JButton("×");

        JButton cuatro = new JButton("4");
        JButton cinco = new JButton("5");
        JButton seis = new JButton("6");
        JButton resta = new JButton("-");

        JButton uno = new JButton("1");
        JButton dos = new JButton("2");
        JButton tres = new JButton("3");
        JButton suma = new JButton("+");

        JButton cero = new JButton("0");
        JButton punto = new JButton(".");
        JButton igual = new JButton("=");

        // color morado para los botones
        Color morado = new Color(145, 80, 190);

        JButton[] lista = {
                ac, del, porcentaje, division,
                siete, ocho, nueve, multiplicacion,
                cuatro, cinco, seis, resta,
                uno, dos, tres, suma,
                cero, punto, igual
        };

        // configuracion de los botones
        for (JButton boton : lista) {

            boton.setBackground(morado);
            boton.setForeground(Color.WHITE);
            boton.setFont(new Font("Arial", Font.BOLD, 14));
            boton.setFocusPainted(false);
        }

        // agregar los botones en la pantalla
        botones.add(ac);
        botones.add(del);
        botones.add(porcentaje);
        botones.add(division);

        botones.add(siete);
        botones.add(ocho);
        botones.add(nueve);
        botones.add(multiplicacion);

        botones.add(cuatro);
        botones.add(cinco);
        botones.add(seis);
        botones.add(resta);

        botones.add(uno);
        botones.add(dos);
        botones.add(tres);
        botones.add(suma);

        botones.add(cero);
        botones.add(punto);
        botones.add(igual);

        // mostrar los botnes

        // numeros pantalla
        cero.addActionListener(e ->
                pantalla.setText(pantalla.getText() + "0"));

        uno.addActionListener(e ->
                pantalla.setText(pantalla.getText() + "1"));

        dos.addActionListener(e ->
                pantalla.setText(pantalla.getText() + "2"));

        tres.addActionListener(e ->
                pantalla.setText(pantalla.getText() + "3"));

        cuatro.addActionListener(e ->
                pantalla.setText(pantalla.getText() + "4"));

        cinco.addActionListener(e ->
                pantalla.setText(pantalla.getText() + "5"));

        seis.addActionListener(e ->
                pantalla.setText(pantalla.getText() + "6"));

        siete.addActionListener(e ->
                pantalla.setText(pantalla.getText() + "7"));

        ocho.addActionListener(e ->
                pantalla.setText(pantalla.getText() + "8"));

        nueve.addActionListener(e ->
                pantalla.setText(pantalla.getText() + "9"));

        // punto decimal
        punto.addActionListener(e -> {

            if (!pantalla.getText().contains(".")) {
                pantalla.setText(pantalla.getText() + ".");
            }

        });

        // +
        suma.addActionListener(e -> {

            numero1 = Double.parseDouble(pantalla.getText());
            operacion = "+";
            pantalla.setText("");

        });

        // -
        resta.addActionListener(e -> {

            numero1 = Double.parseDouble(pantalla.getText());
            operacion = "-";
            pantalla.setText("");

        });

        // *
        multiplicacion.addActionListener(e -> {

            numero1 = Double.parseDouble(pantalla.getText());
            operacion = "*";
            pantalla.setText("");

        });

        // /
        division.addActionListener(e -> {

            numero1 = Double.parseDouble(pantalla.getText());
            operacion = "/";
            pantalla.setText("");

        });

        // %
        porcentaje.addActionListener(e -> {

            double numero = Double.parseDouble(pantalla.getText());

            numero = numero / 100;

            pantalla.setText(String.valueOf(numero));

        });

        // =
        igual.addActionListener(e -> {

            if (pantalla.getText().isEmpty()) {
                return;
            }

            double numero2 = Double.parseDouble(pantalla.getText());
            double resultado = 0;

            if (operacion.equals("+")) {
                resultado = numero1 + numero2;
            }

            if (operacion.equals("-")) {
                resultado = numero1 - numero2;
            }

            if (operacion.equals("*")) {
                resultado = numero1 * numero2;
            }

            if (operacion.equals("/")) {

                if (numero2 == 0) {
                    pantalla.setText("Error");
                    return;
                }

                resultado = numero1 / numero2;
            }

            pantalla.setText(String.valueOf(resultado));

        });

        // AC
        ac.addActionListener(e -> {

            pantalla.setText("");
            numero1 = 0;
            operacion = "";

        });

        // DEL
        del.addActionListener(e -> {

            String texto = pantalla.getText();

            if (!texto.isEmpty()) {

                pantalla.setText(
                        texto.substring(0, texto.length() - 1)
                );

            }

        });

        // para poder mostrar una ventana
        ventana.setVisible(true);
    }
}