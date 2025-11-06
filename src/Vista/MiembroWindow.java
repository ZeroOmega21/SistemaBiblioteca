/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Vista;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import sistemabiblioteca.MiembroBiblioteca;
import sistemabiblioteca.Persona;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


/**
 *
 * @author ASUS
 */
public class MiembroWindow extends javax.swing.JFrame {
    private MainMenuWindow mainMenuWindow;
    private ArrayList<sistemabiblioteca.MiembroBiblioteca> listaMiembros;
    private int numIDMiembro = 1;

    /**
     * Creates new form MiembroWindow
     */
    public MiembroWindow(MainMenuWindow mainMenuWindow, ArrayList<MiembroBiblioteca> listaGlobalDeMiembros) {
        initComponents();
        this.setLocationRelativeTo(null);
        this.mainMenuWindow = mainMenuWindow;
        this.listaMiembros = listaGlobalDeMiembros;   
        cargarMiembrosEnTablaVE(this.listaMiembros);


    }
    
    //Agregar a la ventana de Miembros
    public void agregarMiembro(){
     String DNI = txtDNIVA.getText().trim();
        String nombre = txtNombreVA.getText().trim();
        Date fechaNacimiento = txtFechaNacimientoVA.getDate();
        Date fechaInscripcion = txtFechaInscripcionVA.getDate();
        Date fechaFinalizacion = txtFechaFinalizacionVA.getDate();

        if (DNI.isEmpty() || nombre.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Faltan campos de texto (DNI, Nombre) por completar.", "Campos Vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (fechaNacimiento == null || fechaInscripcion == null || fechaFinalizacion == null) {
            JOptionPane.showMessageDialog(null, "Faltan campos de fecha (Nacimiento, Inscripción, Finalización) por completar.", "Fechas Vacías", JOptionPane.WARNING_MESSAGE);
            return;
        }

        for (MiembroBiblioteca m : listaMiembros) { // <--- CAMBIO/NUEVO: Validación de DNI duplicado
            if (m.getDNI().equalsIgnoreCase(DNI)) {
                JOptionPane.showMessageDialog(null, "Ya existe un miembro con el DNI '" + DNI + "'.", "DNI Duplicado", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        int numSocio = numIDMiembro;
        
        MiembroBiblioteca nuevoMiembro = new MiembroBiblioteca(
                numSocio,
                fechaInscripcion,
                fechaFinalizacion,
                DNI,
                nombre,
                fechaNacimiento
        );
        listaMiembros.add(nuevoMiembro);
        numIDMiembro++;
        
        cargarMiembrosEnTablaVE(listaMiembros); // <--- CAMBIO: Refresca la tabla completa después de añadir

        JOptionPane.showMessageDialog(null, "Miembro " + nombre + " con DNI " + DNI + " (Socio Nº " + numSocio + ") ha sido agregado.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        limpiarCamposAgregarMiembro();
    }    

    
    //comparar fechas
    private boolean fechasSonIguales(Date fecha1, Date fecha2) {
        if (fecha1 == null || fecha2 == null) {
            return fecha1 == fecha2; // Ambas son null o una es null y la otra no
        }
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        return sdf.format(fecha1).equals(sdf.format(fecha2));
    }
    
    //limpiar casillas al agregar al Miembro:
    private void limpiarCamposAgregarMiembro() {
        txtDNIVA.setText("");
        txtNombreVA.setText("");
        txtFechaNacimientoVA.setDate(null); // Establece la fecha a null para limpiarla
        txtFechaInscripcionVA.setDate(null);
        txtFechaFinalizacionVA.setDate(null);
    }
    
    // Limpiar los campos de texto y fecha en la pestaña de Eliminar
    private void limpiarCamposEliminar() {
        txtEliminarNumeroSocioVE.setText("");
        txtEliminarDNI.setText("");
        txtEliminarNombreVE.setText("");
        txtEliminarFechaNacimientoVE.setDate(null);
        txtEliminarFechaInscripcionVE.setDate(null);
        txtEliminarFechaFinalizacionVE.setDate(null);
    }

    

    private void cargarMiembrosEnTablaVE(ArrayList<MiembroBiblioteca> miembrosAMostrar) {
        DefaultTableModel modelVE = (DefaultTableModel) TablaMiembrosVE.getModel();
        modelVE.setRowCount(0);

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        for (MiembroBiblioteca miembro : miembrosAMostrar) { // <--- CAMBIO: Itera sobre la lista recibida
            String fechaNacimientoStr = (miembro.getFechaNacimiento() != null) ? sdf.format(miembro.getFechaNacimiento()) : "";
            String fechaInscripcionStr = (miembro.getFechaInscripsion() != null) ? sdf.format(miembro.getFechaInscripsion()) : "";
            String fechaFinalizacionStr = (miembro.getFechaFinalizacion() != null) ? sdf.format(miembro.getFechaFinalizacion()) : "";

            modelVE.addRow(new Object[]{
                miembro.getNumSocio(),
                miembro.getDNI(),
                miembro.getNombre(),
                fechaNacimientoStr,
                fechaInscripcionStr,
                fechaFinalizacionStr
            });
        }
    }
    
    
    
    
    @Override // <--- CAMBIO/NUEVO: Sobrescritura para refrescar al hacer visible
    public void setVisible(boolean b) {
        super.setVisible(b);
        if (b) {
            cargarMiembrosEnTablaVE(listaMiembros); // <--- CAMBIO: Recarga la tabla completa
            limpiarCamposEliminar(); // <--- NUEVO: Limpia campos de búsqueda al volver
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        Volver = new javax.swing.JButton();
        VentanasGestionMiembros = new javax.swing.JTabbedPane();
        VentanaAgregarMiembros = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        txtNombreVA = new javax.swing.JTextField();
        btnAgregarMiembro = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtDNIVA = new javax.swing.JTextField();
        txtFechaNacimientoVA = new com.toedter.calendar.JDateChooser();
        jLabel2 = new javax.swing.JLabel();
        txtFechaInscripcionVA = new com.toedter.calendar.JDateChooser();
        txtFechaFinalizacionVA = new com.toedter.calendar.JDateChooser();
        VentanaEliminarMiembros = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        TablaMiembrosVE = new javax.swing.JTable();
        jLabel14 = new javax.swing.JLabel();
        txtEliminarNumeroSocioVE = new javax.swing.JTextField();
        txtEliminarDNI = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        txtEliminarFechaNacimientoVE = new com.toedter.calendar.JDateChooser();
        txtEliminarFechaInscripcionVE = new com.toedter.calendar.JDateChooser();
        txtEliminarFechaFinalizacionVE = new com.toedter.calendar.JDateChooser();
        txtEliminarNombreVE = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        btnEliminarMienbro = new javax.swing.JButton();
        btnBuscarMiembro = new javax.swing.JButton();
        jLabel17 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 204, 51));

        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Logo de Biblioteca.png"))); // NOI18N

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 51, 0));
        jLabel1.setText("Gestion de Miembros");

        Volver.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        Volver.setText("Volver");
        Volver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VolverActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 831, Short.MAX_VALUE)
                .addComponent(Volver)
                .addGap(44, 44, 44)
                .addComponent(jLabel16)
                .addGap(16, 16, 16))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(Volver, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addContainerGap()
                            .addComponent(jLabel16))
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGap(30, 30, 30)
                            .addComponent(jLabel1))))
                .addContainerGap(34, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1520, 120));

        VentanasGestionMiembros.setBackground(new java.awt.Color(204, 153, 0));
        VentanasGestionMiembros.setForeground(new java.awt.Color(255, 255, 255));
        VentanasGestionMiembros.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        VentanasGestionMiembros.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N

        VentanaAgregarMiembros.setBackground(new java.awt.Color(255, 255, 204));

        jLabel4.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel4.setText("Fecha de inscripcion");

        txtNombreVA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombreVAActionPerformed(evt);
            }
        });

        btnAgregarMiembro.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        btnAgregarMiembro.setText("Agregar");
        btnAgregarMiembro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarMiembroActionPerformed(evt);
            }
        });

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Agregar miembro.png"))); // NOI18N

        jLabel5.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel5.setText("DNI");

        jLabel6.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel6.setText("Fecha de finalización");

        jLabel7.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel7.setText("Fecha de nacimiento");

        jLabel8.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel8.setText("Nombre");

        txtDNIVA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDNIVAActionPerformed(evt);
            }
        });

        txtFechaNacimientoVA.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/fondo registro.png"))); // NOI18N

        txtFechaInscripcionVA.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N

        txtFechaFinalizacionVA.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N

        javax.swing.GroupLayout VentanaAgregarMiembrosLayout = new javax.swing.GroupLayout(VentanaAgregarMiembros);
        VentanaAgregarMiembros.setLayout(VentanaAgregarMiembrosLayout);
        VentanaAgregarMiembrosLayout.setHorizontalGroup(
            VentanaAgregarMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(VentanaAgregarMiembrosLayout.createSequentialGroup()
                .addGroup(VentanaAgregarMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, VentanaAgregarMiembrosLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnAgregarMiembro)
                        .addGap(465, 465, 465))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, VentanaAgregarMiembrosLayout.createSequentialGroup()
                        .addContainerGap(272, Short.MAX_VALUE)
                        .addGroup(VentanaAgregarMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(txtFechaNacimientoVA, javax.swing.GroupLayout.PREFERRED_SIZE, 255, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNombreVA, javax.swing.GroupLayout.PREFERRED_SIZE, 255, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8)
                            .addComponent(txtDNIVA, javax.swing.GroupLayout.PREFERRED_SIZE, 255, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5))
                        .addGroup(VentanaAgregarMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, VentanaAgregarMiembrosLayout.createSequentialGroup()
                                .addComponent(jLabel9)
                                .addGap(491, 491, 491))
                            .addGroup(VentanaAgregarMiembrosLayout.createSequentialGroup()
                                .addGap(200, 200, 200)
                                .addGroup(VentanaAgregarMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtFechaFinalizacionVA, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtFechaInscripcionVA, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel4))
                                .addGap(201, 201, 201)))))
                .addComponent(jLabel2))
        );
        VentanaAgregarMiembrosLayout.setVerticalGroup(
            VentanaAgregarMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(VentanaAgregarMiembrosLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(VentanaAgregarMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(VentanaAgregarMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtFechaInscripcionVA, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtDNIVA, javax.swing.GroupLayout.DEFAULT_SIZE, 37, Short.MAX_VALUE))
                .addGroup(VentanaAgregarMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(VentanaAgregarMiembrosLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel8)
                        .addGap(18, 18, 18)
                        .addComponent(txtNombreVA, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(50, 50, 50)
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtFechaNacimientoVA, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnAgregarMiembro, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(VentanaAgregarMiembrosLayout.createSequentialGroup()
                        .addGap(110, 110, 110)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtFechaFinalizacionVA, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        VentanasGestionMiembros.addTab("Agregar Miembro", VentanaAgregarMiembros);

        VentanaEliminarMiembros.setBackground(new java.awt.Color(255, 255, 204));

        TablaMiembrosVE.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
            },
            new String [] {
                "Numero de Socio", "DNI", "Nombre", "Fecha de nacimiento", "Fecha de inscripcion", "Fecha de finalizacion"
            }
        ));
        jScrollPane3.setViewportView(TablaMiembrosVE);

        jLabel14.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel14.setText("Numero de socio");

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel3.setText("DNI");

        jLabel10.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel10.setText("Nombre");

        jLabel11.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel11.setText("Fecha de nacimiento");

        jLabel12.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel12.setText("Fecha de inscripción");

        jLabel13.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jLabel13.setText("Fecha de finalización");

        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Eliminar miembro.png"))); // NOI18N

        btnEliminarMienbro.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnEliminarMienbro.setText("Eliminar");
        btnEliminarMienbro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarMienbroActionPerformed(evt);
            }
        });

        btnBuscarMiembro.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnBuscarMiembro.setText("Buscar");
        btnBuscarMiembro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarMiembroActionPerformed(evt);
            }
        });

        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/BuscarMiembro.png"))); // NOI18N

        javax.swing.GroupLayout VentanaEliminarMiembrosLayout = new javax.swing.GroupLayout(VentanaEliminarMiembros);
        VentanaEliminarMiembros.setLayout(VentanaEliminarMiembrosLayout);
        VentanaEliminarMiembrosLayout.setHorizontalGroup(
            VentanaEliminarMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, VentanaEliminarMiembrosLayout.createSequentialGroup()
                .addGroup(VentanaEliminarMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(VentanaEliminarMiembrosLayout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addGroup(VentanaEliminarMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel12, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtEliminarFechaNacimientoVE, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtEliminarFechaInscripcionVE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtEliminarFechaFinalizacionVE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtEliminarDNI)
                            .addComponent(txtEliminarNombreVE)
                            .addComponent(jLabel14)
                            .addComponent(jLabel10)
                            .addComponent(jLabel3)
                            .addComponent(txtEliminarNumeroSocioVE, javax.swing.GroupLayout.PREFERRED_SIZE, 372, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(56, 56, 56))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, VentanaEliminarMiembrosLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(VentanaEliminarMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, VentanaEliminarMiembrosLayout.createSequentialGroup()
                                .addComponent(btnBuscarMiembro)
                                .addGap(71, 71, 71)
                                .addComponent(btnEliminarMienbro)
                                .addGap(111, 111, 111))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, VentanaEliminarMiembrosLayout.createSequentialGroup()
                                .addComponent(jLabel17)
                                .addGap(97, 97, 97)
                                .addComponent(jLabel15)
                                .addGap(128, 128, 128)))))
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 1046, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );
        VentanaEliminarMiembrosLayout.setVerticalGroup(
            VentanaEliminarMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, VentanaEliminarMiembrosLayout.createSequentialGroup()
                .addContainerGap(17, Short.MAX_VALUE)
                .addGroup(VentanaEliminarMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(VentanaEliminarMiembrosLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jLabel14)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtEliminarNumeroSocioVE, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel3)
                        .addGap(3, 3, 3)
                        .addComponent(txtEliminarDNI, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtEliminarNombreVE, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel11)
                        .addGap(5, 5, 5)
                        .addComponent(txtEliminarFechaNacimientoVE, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel12)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtEliminarFechaInscripcionVE, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel13)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtEliminarFechaFinalizacionVE, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(VentanaEliminarMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(VentanaEliminarMiembrosLayout.createSequentialGroup()
                                .addComponent(jLabel15)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(VentanaEliminarMiembrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(btnEliminarMienbro)
                                    .addComponent(btnBuscarMiembro)))
                            .addComponent(jLabel17)))
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 533, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15))
        );

        VentanasGestionMiembros.addTab("Administración de Miembro", VentanaEliminarMiembros);

        getContentPane().add(VentanasGestionMiembros, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 120, 1520, 600));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtDNIVAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDNIVAActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDNIVAActionPerformed

    private void btnAgregarMiembroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarMiembroActionPerformed
        agregarMiembro();
    }//GEN-LAST:event_btnAgregarMiembroActionPerformed

    private void txtNombreVAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreVAActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreVAActionPerformed

    private void btnEliminarMienbroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarMienbroActionPerformed
        DefaultTableModel modelVE = (DefaultTableModel) TablaMiembrosVE.getModel();
        int[] selectedRows = TablaMiembrosVE.getSelectedRows(); // Obtener las filas seleccionadas

        if (selectedRows.length == 0) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar al menos un miembro de la tabla para eliminar.", "Selección Requerida", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(this,
            "Estás a punto de eliminar " + selectedRows.length + " miembro(s) seleccionado(s).\n" +
            "¿Estás seguro de que quieres continuar?",
            "Confirmar Eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (confirmacion == JOptionPane.YES_OPTION) {
            // Se debe eliminar de atrás hacia adelante para evitar problemas con los índices al remover
            // de la tabla y de la lista subyacente.
            java.util.ArrayList<MiembroBiblioteca> miembrosARemover = new java.util.ArrayList<>();

            for (int i = selectedRows.length - 1; i >= 0; i--) {
                // Obtener el DNI de la fila seleccionada (asumiendo DNI está en la columna 1)
                // Ajusta el índice (1) si la columna del DNI es diferente en tu TablaMiembrosVE
                String dniMiembroEnTabla = (String) modelVE.getValueAt(selectedRows[i], 1); // DNI es String

                // Buscar el miembro correspondiente en listaMiembros usando el DNI
                for (MiembroBiblioteca miembro : listaMiembros) {
                    if (miembro.getDNI().equals(dniMiembroEnTabla)) {
                        miembrosARemover.add(miembro);
                        break; // Miembro encontrado, salir del bucle interno
                    }
                }
                modelVE.removeRow(selectedRows[i]); // Remover de la tabla de la UI
            }

            // Finalmente, remover los miembros de la lista principal
            listaMiembros.removeAll(miembrosARemover);

            JOptionPane.showMessageDialog(this, selectedRows.length + " miembro(s) eliminado(s) exitosamente.", "Eliminación Exitosa", JOptionPane.INFORMATION_MESSAGE);
            
            // Opcional: Limpiar los campos de búsqueda después de eliminar
            limpiarCamposEliminar();
        } else {
            JOptionPane.showMessageDialog(this, "Operación de eliminación cancelada.", "Cancelado", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_btnEliminarMienbroActionPerformed

    private void btnBuscarMiembroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarMiembroActionPerformed
    String numeroSocioStr = txtEliminarNumeroSocioVE.getText().trim();
    String dniBusquedaStr = txtEliminarDNI.getText().trim();
    String nombreBusqueda = txtEliminarNombreVE.getText().trim();
    Date fechaNacimientoBusqueda = txtEliminarFechaNacimientoVE.getDate();
    Date fechaInscripcionBusqueda = txtEliminarFechaInscripcionVE.getDate();
    Date fechaFinalizacionBusqueda = txtEliminarFechaFinalizacionVE.getDate();

    ArrayList<MiembroBiblioteca> miembrosFiltrados = new ArrayList<>();

    if (numeroSocioStr.isEmpty() && dniBusquedaStr.isEmpty() && nombreBusqueda.isEmpty() &&
        fechaNacimientoBusqueda == null && fechaInscripcionBusqueda == null && fechaFinalizacionBusqueda == null) {
        cargarMiembrosEnTablaVE(listaMiembros); 
        JOptionPane.showMessageDialog(this, "Mostrando todos los miembros.", "Búsqueda Vacía", JOptionPane.INFORMATION_MESSAGE); // <--- NUEVO
        return;
    }

    for (MiembroBiblioteca miembro : listaMiembros) {
        boolean coincide = true;

        if (coincide && !numeroSocioStr.isEmpty()) {
            try {
                int numeroSocioBusqueda = Integer.parseInt(numeroSocioStr);
                if (miembro.getNumSocio() != numeroSocioBusqueda) {
                    coincide = false;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "El Número de Socio debe ser un número válido.", "Error de Entrada", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        if (coincide && !dniBusquedaStr.isEmpty()) {
            if (!miembro.getDNI().equalsIgnoreCase(dniBusquedaStr)) { // <--- CAMBIO: equalsIgnoreCase
                coincide = false;
            }
        }

        if (coincide && !nombreBusqueda.isEmpty()) {
            if (!miembro.getNombre().toLowerCase().contains(nombreBusqueda.toLowerCase())) {
                coincide = false;
            }
        }

        if (coincide && fechaNacimientoBusqueda != null) {
            if (!fechasSonIguales(miembro.getFechaNacimiento(), fechaNacimientoBusqueda)) {
                coincide = false;
            }
        }

        if (coincide && fechaInscripcionBusqueda != null) {
            if (!fechasSonIguales(miembro.getFechaInscripsion(), fechaInscripcionBusqueda)) {
                coincide = false;
            }
        }

        if (coincide && fechaFinalizacionBusqueda != null) {
            if (!fechasSonIguales(miembro.getFechaFinalizacion(), fechaFinalizacionBusqueda)) {
                coincide = false;
            }
        }

        if (coincide) {
            miembrosFiltrados.add(miembro); // <--- CAMBIO: Agrega a la lista temporal
        }
    }

    if (miembrosFiltrados.isEmpty()) {
        JOptionPane.showMessageDialog(this, "No se encontraron miembros que coincidan con los criterios de búsqueda.", "Sin Resultados", JOptionPane.INFORMATION_MESSAGE);
    }
    cargarMiembrosEnTablaVE(miembrosFiltrados);

    }//GEN-LAST:event_btnBuscarMiembroActionPerformed

    private void VolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VolverActionPerformed
        setVisible(false);
        mainMenuWindow.setListaGlobalDeMiembros(listaMiembros);
        mainMenuWindow.setVisible(true);
    }//GEN-LAST:event_VolverActionPerformed
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable TablaMiembrosVE;
    private javax.swing.JPanel VentanaAgregarMiembros;
    private javax.swing.JPanel VentanaEliminarMiembros;
    private javax.swing.JTabbedPane VentanasGestionMiembros;
    private javax.swing.JButton Volver;
    private javax.swing.JButton btnAgregarMiembro;
    private javax.swing.JButton btnBuscarMiembro;
    private javax.swing.JButton btnEliminarMienbro;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextField txtDNIVA;
    private javax.swing.JTextField txtEliminarDNI;
    private com.toedter.calendar.JDateChooser txtEliminarFechaFinalizacionVE;
    private com.toedter.calendar.JDateChooser txtEliminarFechaInscripcionVE;
    private com.toedter.calendar.JDateChooser txtEliminarFechaNacimientoVE;
    private javax.swing.JTextField txtEliminarNombreVE;
    private javax.swing.JTextField txtEliminarNumeroSocioVE;
    private com.toedter.calendar.JDateChooser txtFechaFinalizacionVA;
    private com.toedter.calendar.JDateChooser txtFechaInscripcionVA;
    private com.toedter.calendar.JDateChooser txtFechaNacimientoVA;
    private javax.swing.JTextField txtNombreVA;
    // End of variables declaration//GEN-END:variables

}

