/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Vista;
import sistemabiblioteca.Libro;
import java.util.ArrayList;
import sistemabiblioteca.MiembroBiblioteca;
import sistemabiblioteca.Prestamo; 

/**
 *
 * @author ASUS
 */
public class MainMenuWindow extends javax.swing.JFrame {
     private PrestamoWindow prestamoWindow;
     private LibroWindows libroWindows;
     private BusquedaWindow busquedaWindow;
     private MiembroWindow  miembroWindow;
     
     //listas
    private ArrayList<Libro> listaGlobalDeLibros;
    private ArrayList<MiembroBiblioteca> listaGlobalDeMiembros;
    private ArrayList<Prestamo> listaGlobalDePrestamos;
    

    /**
     * Creates new form NewJFrame
     */
    public MainMenuWindow() {
        initComponents();
        this.setLocationRelativeTo(null);
        listaGlobalDeLibros = new ArrayList<>();
        listaGlobalDeMiembros = new ArrayList<>();
        listaGlobalDePrestamos = new ArrayList<>();
        
        // 1. JoJo's Bizarre Adventure - Phantom Blood Vol. 1
        listaGlobalDeLibros.add(new Libro("JJBA001", "JoJo's Bizarre Adventure - Phantom Blood Vol. 1", "Hirohiko Araki", "Manga/Aventura", 5, 0));

        // 2. Naruto Vol. 1
        listaGlobalDeLibros.add(new Libro("NARU001", "Naruto Vol. 1", "Masashi Kishimoto", "Manga/Shonen", 7, 0));

        // 3. Chainsaw Man Vol. 1
        listaGlobalDeLibros.add(new Libro("CSM001", "Chainsaw Man Vol. 1", "Tatsuki Fujimoto", "Manga/Acción", 4, 0));

        // 4. El Principito
        listaGlobalDeLibros.add(new Libro("PRIN001", "El Principito", "Antoine de Saint-Exupéry", "Clásico/Filosofía", 10, 0));

        // 5. Padre Rico, Padre Pobre
        listaGlobalDeLibros.add(new Libro("PRPP001", "Padre Rico, Padre Pobre", "Robert T. Kiyosaki", "Finanzas Personales", 6, 0));

        // 6. Los Pilares de la Tierra
        listaGlobalDeLibros.add(new Libro("PILA001", "Los Pilares de la Tierra", "Ken Follett", "Novela Histórica", 3, 0));

        // 7. Cien Años de Soledad
        listaGlobalDeLibros.add(new Libro("CIEN001", "Cien Años de Soledad", "Gabriel García Márquez", "Realismo Mágico/Novela", 8, 0));

        // 8. El Señor de los Anillos: La Comunidad del Anillo
        listaGlobalDeLibros.add(new Libro("SDA001", "El Señor de los Anillos: La Comunidad del Anillo", "J.R.R. Tolkien", "Fantasía Épica", 5, 0));

        // 9. Sapiens: De animales a dioses
        listaGlobalDeLibros.add(new Libro("SAPI001", "Sapiens: De animales a dioses", "Yuval Noah Harari", "Historia/Divulgación", 4, 0));

        // 10. Tokyo Ghoul Vol. 1
        listaGlobalDeLibros.add(new Libro("TG001", "Tokyo Ghoul Vol. 1", "Sui Ishida", "Manga/Terror", 6, 0));
        
        miembroWindow = new MiembroWindow(this, listaGlobalDeMiembros);
        libroWindows = new LibroWindows(this, listaGlobalDeLibros);
        busquedaWindow = new BusquedaWindow(this, listaGlobalDeLibros);
        prestamoWindow = new PrestamoWindow(this, listaGlobalDeLibros, listaGlobalDeMiembros, listaGlobalDePrestamos);
        
    }

    
    
    public ArrayList<MiembroBiblioteca> getListaGlobalDeMiembros() {
        return listaGlobalDeMiembros;
    }

    public void setListaGlobalDeMiembros(ArrayList<MiembroBiblioteca> listaGlobalDeMiembros) {
        this.listaGlobalDeMiembros = listaGlobalDeMiembros;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        txtGestionLibro = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        btnBusquedaLibro = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 204));

        txtGestionLibro.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        txtGestionLibro.setText("Gestion de libros");
        txtGestionLibro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtGestionLibroActionPerformed(evt);
            }
        });

        jButton2.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jButton2.setText("Gestion de prestamos");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        btnBusquedaLibro.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnBusquedaLibro.setText("Busqueda de libros");
        btnBusquedaLibro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBusquedaLibroActionPerformed(evt);
            }
        });

        jButton5.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jButton5.setText("Gestion de miembros");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        btnSalir.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnSalir.setText("Salir");
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel2.setText("Elija una opción");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(txtGestionLibro, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnBusquedaLibro, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 210, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(161, 161, 161)
                .addComponent(btnSalir)
                .addContainerGap(167, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(115, 115, 115))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addGap(44, 44, 44)
                .addComponent(txtGestionLibro, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnBusquedaLibro, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addComponent(btnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(67, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 80, 400, 420));

        jPanel2.setBackground(new java.awt.Color(255, 204, 51));

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 51, 0));
        jLabel1.setText("Menú");

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Logo de Biblioteca.png"))); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(141, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(63, 63, 63)
                .addComponent(jLabel7)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(jLabel1))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 400, 80));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
       
        prestamoWindow.setVisible(true);
       this.setVisible(false);
    }//GEN-LAST:event_jButton2ActionPerformed

    private void txtGestionLibroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtGestionLibroActionPerformed
        libroWindows.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_txtGestionLibroActionPerformed

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnSalirActionPerformed

    private void btnBusquedaLibroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBusquedaLibroActionPerformed
       busquedaWindow.setVisible(true);
       this.setVisible(false);
    }//GEN-LAST:event_btnBusquedaLibroActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
       miembroWindow.setVisible(true);
       this.setVisible(false);
    }//GEN-LAST:event_jButton5ActionPerformed
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBusquedaLibro;
    private javax.swing.JButton btnSalir;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JButton txtGestionLibro;
    // End of variables declaration//GEN-END:variables
}
