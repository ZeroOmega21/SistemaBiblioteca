/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Vista;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date; 
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import sistemabiblioteca.Libro;
import sistemabiblioteca.MiembroBiblioteca;
import sistemabiblioteca.Persona;
import sistemabiblioteca.Prestamo;
/**>
 *
 * @author ASUS
 */
public class PrestamoWindow extends javax.swing.JFrame {
    private MainMenuWindow mainMenuWindow;
    private ArrayList<Libro> listaLibros; // La lista global de libros
    private ArrayList<MiembroBiblioteca> listaMiembros; // La lista global de miembros
    private ArrayList<Prestamo> listaPrestamos; // La lista de préstamos activos

    private int nextPrestamoID = 1;
    /**
     * Creates new form PrestamoWindow
     */
    public PrestamoWindow(MainMenuWindow mainMenuWindow, ArrayList<Libro> listaLibrosGlobal, ArrayList<MiembroBiblioteca> listaGlobalDeMiembros,
        ArrayList<Prestamo> listaPrestamosGlobal){
        this.mainMenuWindow = mainMenuWindow;
        this.listaLibros = listaLibrosGlobal;
        this.listaMiembros = listaGlobalDeMiembros;
        this.listaPrestamos = listaPrestamosGlobal;
        initComponents();
        this.setLocationRelativeTo(null);
        
        inicializarListenersTablas();
    }
    
