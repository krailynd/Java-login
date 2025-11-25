package PROYECTO_X;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.BorderFactory;
// --- NUEVAS IMPORTACIONES PARA EL ÍCONO ---
import java.awt.Image;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import javax.imageio.ImageIO;

/**
 *
 * @author UPSJB
 */
public class Calculadora extends javax.swing.JFrame {

    private JTextField display; // Pantalla de la calculadora
    private JTextField historyDisplay; // Pantalla para el historial

    // --- LÓGICA NATIVA ---
    private double primerOperando = 0.0;
    private String operador = "";
    private boolean newEntry = true; 

    /**
     * Constructor
     */
    public Calculadora() {
        initComponentsCustom(); // Primero inicializa los componentes
        
        // --- INICIO: CÓDIGO DEL ÍCONO ---
        // Ponemos esto aquí, en el constructor
        try {
            // 1. Crear el objeto URL con el link que diste
            URL iconURL = new URL("https://cdn-icons-png.flaticon.com/512/44/44749.png");
            
            // 2. Leer la imagen desde la URL
            Image icon = ImageIO.read(iconURL);
            
            // 3. Establecer la imagen como el ícono del JFrame
            setIconImage(icon);
            
        } catch (MalformedURLException e) {
            System.out.println("Error: URL del ícono mal formada.");
            // e.printStackTrace(); 
        } catch (IOException e) {
            System.out.println("Error: No se pudo leer el ícono (¿sin internet?)");
            // e.printStackTrace(); 
        }
        // --- FIN: CÓDIGO DEL ÍCONO ---
    }

    private void initComponentsCustom() {
        // --- ESTILO DE LA VENTANA ---
        setTitle("Calculadora Científica (Nativa)");
        setSize(400, 500); // Tamaño de la calculadora
        setLocationRelativeTo(null); // Centrar en la pantalla
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
        
        // Estilo Rojo Opaco (R, G, B)
        Color rojoOpaco = new Color(180, 40, 40);
        Color blanco = Color.WHITE;

        Container contentPane = getContentPane();
        contentPane.setBackground(rojoOpaco);
        contentPane.setLayout(new BorderLayout(5, 5)); // Layout principal

        // --- 1. PANTALLAS (Display principal y de historial) ---
        
        // Display de Historial (arriba)
        historyDisplay = new JTextField();
        historyDisplay.setEditable(false);
        historyDisplay.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        historyDisplay.setHorizontalAlignment(JTextField.RIGHT);
        historyDisplay.setForeground(Color.GRAY);
        historyDisplay.setBackground(new Color(245, 245, 245));
        historyDisplay.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        // Display Principal (abajo)
        display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Segoe UI", Font.BOLD, 28));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setBackground(new Color(240, 240, 240)); 
        display.setForeground(Color.BLACK);
        display.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
        display.setText("0"); // Iniciar en 0

        // Panel para agrupar las dos pantallas
        JPanel displayPanel = new JPanel(new BorderLayout());
        displayPanel.add(historyDisplay, BorderLayout.NORTH);
        displayPanel.add(display, BorderLayout.CENTER);
        
        contentPane.add(displayPanel, BorderLayout.NORTH);

        // --- 2. PANEL DE BOTONES ---
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(rojoOpaco);
        buttonPanel.setLayout(new GridLayout(6, 5, 8, 8)); 
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        // Botones redefinidos para la lógica nativa
        String[] buttons = {
            "sin", "cos", "tan", "C", "CE",
            "log10", "ln", "^", "√", "x^2",
            "7", "8", "9", "/", "PI",
            "4", "5", "6", "*", "e",
            "1", "2", "3", "-", "%",
            "0", ".", "±", "+", "="
        };
        
        ButtonClickListener listener = new ButtonClickListener();

        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Segoe UI", Font.BOLD, 16));
            button.setBackground(blanco);
            button.setForeground(rojoOpaco);
            button.setFocusable(false);
            
            if ("= C CE / * - +".contains(text)) {
                button.setBackground(new Color(255, 230, 230)); 
            }
            button.addActionListener(listener);
            buttonPanel.add(button);
        }

