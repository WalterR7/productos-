/*
 * Formulario de gestión de materia
 */
package lg2;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * @author wrive
 */
public class examenlg2 extends javax.swing.JFrame {

    // Contador para generar ID de Producto autoincremental
    private int contadorProducto = 1;

    // Modelo de la tabla para manejar los datos
    private final DefaultTableModel modeloTabla;

    // Constructor: inicializa componentes y modelo de tabla
    public examenlg2() {
        initComponents();
        modeloTabla = (DefaultTableModel) tablaProductos.getModel();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        // Etiquetas
    etiquetaTitulo = new javax.swing.JLabel();
    etiquetaNombreProducto = new javax.swing.JLabel();
    etiquetaDescripcionProducto = new javax.swing.JLabel();
    etiquetaCantidadProducto = new javax.swing.JLabel();
    etiquetaCantidadMinimaProducto = new javax.swing.JLabel();
    etiquetaPrecioProducto = new javax.swing.JLabel();
    etiquetaEstadoProducto = new javax.swing.JLabel();

    // Campos de texto
    campoNombreProducto = new javax.swing.JTextField(); // Nombre
    campoDescripcionProducto = new javax.swing.JTextField(); // Descripción
    campoCantidadProducto = new javax.swing.JTextField(); // Cantidad
    campoCantidadMinimaProducto = new javax.swing.JTextField(); // Cantidad mínima
    campoPrecioProducto = new javax.swing.JTextField(); // Precio
    campoEstadoProducto = new javax.swing.JTextField(); // Estado

    // Área de texto
    jScrollPane1 = new javax.swing.JScrollPane();

        // Botones
    botonLimpiarTabla = new javax.swing.JButton();
    botonAgregar = new javax.swing.JButton();
    botonEliminar = new javax.swing.JButton();
    botonEditar = new javax.swing.JButton();
    botonLimpiarCampos = new javax.swing.JButton();

        // Tabla
    jScrollPane2 = new javax.swing.JScrollPane();
    tablaProductos = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

    etiquetaTitulo.setFont(new java.awt.Font("Helvetica Neue", 0, 18));
    etiquetaTitulo.setText("Gestión de Productos");

    etiquetaNombreProducto.setText("Nombre:");
    etiquetaDescripcionProducto.setText("Descripción:");
    etiquetaCantidadProducto.setText("Cantidad:");
    etiquetaCantidadMinimaProducto.setText("Cantidad mínima:");
    etiquetaPrecioProducto.setText("Precio:");
    etiquetaEstadoProducto.setText("Estado:");

    campoDescripcionProducto.setColumns(20);
    jScrollPane1.setViewportView(campoDescripcionProducto);

        // Botón para limpiar toda la tabla
        botonLimpiarTabla.setText("Limpiar Tabla");
        botonLimpiarTabla.addActionListener(evt -> limpiarTablaActionPerformed(evt));

        // Definir columnas de la tabla
            tablaProductos.setModel(new javax.swing.table.DefaultTableModel(
                new Object [][] {},
                new String [] {
                    "Nombre", "Descripción", "Cantidad", "Cantidad mínima", "Precio", "Estado"
                }
            ));
        tablaProductos.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaProductosMouseClicked(evt);
            }
        });
       jScrollPane2.setViewportView(tablaProductos);

    // Botón agregar
    botonAgregar.setText("Guardar");
    botonAgregar.addActionListener(evt -> agregarActionPerformed(evt));

        // Botón eliminar
    botonEliminar.setText("Eliminar");
        botonEliminar.addActionListener(evt -> eliminarActionPerformed(evt));

        // Botón editar
    botonEditar.setText("Actualizar");
        botonEditar.addActionListener(evt -> editarActionPerformed(evt));

        // Botón limpiar campos
    botonLimpiarCampos.setText("Limpiar");
        botonLimpiarCampos.addActionListener(evt -> limpiarCamposActionPerformed(evt));

        // Diseño del formulario personalizado tipo examen
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(etiquetaTitulo)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(etiquetaNombreProducto)
                            .addComponent(etiquetaDescripcionProducto)
                            .addComponent(etiquetaCantidadProducto)
                            .addComponent(etiquetaCantidadMinimaProducto)
                            .addComponent(etiquetaPrecioProducto)
                            .addComponent(etiquetaEstadoProducto))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(campoNombreProducto)
                            .addComponent(jScrollPane1)
                            .addComponent(campoCantidadProducto)
                            .addComponent(campoCantidadMinimaProducto)
                            .addComponent(campoPrecioProducto)
                            .addComponent(campoEstadoProducto)
                            )
                        )
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(botonAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(botonEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(botonEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(botonLimpiarCampos, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(60, 60, 60)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(botonLimpiarTabla, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(etiquetaTitulo)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        // ...eliminado campo ID...
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(etiquetaNombreProducto)
                            .addComponent(campoNombreProducto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(etiquetaDescripcionProducto)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(etiquetaCantidadProducto)
                            .addComponent(campoCantidadProducto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(etiquetaCantidadMinimaProducto)
                            .addComponent(campoCantidadMinimaProducto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(etiquetaPrecioProducto)
                            .addComponent(campoPrecioProducto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(etiquetaEstadoProducto)
                            .addComponent(campoEstadoProducto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(24, 24, 24)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(botonAgregar)
                            .addComponent(botonEliminar)
                            .addComponent(botonEditar)
                            .addComponent(botonLimpiarCampos)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(botonLimpiarTabla)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pack();
        pack();
    }

    // ------------------- MÉTODOS DE EVENTOS -------------------
    // Eliminar producto seleccionado
    private void eliminarActionPerformed(java.awt.event.ActionEvent evt) {
        int fila = tablaProductos.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto para eliminar.", null, JOptionPane.INFORMATION_MESSAGE);
        } else {
            int confirmar = JOptionPane.showConfirmDialog(this, "¿Desea eliminar este producto?", "Confirmación", JOptionPane.YES_NO_OPTION);
            if (confirmar == JOptionPane.YES_OPTION) {
                modeloTabla.removeRow(fila);
                limpiarCampos();
            }
        }
    }

    // Agregar producto a la tabla
    private void agregarActionPerformed(java.awt.event.ActionEvent evt) {
        // Validar campos vacíos y formato
        if (camposVacios()) {
            JOptionPane.showMessageDialog(this, "Complete los campos faltantes.", null, JOptionPane.WARNING_MESSAGE);
            return;
        }
        // Validar cantidad y cantidad mínima como enteros positivos
        int cantidadInt, cantidadMinimaInt, precioInt;
        try {
            cantidadInt = Integer.parseInt(campoCantidadProducto.getText().trim());
            cantidadMinimaInt = Integer.parseInt(campoCantidadMinimaProducto.getText().trim());
            precioInt = Integer.parseInt(campoPrecioProducto.getText().trim());
            if (cantidadInt < 0 || cantidadMinimaInt < 0 || precioInt < 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Cantidad, cantidad mínima y precio deben ser valores enteros válidos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        modeloTabla.addRow(new Object[]{
            campoNombreProducto.getText().trim(),
            campoDescripcionProducto.getText().trim(),
            cantidadInt,
            cantidadMinimaInt,
            precioInt,
            campoEstadoProducto.getText().trim()
        });
        limpiarCampos();
    }

    // Editar producto seleccionado
    private void editarActionPerformed(java.awt.event.ActionEvent evt) {
        int fila = tablaProductos.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto para editar.", null, JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (camposVacios()) {
            JOptionPane.showMessageDialog(this, "Complete los campos faltantes.", null, JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        int cantidadInt, cantidadMinimaInt, precioInt;
        try {
            cantidadInt = Integer.parseInt(campoCantidadProducto.getText().trim());
            cantidadMinimaInt = Integer.parseInt(campoCantidadMinimaProducto.getText().trim());
            precioInt = Integer.parseInt(campoPrecioProducto.getText().trim());
            if (cantidadInt < 0 || cantidadMinimaInt < 0 || precioInt < 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Cantidad, cantidad mínima y precio deben ser valores enteros válidos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        modeloTabla.setValueAt(campoNombreProducto.getText().trim(), fila, 0);
        modeloTabla.setValueAt(campoDescripcionProducto.getText().trim(), fila, 1);
        modeloTabla.setValueAt(cantidadInt, fila, 2);
        modeloTabla.setValueAt(cantidadMinimaInt, fila, 3);
        modeloTabla.setValueAt(precioInt, fila, 4);
        modeloTabla.setValueAt(campoEstadoProducto.getText().trim(), fila, 5);
        limpiarCampos();
    }

    // Limpiar toda la tabla
    private void limpiarTablaActionPerformed(java.awt.event.ActionEvent evt) {
        int filas = modeloTabla.getRowCount();
        for (int i = filas - 1; i >= 0; i--) {
            modeloTabla.removeRow(i);
        }
        limpiarCampos();
    }

    // Cargar datos de fila seleccionada en los campos
    private void tablaProductosMouseClicked(java.awt.event.MouseEvent evt) {
        int fila = tablaProductos.getSelectedRow();
        if (fila != -1) {
            campoNombreProducto.setText(modeloTabla.getValueAt(fila, 0).toString());
            campoDescripcionProducto.setText(modeloTabla.getValueAt(fila, 1).toString());
            campoCantidadProducto.setText(modeloTabla.getValueAt(fila, 2).toString());
            campoCantidadMinimaProducto.setText(modeloTabla.getValueAt(fila, 3).toString());
            campoPrecioProducto.setText(modeloTabla.getValueAt(fila, 4).toString());
            campoEstadoProducto.setText(modeloTabla.getValueAt(fila, 5).toString());
        }
    }

    // Limpiar campos de texto
    private void limpiarCamposActionPerformed(java.awt.event.ActionEvent evt) {
        if (camposVacios()) {
            JOptionPane.showMessageDialog(this, "Los campos ya están vacíos", null, JOptionPane.ERROR_MESSAGE);
        } else {
            limpiarCampos();
        }
    }

    // ------------------- MÉTODOS AUXILIARES -------------------

    // Verificar si hay campos vacíos
    private boolean camposVacios() {
        return campoNombreProducto.getText().trim().isEmpty()
            || campoDescripcionProducto.getText().trim().isEmpty()
            || campoCantidadProducto.getText().trim().isEmpty()
            || campoPrecioProducto.getText().trim().isEmpty()
            || campoEstadoProducto.getText().trim().isEmpty();
    }

    // Vaciar todos los campos
    private void limpiarCampos() {
        campoNombreProducto.setText("");
        campoDescripcionProducto.setText("");
        campoCantidadProducto.setText("");
        campoCantidadMinimaProducto.setText("");
        campoPrecioProducto.setText("");
        campoEstadoProducto.setText("");
    }

    // ------------------- MAIN -------------------
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            new examenlg2().setVisible(true);
        });
    }

    // ------------------- DECLARACIÓN DE VARIABLES -------------------
    private javax.swing.JButton botonAgregar;
    private javax.swing.JButton botonEditar;
    private javax.swing.JButton botonEliminar;
    private javax.swing.JButton botonLimpiarCampos;
    private javax.swing.JButton botonLimpiarTabla;
    private javax.swing.JTextField campoNombreProducto;
    private javax.swing.JTextField campoDescripcionProducto;
    private javax.swing.JTextField campoCantidadProducto;
    private javax.swing.JTextField campoCantidadMinimaProducto;
    private javax.swing.JTextField campoPrecioProducto;
    private javax.swing.JTextField campoEstadoProducto;
    private javax.swing.JLabel etiquetaTitulo;
    private javax.swing.JLabel etiquetaNombreProducto;
    private javax.swing.JLabel etiquetaDescripcionProducto;
    private javax.swing.JLabel etiquetaCantidadProducto;
    private javax.swing.JLabel etiquetaCantidadMinimaProducto;
    private javax.swing.JLabel etiquetaPrecioProducto;
    private javax.swing.JLabel etiquetaEstadoProducto;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tablaProductos;
}