    private void inicializarListenersTablas() {
        TablaMiembrosPrestamo.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = TablaMiembrosPrestamo.getSelectedRow();
                if (selectedRow != -1) {
                    DefaultTableModel model = (DefaultTableModel) TablaMiembrosPrestamo.getModel();
                    txtDNIPrestamo.setText(model.getValueAt(selectedRow, 1).toString()); 
                    txtNombrePrestamo.setText(model.getValueAt(selectedRow, 2).toString()); 
                }
            }
        });

        TablaLibrosPrestamo.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = TablaLibrosPrestamo.getSelectedRow();
                if (selectedRow != -1) {
                    DefaultTableModel model = (DefaultTableModel) TablaLibrosPrestamo.getModel();
                    txtCodigoLibro.setText(model.getValueAt(selectedRow, 0).toString()); 
                    txtTituloLibro.setText(model.getValueAt(selectedRow, 1).toString()); 
                }
            }
        });
    }
        private void cargarMiembrosEnTablaPrestamo() {
        DefaultTableModel model = (DefaultTableModel) TablaMiembrosPrestamo.getModel();
        model.setRowCount(0); // Limpiar tabla
        for (MiembroBiblioteca miembro : listaMiembros) {
            Object[] fila = {
                miembro.getNumSocio(),
                miembro.getDNI(),
                miembro.getNombre()
            };
            model.addRow(fila);
        }
    }
    
        private void cargarLibrosEnTablaPrestamo() {
        DefaultTableModel model = (DefaultTableModel) TablaLibrosPrestamo.getModel();
        model.setRowCount(0); // Limpiar tabla

        for (Libro libro : listaLibros) {
            Object[] fila = {
                libro.getCodigo(),
                libro.getTitulo(),
                libro.getAutor(),
                libro.getEjemplares_disponibles() // Mostrar disponibles para que el usuario sepa
            };
            model.addRow(fila);
        }
    }
    private void cargarPrestamosEnTablaPrestamos() {
        DefaultTableModel model = (DefaultTableModel) TablaPrestamos.getModel();
        model.setRowCount(0); // Limpiar tabla

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        for (Prestamo prestamo : listaPrestamos) {
            Object[] fila = {
                prestamo.getId_prestamo(),
                prestamo.getDNI(),
                prestamo.getCodigo(),
                sdf.format(prestamo.getFechaPrestamo()),
                sdf.format(prestamo.getFechaTermino())
            };
            model.addRow(fila);
        }
    }
    
    private boolean fechasSonIguales(Date fecha1, Date fecha2) {
    if (fecha1 == null || fecha2 == null) {
        return fecha1 == fecha2;
    }
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    return sdf.format(fecha1).equals(sdf.format(fecha2));
}
    private void cargarPrestamosEnTablaPrestamos(ArrayList<Prestamo> prestamosAMostrar) {
    DefaultTableModel model = (DefaultTableModel) TablaPrestamos.getModel();
    model.setRowCount(0); // Limpia la tabla

    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    for (Prestamo prestamo : prestamosAMostrar) {
        Object[] fila = {
            prestamo.getId_prestamo(),
            prestamo.getDNI(),
            prestamo.getCodigo(),
            sdf.format(prestamo.getFechaPrestamo()),
            sdf.format(prestamo.getFechaTermino())
        };
        model.addRow(fila);
    }
    }
    private void limpiarCamposBusquedaDevolucion() {
        txtIdPrestamo.setText("");
        CodigoLibroBusqueda.setText("");
        txtDNIMiebroBusqueda.setText("");
        txtFechaPrestamo.setDate(null);
        txtFechaFinaliacionPrestamo.setDate(null);
    }
    
    @Override // <--- NUEVO: Sobrescritura para refrescar tablas al hacer visible la ventana
    public void setVisible(boolean b) {
        super.setVisible(b);
        if (b) { // Si la ventana se está haciendo visible
            cargarMiembrosEnTablaPrestamo();
            cargarLibrosEnTablaPrestamo();
            cargarPrestamosEnTablaPrestamos();
        }
    }
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        Volver = new javax.swing.JButton();
        VentanaHacerPrestamo = new javax.swing.JTabbedPane();
        VentanaHacerPrestamos = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtDNIPrestamo = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtNombrePrestamo = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        TablaLibrosPrestamo = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        TablaMiembrosPrestamo = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtCodigoLibro = new javax.swing.JTextField();
        txtTituloLibro = new javax.swing.JTextField();
        txtTerminoPrestamo = new com.toedter.calendar.JCalendar();
        jLabel6 = new javax.swing.JLabel();
        btnGenerar = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        VentanaBuscarPrestamo = new javax.swing.JPanel();
        btnDevolucion = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        TablaPrestamos = new javax.swing.JTable();
        jLabel9 = new javax.swing.JLabel();
        txtIdPrestamo = new javax.swing.JTextField();
        btnBuscarPrestamos = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        CodigoLibroBusqueda = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtDNIMiebroBusqueda = new javax.swing.JTextField();
        txtFechaPrestamo = new com.toedter.calendar.JDateChooser();
        txtFechaFinaliacionPrestamo = new com.toedter.calendar.JDateChooser();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 204, 51));

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 51, 0));
        jLabel1.setText("Gestion de prestamo");

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Logo de Biblioteca.png"))); // NOI18N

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
                .addGap(44, 44, 44)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 559, Short.MAX_VALUE)
                .addComponent(Volver)
                .addGap(70, 70, 70)
                .addComponent(jLabel7)
                .addGap(15, 15, 15))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel7)
                .addGap(42, 42, 42))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(jLabel1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(Volver, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1280, 120));

        VentanaHacerPrestamo.setBackground(new java.awt.Color(204, 153, 0));
        VentanaHacerPrestamo.setForeground(new java.awt.Color(255, 255, 255));
        VentanaHacerPrestamo.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N

        jPanel3.setBackground(new java.awt.Color(255, 255, 204));

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel2.setText("DNI");

        txtDNIPrestamo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDNIPrestamoActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel3.setText("Nombre");

        TablaLibrosPrestamo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
            },
            new String [] {
                "Codigo", "Titulo", "Autor", "Ejemplares disponibles"
            }
        ));
        jScrollPane1.setViewportView(TablaLibrosPrestamo);

        TablaMiembrosPrestamo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
            },
            new String [] {
                "Numero de Socio", "DNI", "Nombre"
            }
        ));
        jScrollPane2.setViewportView(TablaMiembrosPrestamo);

        jLabel4.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel4.setText("Codigo");

        jLabel5.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel5.setText("Titulo");

        jLabel6.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel6.setText("Finalizacion Prestamo");

        btnGenerar.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        btnGenerar.setText("Generar");
        btnGenerar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarActionPerformed(evt);
            }
        });

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/prestamo 64x64.png"))); // NOI18N

        jLabel19.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel19.setText("Elija al miembro");

        jLabel20.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel20.setText("Elija el libro");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(150, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtDNIPrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtCodigoLibro, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addGap(47, 47, 47)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtTituloLibro, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNombrePrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3)
                            .addComponent(jLabel5)))
                    .addComponent(jLabel2)
                    .addComponent(jLabel6)
                    .addComponent(txtTerminoPrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(148, 148, 148)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel20)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 543, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel19)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 543, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addComponent(btnGenerar))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(81, 81, 81)
                        .addComponent(jLabel8)))
                .addGap(49, 49, 49))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel19))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtDNIPrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtNombrePrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(45, 45, 45)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5))
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtCodigoLibro, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTituloLibro, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtTerminoPrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(32, 32, 32))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(jLabel20)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(36, 36, 36)
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnGenerar, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        javax.swing.GroupLayout VentanaHacerPrestamosLayout = new javax.swing.GroupLayout(VentanaHacerPrestamos);
        VentanaHacerPrestamos.setLayout(VentanaHacerPrestamosLayout);
        VentanaHacerPrestamosLayout.setHorizontalGroup(
            VentanaHacerPrestamosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        VentanaHacerPrestamosLayout.setVerticalGroup(
            VentanaHacerPrestamosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        VentanaHacerPrestamo.addTab("Hacer Prestamo", VentanaHacerPrestamos);

        VentanaBuscarPrestamo.setBackground(new java.awt.Color(255, 255, 204));

        btnDevolucion.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        btnDevolucion.setText("Devolución");
        btnDevolucion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDevolucionActionPerformed(evt);
            }
        });

        TablaPrestamos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
            },
            new String [] {
                "Id Prestamo","DNI Miembro", "Codigo del Libro",  "Fecha del Prestamo", "Fecha de Finalizacion"
            }
        ));
        jScrollPane3.setViewportView(TablaPrestamos);

        jLabel9.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel9.setText("Id Prestamo");

        txtIdPrestamo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdPrestamoActionPerformed(evt);
            }
        });

        btnBuscarPrestamos.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        btnBuscarPrestamos.setText("Buscar");
        btnBuscarPrestamos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarPrestamosActionPerformed(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel10.setText("Codigo del Libro");

        CodigoLibroBusqueda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CodigoLibroBusquedaActionPerformed(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel11.setText("DNI Miembro");

        txtDNIMiebroBusqueda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDNIMiebroBusquedaActionPerformed(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel12.setText("Fecha del Prestamo");

        jLabel13.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel13.setText("Fecha de Finalización");

        javax.swing.GroupLayout VentanaBuscarPrestamoLayout = new javax.swing.GroupLayout(VentanaBuscarPrestamo);
        VentanaBuscarPrestamo.setLayout(VentanaBuscarPrestamoLayout);
        VentanaBuscarPrestamoLayout.setHorizontalGroup(
            VentanaBuscarPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(VentanaBuscarPrestamoLayout.createSequentialGroup()
                .addGroup(VentanaBuscarPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(VentanaBuscarPrestamoLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(VentanaBuscarPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel9)
                            .addComponent(txtIdPrestamo)
                            .addComponent(jLabel10)
                            .addComponent(CodigoLibroBusqueda)
                            .addComponent(jLabel11)
                            .addComponent(txtDNIMiebroBusqueda)
                            .addComponent(jLabel12)
                            .addComponent(jLabel13)
                            .addComponent(txtFechaFinaliacionPrestamo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtFechaPrestamo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(VentanaBuscarPrestamoLayout.createSequentialGroup()
                        .addGap(77, 77, 77)
                        .addComponent(btnBuscarPrestamos))
                    .addGroup(VentanaBuscarPrestamoLayout.createSequentialGroup()
                        .addGap(59, 59, 59)
                        .addComponent(btnDevolucion)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 968, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21))
        );
        VentanaBuscarPrestamoLayout.setVerticalGroup(
            VentanaBuscarPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(VentanaBuscarPrestamoLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(VentanaBuscarPrestamoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 529, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(VentanaBuscarPrestamoLayout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtIdPrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(CodigoLibroBusqueda, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtDNIMiebroBusqueda, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(17, 17, 17)
                        .addComponent(jLabel12)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtFechaPrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel13)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtFechaFinaliacionPrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(btnBuscarPrestamos)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnDevolucion)))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        VentanaHacerPrestamo.addTab("Administración de Prestamos", VentanaBuscarPrestamo);

        getContentPane().add(VentanaHacerPrestamo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 120, 1280, 600));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void VolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VolverActionPerformed
        setVisible(false);
        mainMenuWindow.setVisible(true);
    }//GEN-LAST:event_VolverActionPerformed

    private void txtDNIMiebroBusquedaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDNIMiebroBusquedaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDNIMiebroBusquedaActionPerformed

    private void CodigoLibroBusquedaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CodigoLibroBusquedaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CodigoLibroBusquedaActionPerformed

    private void btnBuscarPrestamosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarPrestamosActionPerformed
String idPrestamoStr = txtIdPrestamo.getText().trim();
        String codigoLibroBusqueda = CodigoLibroBusqueda.getText().trim();
        String dniMiembroBusqueda = txtDNIMiebroBusqueda.getText().trim(); // Cuidado con el typo 'Miebro'
        Date fechaPrestamoBusqueda = txtFechaPrestamo.getDate();
        Date fechaFinalizacionBusqueda = txtFechaFinaliacionPrestamo.getDate(); // Cuidado con el typo 'Finaliacion'

        // Si todos los campos de búsqueda están vacíos, mostrar todos los préstamos
        if (idPrestamoStr.isEmpty() && codigoLibroBusqueda.isEmpty() && dniMiembroBusqueda.isEmpty() &&
            fechaPrestamoBusqueda == null && fechaFinalizacionBusqueda == null) {
            cargarPrestamosEnTablaPrestamos(); // Carga la lista completa
            JOptionPane.showMessageDialog(this, "Mostrando todos los préstamos.", "Búsqueda Vacía", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        ArrayList<Prestamo> prestamosFiltrados = new ArrayList<>();

        for (Prestamo prestamo : listaPrestamos) {
            boolean coincide = true;

            // Búsqueda por ID de Préstamo
            if (coincide && !idPrestamoStr.isEmpty()) {
                try {
                    int idBusqueda = Integer.parseInt(idPrestamoStr);
                    if (prestamo.getId_prestamo() != idBusqueda) {
                        coincide = false;
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "El ID de Préstamo debe ser un número válido.", "Error de Entrada", JOptionPane.WARNING_MESSAGE);
                    return; // Detiene la búsqueda si el formato es inválido
                }
                        }

            if (coincide) {
                prestamosFiltrados.add(prestamo);
            }
        }

        if (prestamosFiltrados.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No se encontraron préstamos que coincidan con los criterios de búsqueda.", "Sin Resultados", JOptionPane.INFORMATION_MESSAGE);
        }
        cargarPrestamosEnTablaPrestamos(prestamosFiltrados);
    }//GEN-LAST:event_btnBuscarPrestamosActionPerformed

    private void txtIdPrestamoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdPrestamoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdPrestamoActionPerformed

    private void btnDevolucionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDevolucionActionPerformed
    int selectedRow = TablaPrestamos.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Por favor, selecciona un préstamo de la tabla para devolver.", "Error de Devolución", JOptionPane.WARNING_MESSAGE);
        return;
    }

    DefaultTableModel model = (DefaultTableModel) TablaPrestamos.getModel();

    int idPrestamoADevolver = (int) model.getValueAt(selectedRow, 0);

    Prestamo prestamoEncontrado = null;
    for (Prestamo p : listaPrestamos) {
        if (p.getId_prestamo() == idPrestamoADevolver) {
            prestamoEncontrado = p;
            break;
        }
    }

    if (prestamoEncontrado == null) {
        JOptionPane.showMessageDialog(this, "Error: No se encontró el préstamo seleccionado en la lista interna.", "Error Interno", JOptionPane.ERROR_MESSAGE);
        return;
    }

    Libro libroAsociado = null;
    for (Libro l : listaLibros) {
        if (l.getCodigo().equals(prestamoEncontrado.getCodigo())) {
            libroAsociado = l;
            break;
        }
    }

    if (libroAsociado == null) {
        JOptionPane.showMessageDialog(this, "Error: No se encontró el libro asociado al préstamo. Datos inconsistentes.", "Error Interno", JOptionPane.ERROR_MESSAGE);
        return;
    }

    libroAsociado.setEjemplares_disponibles(libroAsociado.getEjemplares_disponibles() + 1);
    libroAsociado.setPrestados(libroAsociado.getPrestados() - 1);

    listaPrestamos.remove(prestamoEncontrado);

    JOptionPane.showMessageDialog(this, "¡Libro devuelto exitosamente!", "Devolución Exitosa", JOptionPane.INFORMATION_MESSAGE);

    cargarPrestamosEnTablaPrestamos();
    cargarLibrosEnTablaPrestamo();
    }//GEN-LAST:event_btnDevolucionActionPerformed

    private void btnGenerarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarActionPerformed
        String dniMiembro = txtDNIPrestamo.getText().trim();
        String codigoLibro = txtCodigoLibro.getText().trim();
        Date fechaTermino = txtTerminoPrestamo.getDate();

        if (dniMiembro.isEmpty() || codigoLibro.isEmpty() || fechaTermino == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un miembro, un libro y una fecha de término para el préstamo.", "Campos Faltantes", JOptionPane.WARNING_MESSAGE);
            return;
        }

        MiembroBiblioteca miembroSeleccionado = null;
        for (MiembroBiblioteca m : listaMiembros) {
            if (m.getDNI().equalsIgnoreCase(dniMiembro)) {
                miembroSeleccionado = m;
                break;
            }
        }
        if (miembroSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Miembro no encontrado. Por favor, seleccione un miembro válido.", "Error de Miembro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Libro libroSeleccionado = null;
        for (Libro l : listaLibros) {
            if (l.getCodigo().equalsIgnoreCase(codigoLibro)) {
                libroSeleccionado = l;
                break;
            }
        }
        if (libroSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Libro no encontrado. Por favor, seleccione un libro válido.", "Error de Libro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (libroSeleccionado.getEjemplares_disponibles() <= 0) {
            JOptionPane.showMessageDialog(this, "El libro '" + libroSeleccionado.getTitulo() + "' no tiene ejemplares disponibles para préstamo.", "Libro No Disponible", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Date fechaActual = new Date();
        if (fechaTermino.before(fechaActual)) {
            JOptionPane.showMessageDialog(this, "La fecha de término del préstamo no puede ser anterior a la fecha actual.", "Fecha Inválida", JOptionPane.WARNING_MESSAGE);
            return;
        }

        libroSeleccionado.setEjemplares_disponibles(libroSeleccionado.getEjemplares_disponibles() - 1);
        libroSeleccionado.setPrestados(libroSeleccionado.getPrestados() + 1);

        Prestamo nuevoPrestamo = new Prestamo(
            nextPrestamoID,
            miembroSeleccionado,
            libroSeleccionado,
            fechaActual,
            fechaTermino
        );
        listaPrestamos.add(nuevoPrestamo);

        nextPrestamoID++;

        JOptionPane.showMessageDialog(this, "Préstamo generado exitosamente.\n" +
            "Miembro: " + miembroSeleccionado.getNombre() + " (DNI: " + miembroSeleccionado.getDNI() + ")\n" +
            "Libro: " + libroSeleccionado.getTitulo() + " (Código: " + libroSeleccionado.getCodigo() + ")",
            "Préstamo Realizado", JOptionPane.INFORMATION_MESSAGE);

        cargarLibrosEnTablaPrestamo();
        cargarPrestamosEnTablaPrestamos();

        limpiarCamposBusquedaDevolucion();
    }//GEN-LAST:event_btnGenerarActionPerformed

    private void txtDNIPrestamoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDNIPrestamoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDNIPrestamoActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField CodigoLibroBusqueda;
    private javax.swing.JTable TablaLibrosPrestamo;
    private javax.swing.JTable TablaMiembrosPrestamo;
    private javax.swing.JTable TablaPrestamos;
    private javax.swing.JPanel VentanaBuscarPrestamo;
    private javax.swing.JTabbedPane VentanaHacerPrestamo;
    private javax.swing.JPanel VentanaHacerPrestamos;
    private javax.swing.JButton Volver;
    private javax.swing.JButton btnBuscarPrestamos;
    private javax.swing.JButton btnDevolucion;
    private javax.swing.JButton btnGenerar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextField txtCodigoLibro;
    private javax.swing.JTextField txtDNIMiebroBusqueda;
    private javax.swing.JTextField txtDNIPrestamo;
    private com.toedter.calendar.JDateChooser txtFechaFinaliacionPrestamo;
    private com.toedter.calendar.JDateChooser txtFechaPrestamo;
    private javax.swing.JTextField txtIdPrestamo;
    private javax.swing.JTextField txtNombrePrestamo;
    private com.toedter.calendar.JCalendar txtTerminoPrestamo;
    private javax.swing.JTextField txtTituloLibro;
    // End of variables declaration//GEN-END:variables
}