        contentPane.add(buttonPanel, BorderLayout.CENTER);
    }

    /**
     * Clase interna para manejar todos los eventos de los botones
     */
    private class ButtonClickListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand(); // Obtiene el texto del botón presionado

            try {
                // Lógica de Números y Punto
                if ("0123456789.".contains(command)) {
                    if (newEntry) {
                        display.setText(command);
                        newEntry = false;
                    } else {
                        if (command.equals(".") && display.getText().contains(".")) {
                            return; // Evitar múltiples puntos decimales
                        }
                        display.setText(display.getText() + command);
                    }
                }
                // Lógica de Operadores (+, -, *, /)
                else if ("+-*/".contains(command)) {
                    if (!operador.isEmpty() && !newEntry) {
                        calculate();
                    }
                    primerOperando = Double.parseDouble(display.getText());
                    operador = command;
                    historyDisplay.setText(formatResult(primerOperando) + " " + operador); // ACTUALIZA HISTORIAL
                    newEntry = true;
                }
                // Lógica del Igual (=)
                else if ("=".equals(command)) {
                    calculate();
                    operador = ""; // Limpiar operador después de igual
                }
                // Lógica de Limpieza
                else if ("C".equals(command)) {
                    primerOperando = 0.0;
                    operador = "";
                    display.setText("0");
                    historyDisplay.setText(""); // ACTUALIZA HISTORIAL
                    newEntry = true;
                }
                else if ("CE".equals(command)) {
                    display.setText("0");
                    newEntry = true;
                }
                // Lógica de Funciones Inmediatas (Unarias)
                else {
                    handleFunction(command);
                }

            } catch (Exception ex) {
                display.setText("Error");
                historyDisplay.setText("");
                newEntry = true;
                operador = "";
                primerOperando = 0.0;
            }
        }
    }

    /**
     * Maneja el cálculo principal (operaciones binarias)
     */
    private void calculate() {
        if (operador.isEmpty() || newEntry) {
            if (!operador.isEmpty()) newEntry = false; 
            return;
        }

        double segundoOperando = Double.parseDouble(display.getText());
        double resultado = 0.0;
        
        // ACTUALIZA HISTORIAL (antes de calcular)
        historyDisplay.setText(historyDisplay.getText() + " " + formatResult(segundoOperando) + " =");

        switch (operador) {
            case "+":
                resultado = primerOperando + segundoOperando;
                break;
            case "-":
                resultado = primerOperando - segundoOperando;
                break;
            case "*":
                resultado = primerOperando * segundoOperando;
                break;
            case "/":
                if (segundoOperando == 0) {
                    display.setText("Error: Div 0");
                    historyDisplay.setText("");
                    newEntry = true;
                    return;
                }
                resultado = primerOperando / segundoOperando;
                break;
            case "pow": // Caso especial para 'pow' (potencia)
                resultado = Math.pow(primerOperando, segundoOperando);
                break;
        }

        display.setText(formatResult(resultado));
        primerOperando = resultado;
        newEntry = true;
    }

    /**
     * Maneja las funciones que se aplican al número en pantalla (Unarias)
     */
    private void handleFunction(String func) {
        double num = Double.parseDouble(display.getText());
        double resultado = num;
        String historyText = ""; // Texto para el historial

        // FÓRMULAS NATIVAS DE java.lang.Math
        switch (func) {
            case "sin":
                resultado = Math.sin(Math.toRadians(num));
                historyText = "sin(" + formatResult(num) + ")";
                break;
            case "cos":
                resultado = Math.cos(Math.toRadians(num));
                historyText = "cos(" + formatResult(num) + ")";
                break;
            case "tan":
                resultado = Math.tan(Math.toRadians(num));
                historyText = "tan(" + formatResult(num) + ")";
                break;
            case "log10": // Logaritmo base 10
                resultado = Math.log10(num);
                historyText = "log(" + formatResult(num) + ")";
                break;
            case "ln": // Logaritmo natural
                resultado = Math.log(num);
                historyText = "ln(" + formatResult(num) + ")";
                break;
            case "√": // Raíz cuadrada
                resultado = Math.sqrt(num);
                historyText = "sqrt(" + formatResult(num) + ")";
                break;
            case "x^2": // Cuadrado
                resultado = num * num;
                historyText = formatResult(num) + "^2";
                break;
            case "^": // Potencia (prepara para el segundo operando)
                primerOperando = num;
                operador = "pow";
                historyDisplay.setText(formatResult(num) + " ^");
                newEntry = true;
                return; // Salimos para no sobrescribir el display
            case "%": // Porcentaje
                if (operador.isEmpty()) {
                    resultado = num / 100.0;
                    historyText = formatResult(num) + "%";
                } else {
                    resultado = primerOperando * (num / 100.0);
                    historyDisplay.setText(historyDisplay.getText() + " " + formatResult(resultado));
                    display.setText(formatResult(resultado));
                    calculate(); // Forzamos el cálculo
                    return;
                }
                break;
            case "±": // Cambiar signo
                resultado = num * -1;
                historyText = "negate(" + formatResult(num) + ")";
                break;
            case "PI":
                resultado = Math.PI;
                historyText = "PI";
                break;
            case "e":
                resultado = Math.E;
                historyText = "e";
                break;
        }
        
        display.setText(formatResult(resultado));
        historyDisplay.setText(historyText); // ACTUALIZA HISTORIAL
        newEntry = true;
    }

    /**
     * Helper para formatear números (quita el .0 innecesario)
     */
    private String formatResult(double res) {
        if (res == (long) res) {
            return String.format("%d", (long) res);
        } else {
            return Double.toString(res);
        }
    }


    /**
     * Este método NO LO USAMOS, pero NetBeans lo necesita.
     * Dejamos el initComponents() generado por NetBeans vacío.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Calculadora.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Calculadora.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Calculadora.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Calculadora.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Calculadora().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}