package tp_formulario;

import javax.swing.JOptionPane;
import java.awt.Dimension;

public class FrmContacto extends javax.swing.JFrame {

    
    public FrmContacto() {
        initComponents();
     // Vaciar textos por defecto
    txtNombre.setText("");
    txtApellido.setText("");
    txtDni.setText("");
    txtPasaporte.setText("");
    txtTel.setText("");
    txtCP.setText("");
    txtDomicilio.setText("");

    // Fijar tamaño de los campos de texto
    Dimension campoNormal = new Dimension(200, 25);
    Dimension campoGrande = new Dimension(300, 25); // para domicilio

    txtNombre.setPreferredSize(campoNormal);
    txtApellido.setPreferredSize(campoNormal);
    txtDni.setPreferredSize(campoNormal);
    txtPasaporte.setPreferredSize(campoNormal);
    txtTel.setPreferredSize(campoNormal);
    txtCP.setPreferredSize(campoNormal);
    txtDomicilio.setPreferredSize(campoGrande);

    // Fijar ancho igual para todos los labels
    Dimension labelSize = new Dimension(110, 20);
    jLabel2.setPreferredSize(labelSize);
    jLabel3.setPreferredSize(labelSize);
    jLabel4.setPreferredSize(labelSize);
    jLabel5.setPreferredSize(labelSize);
    jLabel6.setPreferredSize(labelSize);
    jLabel7.setPreferredSize(labelSize);
    jLabel8.setPreferredSize(labelSize);


    pack(); // reajusta la ventana al nuevo tamaño
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        txtApellido = new javax.swing.JTextField();
        txtDni = new javax.swing.JTextField();
        txtPasaporte = new javax.swing.JTextField();
        txtTel = new javax.swing.JTextField();
        txtCP = new javax.swing.JTextField();
        txtDomicilio = new javax.swing.JTextField();
        btnValidar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnCerrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Carga de Contacto");

        jLabel2.setText("Nombre:");

        jLabel3.setText("Apellido:");

        jLabel4.setText("DNI:");

        jLabel5.setText("Pasaporte:");

        jLabel6.setText("Teléfono:");

        jLabel7.setText("Código Postal:");

        jLabel8.setText("Domicilio: ");

        txtNombre.setText("jTextField1");
        txtNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombreActionPerformed(evt);
            }
        });
        txtNombre.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtNombreKeyTyped(evt);
            }
        });

        txtApellido.setText("jTextField2");
        txtApellido.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtApellidoKeyTyped(evt);
            }
        });

        txtDni.setText("jTextField3");
        txtDni.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtDniKeyTyped(evt);
            }
        });

        txtPasaporte.setText("jTextField4");
        txtPasaporte.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtPasaporteKeyTyped(evt);
            }
        });

        txtTel.setText("jTextField5");
        txtTel.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtTelKeyTyped(evt);
            }
        });

        txtCP.setText("jTextField6");
        txtCP.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCPKeyTyped(evt);
            }
        });

        txtDomicilio.setText("jTextField7");
        txtDomicilio.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtDomicilioKeyTyped(evt);
            }
        });

        btnValidar.setText("Validar");
        btnValidar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnValidarActionPerformed(evt);
            }
        });

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        btnCerrar.setText("Cerrar");
        btnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(10, Short.MAX_VALUE)
                .addComponent(btnValidar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 63, Short.MAX_VALUE)
                .addComponent(btnLimpiar)
                .addGap(55, 55, 55)
                .addComponent(btnCerrar)
                .addGap(55, 55, 55))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(130, 130, 130)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel5))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel6))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel7))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel8))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel4)
                            .addComponent(jLabel3))
                        .addGap(129, 129, 129)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtDni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtApellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtPasaporte, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtCP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtDomicilio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGap(9, 9, 9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtApellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtDni, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtPasaporte, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(txtTel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(txtCP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8)
                    .addComponent(txtDomicilio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLimpiar)
                    .addComponent(btnValidar)
                    .addComponent(btnCerrar))
                .addContainerGap(47, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnValidarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnValidarActionPerformed
        String nombre = txtNombre.getText();
        String apellido = txtApellido.getText();
        String dni = txtDni.getText();
        String pasaporte = txtPasaporte.getText();
        String tel = txtTel.getText();
        String cp = txtCP.getText();
        String domicilio = txtDomicilio.getText();

        //nombrw
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el nombre");
            return;
        }
        if (nombre.length() > 20) {
            JOptionPane.showMessageDialog(this, "Nombre máximo 20 caracteres");
            return;
        }

        // apellido
        if (apellido.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el apellido");
            return;
        }
        if (apellido.length() > 20) {
            JOptionPane.showMessageDialog(this, "Apellido máximo 20 caracteres");
            return;
        }

        // dni/pasaporte 
        if (!dni.isEmpty() && !pasaporte.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete solo DNI o Pasaporte");
            return;
        }
        if (dni.isEmpty() && pasaporte.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe completar DNI o Pasaporte");
            return;
        }

        // dni
        if (!dni.isEmpty()) {
            if (dni.length() != 8) {
                JOptionPane.showMessageDialog(this, "DNI debe tener 8 dígitos");
                return;
            }

            try {
                int numDni = Integer.parseInt(dni);
                if (numDni < 10000000 || numDni > 60000000) {
                    JOptionPane.showMessageDialog(this, "DNI fuera de rango");
                    return;
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "DNI inválido");
                return;
            }
        }

        // pasaporte 
        if (!pasaporte.isEmpty()) {
            if (!pasaporte.matches("[A-Z]{1}[0-9]{8}")) {
                JOptionPane.showMessageDialog(this, "Pasaporte inválido (Ej: N12345678)");
                return;
            }
        }

        // telefono
        if (tel.length() <= 6) {
            JOptionPane.showMessageDialog(this, "Teléfono inválido (mínimo 7 caracteres)");
            return;
        }

        // CP
        if (!cp.matches("[0-9]{4}")) {
            JOptionPane.showMessageDialog(this, "Código Postal inválido (4 números)");
            return;
        }

        // domicilio
        if (domicilio.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el domicilio");
            return;
        }
        if (domicilio.length() > 50) {
            JOptionPane.showMessageDialog(this, "Domicilio máximo 50 caracteres");
            return;
        }

        //todo ok
        JOptionPane.showMessageDialog(this, "Datos correctos ✅");
    }//GEN-LAST:event_btnValidarActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
       System.exit(0);
    }//GEN-LAST:event_btnCerrarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        txtNombre.setText("");
        txtApellido.setText("");
        txtDni.setText("");
        txtPasaporte.setText("");
        txtTel.setText("");
        txtCP.setText("");
        txtDomicilio.setText("");
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void txtNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreActionPerformed

    private void txtNombreKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNombreKeyTyped
        char c = evt.getKeyChar();

            if (!Character.isLetter(c) || txtNombre.getText().length() >= 20) {
                evt.consume();
            }
    }//GEN-LAST:event_txtNombreKeyTyped

    private void txtApellidoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtApellidoKeyTyped
        char c = evt.getKeyChar();

            if (!Character.isLetter(c) || txtApellido.getText().length() >= 20) {
                evt.consume();
            }
    }//GEN-LAST:event_txtApellidoKeyTyped

    private void txtDniKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtDniKeyTyped
        char c = evt.getKeyChar();

            if (!Character.isDigit(c) || txtDni.getText().length() >= 8) {
                evt.consume();
            }
    }//GEN-LAST:event_txtDniKeyTyped

    private void txtPasaporteKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPasaporteKeyTyped
      char c = evt.getKeyChar();
        int length = txtPasaporte.getText().length();

        // primer carcter: letra 
        if (length == 0) {
            if (!Character.isLetter(c)) {
                evt.consume();
            }
        } 
        // siguientes: num
        else if (length > 0 && length < 9) {
            if (!Character.isDigit(c)) {
                evt.consume();
            }
        } 
        // max 9 caracteres 
        else {
            evt.consume();
        }
    }//GEN-LAST:event_txtPasaporteKeyTyped

    private void txtTelKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtTelKeyTyped
     char c = evt.getKeyChar();

        if (!(Character.isDigit(c) || c == '+' || c == '-' || c == '(' || c == ')' || c == ' ')) {
            evt.consume();
        }
    }//GEN-LAST:event_txtTelKeyTyped

    private void txtCPKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCPKeyTyped
        char c = evt.getKeyChar();

            if (!Character.isDigit(c) || txtCP.getText().length() >= 4) {
                evt.consume();
            }
    }//GEN-LAST:event_txtCPKeyTyped

    private void txtDomicilioKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtDomicilioKeyTyped
       if (txtDomicilio.getText().length() >= 50) {
        evt.consume();
    }
    }//GEN-LAST:event_txtDomicilioKeyTyped

    
    
 
    public static void main(String args[]) {
    

     
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmContacto().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnValidar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JTextField txtCP;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtDomicilio;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPasaporte;
    private javax.swing.JTextField txtTel;
    // End of variables declaration//GEN-END:variables
}
