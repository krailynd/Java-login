/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package PROYECTO_X;

// --- INICIO DE IMPORTACIONES ---
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.Timer;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane; // --- IMPORTACIÓN AÑADIDA ---
// --- FIN DE IMPORTACIONES ---


public class Principal extends javax.swing.JFrame {

    // Timer para el reloj
    private Timer clockTimer;

    public Principal() {
        initComponents(); // Carga los componentes de la interfaz
        this.setLocationRelativeTo(null); // Centra la ventana
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Maximiza la ventana
        
        // 1. Iniciar el reloj y la fecha
        startClock();
        
        // 2. Establecer la información del footer
        setFooterInfo();
    }
    
    /**
     * Inicia el Timer para actualizar la hora y fecha cada segundo.
     */
    private void startClock() {
        // Establecer el Locale a Español para nombres de días y meses
        Locale spanishLocale = new Locale("es", "ES");

        // Formato para la hora (ej: 10:35:14)
        SimpleDateFormat timeFormatter = new SimpleDateFormat("HH:mm:ss");
        
        // Formato para la fecha (ej: Sábado 8 de Noviembre del 2025)
        SimpleDateFormat dateFormatter = new SimpleDateFormat("EEEE d 'de' MMMM 'del' yyyy", spanishLocale);

        // Crear el Timer que se dispara cada 1000ms (1 segundo)
        clockTimer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Date now = new Date();
                
                // Actualizar la hora
                lblTime.setText(timeFormatter.format(now));
                
                // Actualizar la fecha y capitalizar la primera letra
                String dateText = dateFormatter.format(now);
                String capitalizedDate = dateText.substring(0, 1).toUpperCase() + dateText.substring(1);
                lblDate.setText(capitalizedDate);
            }
        });
        
        clockTimer.start(); // Iniciar el reloj
    }
    
    /**
     * Obtiene y establece la información del footer (PC, Usuario, Perfil).
     */
    private void setFooterInfo() {
        // 1. Obtener Nombre de PC
        try {
            String pcName = InetAddress.getLocalHost().getHostName();
            lblPCName.setText("Nombre de PC: " + pcName);
        } catch (UnknownHostException e) {
            lblPCName.setText("Nombre de PC: Desconocido");
            e.printStackTrace();
        }
        
        // 2. Obtener Usuario (desde la clase Login)
        lblUser.setText("Usuario: " + Login.xLogeo);
        
        // 3. Obtener Perfil (desde la clase Login)
        lblProfile.setText("Perfil: " + Login.xTipoUser);
    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnCerrar = new javax.swing.JButton();
        btnCalculadora = new javax.swing.JButton(); // --- NUEVO ---
        jPanel1 = new javax.swing.JPanel();
        lblPCName = new javax.swing.JLabel();
        lblUser = new javax.swing.JLabel();
        lblProfile = new javax.swing.JLabel();
        jPanelHeader = new javax.swing.JPanel();
        jPanelDateTime = new javax.swing.JPanel();
        lblTime = new javax.swing.JLabel();
        lblDate = new javax.swing.JLabel();
        jPanelCenter = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnCerrar.setText("CERRAR SESION");
        btnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarActionPerformed(evt);
            }
        });

        // --- NUEVO: Inicialización del botón Calculadora ---
        btnCalculadora.setText("CALCULADORA");
        btnCalculadora.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCalculadoraActionPerformed(evt);
            }
        });
        // --- FIN NUEVO ---

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.setLayout(new java.awt.GridLayout(1, 3));

        lblPCName.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblPCName.setText("Nombre de PC: ...");
        lblPCName.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10));
        jPanel1.add(lblPCName);

        lblUser.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblUser.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblUser.setText("Usuario: ...");
        lblUser.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10));
        jPanel1.add(lblUser);

        lblProfile.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblProfile.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblProfile.setText("Perfil: ...");
        lblProfile.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10));
        jPanel1.add(lblProfile);

        getContentPane().add(jPanel1, java.awt.BorderLayout.SOUTH);

        jPanelHeader.setBackground(new java.awt.Color(255, 255, 255));
        jPanelHeader.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanelHeader.setLayout(new java.awt.BorderLayout());

        jPanelDateTime.setBackground(new java.awt.Color(255, 255, 255));
        jPanelDateTime.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 10, 5));

        lblTime.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTime.setText("00:00:00");
        jPanelDateTime.add(lblTime);

        lblDate.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblDate.setText("Cargando fecha...");
        jPanelDateTime.add(lblDate);

        jPanelHeader.add(jPanelDateTime, java.awt.BorderLayout.EAST);

        // --- MODIFICADO: Contenedor para botones del Header ---
        // Creamos un panel para que los botones estén juntos
        javax.swing.JPanel jPanelHeaderButtons = new javax.swing.JPanel();
        jPanelHeaderButtons.setBackground(new java.awt.Color(255, 255, 255));
        jPanelHeaderButtons.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 5));

        btnCerrar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCerrar.setMargin(new java.awt.Insets(5, 10, 5, 10));
        jPanelHeaderButtons.add(btnCerrar); // Añadimos el botón de cerrar

        btnCalculadora.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCalculadora.setMargin(new java.awt.Insets(5, 10, 5, 10));
        jPanelHeaderButtons.add(btnCalculadora); // Añadimos el botón de calculadora

        // Añadimos el panel de botones al header
        jPanelHeader.add(jPanelHeaderButtons, java.awt.BorderLayout.WEST);
        // --- FIN DE LA MODIFICACIÓN ---

        getContentPane().add(jPanelHeader, java.awt.BorderLayout.NORTH);

        javax.swing.GroupLayout jPanelCenterLayout = new javax.swing.GroupLayout(jPanelCenter);
        jPanelCenter.setLayout(jPanelCenterLayout);
        jPanelCenterLayout.setHorizontalGroup(
            jPanelCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 824, Short.MAX_VALUE)
        );
        jPanelCenterLayout.setVerticalGroup(
            jPanelCenterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 485, Short.MAX_VALUE)
        );

        getContentPane().add(jPanelCenter, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // --- MÉTODO MODIFICADO ---
    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        
        // 1. Mostrar el cuadro de diálogo de confirmación
        int respuesta = JOptionPane.showConfirmDialog(
            this, // Componente padre (esta ventana)
            "¿Está seguro de que desea cerrar sesión?", // Mensaje
            "Confirmar Cierre de Sesión", // Título de la ventana
            JOptionPane.YES_NO_OPTION, // Tipo de botones (Sí / No)
            JOptionPane.QUESTION_MESSAGE // Icono de pregunta
        );
        
        // 2. Comprobar la respuesta del usuario
        if (respuesta == JOptionPane.YES_OPTION) {
            // Si el usuario hizo clic en "Sí"
            
            // Detener el timer del reloj para que no consuma recursos
            if (clockTimer != null && clockTimer.isRunning()) {
                clockTimer.stop();
            }
            this.dispose(); // Cierra esta ventana (Principal)
            new Login().setVisible(true); // Abre la ventana de Login
        }
        // Si el usuario hizo clic en "No", no se hace nada.
    }//GEN-LAST:event_btnCerrarActionPerformed
    // --- FIN DE LA MODIFICACIÓN ---

    // --- NUEVO: Evento para el botón de la calculadora ---
    private void btnCalculadoraActionPerformed(java.awt.event.ActionEvent evt) {                                               
        // Crea una nueva instancia de la calculadora
        Calculadora calc = new Calculadora();
        // La hace visible
        calc.setVisible(true);
    }
    // --- FIN NUEVO ---
    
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
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Principal().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCalculadora; // --- NUEVO ---
    private javax.swing.JButton btnCerrar;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanelCenter;
    private javax.swing.JPanel jPanelDateTime;
    private javax.swing.JPanel jPanelHeader;
    private javax.swing.JLabel lblDate;
    private javax.swing.JLabel lblPCName;
    private javax.swing.JLabel lblProfile;
    private javax.swing.JLabel lblTime;
    private javax.swing.JLabel lblUser;
    // End of variables declaration//GEN-END:variables
}