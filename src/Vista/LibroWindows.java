/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Vista;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import sistemabiblioteca.Libro;
/**
 *
 * @author ASUS
 */

public class LibroWindows extends javax.swing.JFrame {
    private ArrayList<sistemabiblioteca.Libro> listaLibro;
    private ArrayList<Libro> librosEncontrados;
    private MainMenuWindow mainMenuWindow;
    private BusquedaWindow busquedaWindow;
    
    public LibroWindows(MainMenuWindow mainMenuWindow, ArrayList<Libro> listaLibroGlobal) {
        this.mainMenuWindow = mainMenuWindow;
        initComponents();
        this.setLocationRelativeTo(null);
        listaLibro = new java.util.ArrayList<>();
        this.listaLibro = listaLibroGlobal;
        librosEncontrados = new ArrayList<>();
        ((DefaultTableModel) TablaEliminar.getModel()).setRowCount(0);
        
   }

    public void añadirLibro(){
        String codigo = txtCodigoVA.getText().trim();
        String titulo = txtTituloVA.getText().trim();
        String categoria = txtCategoriaVA.getText().trim();
        String autor = txtAutorVA.getText().trim();
        int ejemplaresDisponibles = (Integer) txtStockVA.getValue();

        if (codigo.isEmpty() || titulo.isEmpty() || autor.isEmpty() || categoria.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Faltan campos de texto (Código, Título, Autor, Categoría) por completar.", "Campos Vacíos", JOptionPane.WARNING_MESSAGE);
            return; // Sale del método si hay campos vacíos
        }
        // Si el stock es un valor no negativo
        if (ejemplaresDisponibles < 0) {
            JOptionPane.showMessageDialog(null, "El stock no puede ser un número negativo.", "Stock Inválido", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // El Código no exista en la lista
        for (Libro libro : listaLibro) {
            if (libro.getCodigo().equalsIgnoreCase(codigo)) { 
                JOptionPane.showMessageDialog(null, "Ya existe un libro con el código '" + codigo + "'. Por favor, use un código diferente.", "Código Duplicado", JOptionPane.ERROR_MESSAGE);
                return; 
            }
        }
        Libro nuevoLibro = new Libro(codigo, titulo, autor, categoria, ejemplaresDisponibles, 0);
        listaLibro.add(nuevoLibro);

       //Mensaje de éxito
        JOptionPane.showMessageDialog(null, "Libro '" + titulo + "' del autor " + autor + " (Código: " + codigo + ") ha sido agregado exitosamente con " + ejemplaresDisponibles + " ejemplares disponibles.", "Libro Agregado", JOptionPane.INFORMATION_MESSAGE);
        limpiarCamposAgregarLibro();
        agregarLibrosEnTabla();
    }
    
    private void agregarLibrosEnTabla() {
       DefaultTableModel modelVE = (DefaultTableModel) TablaEliminar.getModel();
       modelVE.setRowCount(0);
       for (Libro libro : listaLibro) {
            Object[] fila = {
                libro.getCodigo(),
                libro.getTitulo(),
                libro.getAutor(),
                libro.getCategoria(),
                libro.getEjemplares_disponibles(),
                libro.getPrestados()
            };
            modelVE.addRow(fila);
        }
    }
    
    
    private void filtroLibro(ArrayList<Libro> libros) {
       DefaultTableModel modelVE = (DefaultTableModel) TablaEliminar.getModel();
       modelVE.setRowCount(0);
       for (Libro libro : libros) {
            Object[] fila = {
                libro.getCodigo(),
                libro.getTitulo(),
                libro.getAutor(),
                libro.getCategoria(),
                libro.getEjemplares_disponibles(),
                libro.getPrestados()
            };
            modelVE.addRow(fila);
        }
    }
    // Limpiar los campos de la pestaña Agregar
    private void limpiarCamposAgregarLibro() {
        txtCodigoVA.setText("");
        txtTituloVA.setText("");
        txtAutorVA.setText("");
        txtCategoriaVA.setText("");
        txtStockVA.setValue(0);
    }

     public void refrescarTablaBusqueda() {
        DefaultTableModel model = (DefaultTableModel) TablaEliminar.getModel();
        model.setRowCount(0); // Limpia la tabla

        for (Libro libro : listaLibro) {
            Object[] fila = {
                libro.getCodigo(),
                libro.getTitulo(),
                libro.getAutor(),
                libro.getCategoria(),
                libro.getEjemplares_disponibles(),
                libro.getPrestados()
            };
            model.addRow(fila);
        }
    }
    @Override
     public void setVisible(boolean b) {
        super.setVisible(b);
        if (b) { // Si la ventana se está haciendo visible
            refrescarTablaBusqueda(); // Refrescar la tabla
        }
    }    

    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        Volver = new javax.swing.JButton();
        VentanasGestionDeLibros = new javax.swing.JTabbedPane();
        VentanaAgregarLibro = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtTituloVA = new javax.swing.JTextField();
        txtCodigoVA = new javax.swing.JTextField();
        txtStockVA = new javax.swing.JSpinner();
        btnAgregarLibro = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        txtAutorVA = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        txtCategoriaVA = new javax.swing.JTextField();
        VentanaEliminarLibro = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        txtAutorVE = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        txtTituloVE = new javax.swing.JTextField();
        jLabel20 = new javax.swing.JLabel();
        txtCodigoVE = new javax.swing.JTextField();
        btnEliminarLibro = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        TablaEliminar = new javax.swing.JTable();
        txtCategoriaVE = new javax.swing.JTextField();
        btnEncontrar = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 204, 51));

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 51, 0));
        jLabel1.setText("Gestion de libros");

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Logo de Biblioteca.png"))); // NOI18N

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Gestionar.png"))); // NOI18N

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
                .addContainerGap()
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 631, Short.MAX_VALUE)
                .addComponent(Volver, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39)
                .addComponent(jLabel7)
                .addGap(25, 25, 25))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 16, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(8, 8, 8)
                                .addComponent(jLabel1))
                            .addComponent(Volver, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(26, 26, 26))))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1280, 120));

        VentanasGestionDeLibros.setBackground(new java.awt.Color(204, 153, 0));
        VentanasGestionDeLibros.setForeground(new java.awt.Color(255, 255, 255));
        VentanasGestionDeLibros.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        VentanasGestionDeLibros.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N

        VentanaAgregarLibro.setBackground(new java.awt.Color(255, 255, 204));

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel3.setText("Categoría");

        jLabel4.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel4.setText("Autor");

        jLabel5.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel5.setText("Stock");

        txtTituloVA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTituloVAActionPerformed(evt);
            }
        });

        txtCodigoVA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCodigoVAActionPerformed(evt);
            }
        });

        btnAgregarLibro.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        btnAgregarLibro.setText("Agregar");
        btnAgregarLibro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarLibroActionPerformed(evt);
            }
        });

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Libros de fondo.jpeg"))); // NOI18N

        jLabel21.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel21.setText("Código");

        jLabel22.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel22.setText("Titulo");

        txtAutorVA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtAutorVAActionPerformed(evt);
            }
        });

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Agregar.png"))); // NOI18N

        txtCategoriaVA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCategoriaVAActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout VentanaAgregarLibroLayout = new javax.swing.GroupLayout(VentanaAgregarLibro);
        VentanaAgregarLibro.setLayout(VentanaAgregarLibroLayout);
        VentanaAgregarLibroLayout.setHorizontalGroup(
            VentanaAgregarLibroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(VentanaAgregarLibroLayout.createSequentialGroup()
                .addGroup(VentanaAgregarLibroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(VentanaAgregarLibroLayout.createSequentialGroup()
                        .addGap(76, 76, 76)
                        .addGroup(VentanaAgregarLibroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(VentanaAgregarLibroLayout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(VentanaAgregarLibroLayout.createSequentialGroup()
                                .addGroup(VentanaAgregarLibroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtCodigoVA, javax.swing.GroupLayout.PREFERRED_SIZE, 336, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel21)
                                    .addComponent(jLabel22)
                                    .addComponent(txtTituloVA, javax.swing.GroupLayout.DEFAULT_SIZE, 337, Short.MAX_VALUE)
                                    .addComponent(txtAutorVA))
                                .addGap(66, 66, 66)
                                .addGroup(VentanaAgregarLibroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, VentanaAgregarLibroLayout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(txtStockVA, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(415, 415, 415))
                                    .addGroup(VentanaAgregarLibroLayout.createSequentialGroup()
                                        .addGroup(VentanaAgregarLibroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel5)
                                            .addComponent(jLabel3)
                                            .addComponent(txtCategoriaVA, javax.swing.GroupLayout.PREFERRED_SIZE, 336, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))))
                    .addGroup(VentanaAgregarLibroLayout.createSequentialGroup()
                        .addGroup(VentanaAgregarLibroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(VentanaAgregarLibroLayout.createSequentialGroup()
                                .addGap(398, 398, 398)
                                .addComponent(btnAgregarLibro))
                            .addGroup(VentanaAgregarLibroLayout.createSequentialGroup()
                                .addGap(424, 424, 424)
                                .addComponent(jLabel10)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(jLabel8))
        );
        VentanaAgregarLibroLayout.setVerticalGroup(
            VentanaAgregarLibroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(VentanaAgregarLibroLayout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addGroup(VentanaAgregarLibroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel21))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(VentanaAgregarLibroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCodigoVA, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCategoriaVA, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addGroup(VentanaAgregarLibroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel22))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(VentanaAgregarLibroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(VentanaAgregarLibroLayout.createSequentialGroup()
                        .addComponent(txtStockVA, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(txtTituloVA, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtAutorVA, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(46, 46, 46)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnAgregarLibro, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(159, 159, 159))
            .addGroup(VentanaAgregarLibroLayout.createSequentialGroup()
                .addComponent(jLabel8)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        VentanasGestionDeLibros.addTab("Agregar", VentanaAgregarLibro);

        VentanaEliminarLibro.setBackground(new java.awt.Color(255, 255, 204));

        jLabel17.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel17.setText("Titulo");

        txtAutorVE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtAutorVEActionPerformed(evt);
            }
        });

        jLabel18.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel18.setText("Autor");

        jLabel19.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel19.setText("Categoría");

        txtTituloVE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTituloVEActionPerformed(evt);
            }
        });

        jLabel20.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel20.setText("Código");

        txtCodigoVE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCodigoVEActionPerformed(evt);
            }
        });

        btnEliminarLibro.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        btnEliminarLibro.setText("Eliminar");
        btnEliminarLibro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarLibroActionPerformed(evt);
            }
        });

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Eliminar.png"))); // NOI18N

        TablaEliminar.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
            },
            new String [] {
                "Codigo", "Titulo", "Autor", "Categoria", "Ejemplares disponibles", "Prestados"
            }
        ));
        jScrollPane2.setViewportView(TablaEliminar);

        txtCategoriaVE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCategoriaVEActionPerformed(evt);
            }
        });

        btnEncontrar.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        btnEncontrar.setText("Encontrar");
        btnEncontrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEncontrarActionPerformed(evt);
            }
        });

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/EncontrarLibro.png"))); // NOI18N

        javax.swing.GroupLayout VentanaEliminarLibroLayout = new javax.swing.GroupLayout(VentanaEliminarLibro);
        VentanaEliminarLibro.setLayout(VentanaEliminarLibroLayout);
        VentanaEliminarLibroLayout.setHorizontalGroup(
            VentanaEliminarLibroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(VentanaEliminarLibroLayout.createSequentialGroup()
                .addGroup(VentanaEliminarLibroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(VentanaEliminarLibroLayout.createSequentialGroup()
                        .addGroup(VentanaEliminarLibroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(VentanaEliminarLibroLayout.createSequentialGroup()
                                .addGap(44, 44, 44)
                                .addGroup(VentanaEliminarLibroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel19)
                                    .addGroup(VentanaEliminarLibroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel17)
                                        .addComponent(txtTituloVE, javax.swing.GroupLayout.PREFERRED_SIZE, 336, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(txtAutorVE, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 336, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel18))
                                    .addComponent(jLabel20)
                                    .addComponent(txtCodigoVE, javax.swing.GroupLayout.PREFERRED_SIZE, 336, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtCategoriaVE, javax.swing.GroupLayout.PREFERRED_SIZE, 336, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(VentanaEliminarLibroLayout.createSequentialGroup()
                                .addGap(67, 67, 67)
                                .addComponent(btnEncontrar)
                                .addGap(33, 33, 33)
                                .addComponent(btnEliminarLibro)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 61, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, VentanaEliminarLibroLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel12)
                        .addGap(100, 100, 100)
                        .addComponent(jLabel11)
                        .addGap(112, 112, 112)))
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 823, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );
        VentanaEliminarLibroLayout.setVerticalGroup(
            VentanaEliminarLibroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(VentanaEliminarLibroLayout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addComponent(jLabel20)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtCodigoVE, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel17)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTituloVE, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel18)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtAutorVE, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel19)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtCategoriaVE, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(VentanaEliminarLibroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel11)
                    .addComponent(jLabel12))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(VentanaEliminarLibroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEliminarLibro, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEncontrar, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, VentanaEliminarLibroLayout.createSequentialGroup()
                .addContainerGap(18, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 541, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        VentanasGestionDeLibros.addTab("Eliminar", VentanaEliminarLibro);

        getContentPane().add(VentanasGestionDeLibros, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 120, 1280, 600));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtTituloVAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTituloVAActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTituloVAActionPerformed

    private void txtCodigoVAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCodigoVAActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCodigoVAActionPerformed

    private void btnAgregarLibroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarLibroActionPerformed
        añadirLibro();
    }//GEN-LAST:event_btnAgregarLibroActionPerformed

    private void txtAutorVEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtAutorVEActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtAutorVEActionPerformed

    private void txtTituloVEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTituloVEActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTituloVEActionPerformed

    private void txtCodigoVEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCodigoVEActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCodigoVEActionPerformed

    private void txtAutorVAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtAutorVAActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtAutorVAActionPerformed

    private void btnEliminarLibroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarLibroActionPerformed
    DefaultTableModel modelVE = (DefaultTableModel) TablaEliminar.getModel();
    int[] selectedRows = TablaEliminar.getSelectedRows();

    if (selectedRows.length == 0) {
        JOptionPane.showMessageDialog(this, "Debe seleccionar al menos un libro de la tabla para eliminar.", "Selección Requerida", JOptionPane.WARNING_MESSAGE);
        return;
    }

    int confirmacion = JOptionPane.showConfirmDialog(this,
        "Estás a punto de eliminar " + selectedRows.length + " libro(s) seleccionado(s).\n" +
        "¿Estás seguro de que quieres continuar?",
        "Confirmar Eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

    if (confirmacion == JOptionPane.YES_OPTION) {
        java.util.ArrayList<Libro> librosARemover = new java.util.ArrayList<>();

        for (int i = selectedRows.length - 1; i >= 0; i--) {
            String codigoLibroEnTabla = (String) modelVE.getValueAt(selectedRows[i], 0);

            for (Libro libro : listaLibro) {
                if (libro.getCodigo().equals(codigoLibroEnTabla)) {
                    librosARemover.add(libro);
                    break;
                }
            }
            modelVE.removeRow(selectedRows[i]);
        }

        listaLibro.removeAll(librosARemover);

        JOptionPane.showMessageDialog(this, selectedRows.length + " libro(s) eliminado(s) exitosamente.", "Eliminación Exitosa", JOptionPane.INFORMATION_MESSAGE);
        
        agregarLibrosEnTabla(); 
    } else {
        JOptionPane.showMessageDialog(this, "Operación de eliminación cancelada.", "Cancelado", JOptionPane.INFORMATION_MESSAGE);
    }
    }//GEN-LAST:event_btnEliminarLibroActionPerformed

    private void txtCategoriaVAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCategoriaVAActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCategoriaVAActionPerformed

    private void txtCategoriaVEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCategoriaVEActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCategoriaVEActionPerformed

    private void btnEncontrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEncontrarActionPerformed
     DefaultTableModel modelVE = (DefaultTableModel) TablaEliminar.getModel();
     modelVE.setRowCount(0);
     librosEncontrados.clear();

    String codigoBusqueda = txtCodigoVE.getText().trim();
    String tituloBusqueda = txtTituloVE.getText().trim();
    String autorBusqueda = txtAutorVE.getText().trim();
    String categoriaBusqueda = txtCategoriaVE.getText().trim();
    
    boolean encontradoAlguno = false;
    for (Libro libro : listaLibro) {
        boolean coincideConFiltros = true; // Empieza asumiendo que el libro coincide

        // Filtrar por Código (si se proporciona)
        if (!codigoBusqueda.isEmpty()) { 
            if (!libro.getCodigo().equalsIgnoreCase(codigoBusqueda)) {
                coincideConFiltros = false; 
            }
        }

        // Se ejecuta SOLO si coincideConFiltros sigue siendo true Y el campo de título NO está vacío
        if (coincideConFiltros && !tituloBusqueda.isEmpty()) { 
            if (!libro.getTitulo().toLowerCase().contains(tituloBusqueda.toLowerCase())) {
                coincideConFiltros = false;
            }
        }

        // Se ejecuta SOLO si coincideConFiltros sigue siendo true Y el campo de autor NO está vacío
        if (coincideConFiltros && !autorBusqueda.isEmpty()) {
            if (!libro.getAutor().toLowerCase().contains(autorBusqueda.toLowerCase())) {
                coincideConFiltros = false;
            }
        }

        // Se ejecuta SOLO si coincideConFiltros sigue siendo true Y el campo de categoría NO está vacío
        if (coincideConFiltros && !categoriaBusqueda.isEmpty()) {
            if (!libro.getCategoria().toLowerCase().contains(categoriaBusqueda.toLowerCase())) {
                coincideConFiltros = false;
            }
        }
        System.out.println("qwe"+coincideConFiltros);
        // Si el libro pasó TODOS los filtros activos, agregarlo a la tabla
        if (coincideConFiltros) {
            librosEncontrados.add(libro);
            encontradoAlguno = true;
        }
    }
        System.out.println("asda"+encontradoAlguno);
    if (encontradoAlguno){
    filtroLibro(librosEncontrados);
    }    
    if (!encontradoAlguno) {
        JOptionPane.showMessageDialog(this, "No se encontraron libros que coincidan con los criterios de búsqueda.", "Sin Resultados", JOptionPane.INFORMATION_MESSAGE);
    }
    }//GEN-LAST:event_btnEncontrarActionPerformed

    private void VolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VolverActionPerformed
        setVisible(false);
        mainMenuWindow.setVisible(true);
    }//GEN-LAST:event_VolverActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable TablaEliminar;
    private javax.swing.JPanel VentanaAgregarLibro;
    private javax.swing.JPanel VentanaEliminarLibro;
    private javax.swing.JTabbedPane VentanasGestionDeLibros;
    private javax.swing.JButton Volver;
    private javax.swing.JButton btnAgregarLibro;
    private javax.swing.JButton btnEliminarLibro;
    private javax.swing.JButton btnEncontrar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField txtAutorVA;
    private javax.swing.JTextField txtAutorVE;
    private javax.swing.JTextField txtCategoriaVA;
    private javax.swing.JTextField txtCategoriaVE;
    private javax.swing.JTextField txtCodigoVA;
    private javax.swing.JTextField txtCodigoVE;
    private javax.swing.JSpinner txtStockVA;
    private javax.swing.JTextField txtTituloVA;
    private javax.swing.JTextField txtTituloVE;
    // End of variables declaration//GEN-END:variables
}