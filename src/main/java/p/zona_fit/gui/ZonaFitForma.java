package p.zona_fit.gui;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import p.zona_fit.modelo.Cliente;
import p.zona_fit.servicio.ClienteServicio;
import p.zona_fit.servicio.IClienteServicio;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Formulario de escritorio hecho con Swing (tecnologia desktop clasica de Java).
 * Es la alternativa de escritorio al navegador web (JSF/PrimeFaces).
 * Nota: @Component esta comentado porque el proyecto actual usa la version web.
 *       Para activar la version Swing se descomentar @Component y ajustar ZonaFitWeb.java.
 */
//@Component
public class ZonaFitForma extends JFrame {

    // Componentes visuales del formulario - creados por el diseñador de UI del IDE
    private JPanel panelPrincipal;
    private JTable clientesTabla;
    private JTextField nombreTexto;
    private JTextField apellidoTexto;
    private JTextField membresiaTexto;
    private JButton guardarBoton;
    private JButton eliminarButton;
    private JButton limpiarButton;

    // Servicio inyectado por Spring - misma interfaz que usa el controlador JSF
    IClienteServicio clienteServicio;

    // Modelo de datos para la JTable (controla filas y columnas programaticamente)
    private DefaultTableModel tablaModeloClientes;

    // Almacena el ID del cliente seleccionado en la tabla (null si es nuevo)
    private Integer idCliente;


    /**
     * Constructor inyectado por Spring cuando @Component estaba activo.
     * Configura la ventana y registra los listeners de los botones.
     */
    @Autowired
    public ZonaFitForma(ClienteServicio clienteServicio) {
        this.clienteServicio = clienteServicio;
        iniciarForma();
        guardarBoton.addActionListener(e -> guardarCliente());
        // MouseAdapter permite escuchar el clic en una fila de la tabla
        clientesTabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                cargarClienteSeleccionado();
            }
        });
        eliminarButton.addActionListener(e -> eliminarCliente());
        limpiarButton.addActionListener(e -> limpiarFormulario());
    }

    // Configura la ventana principal: contenido, tamaño y posicion centrada
    private void iniciarForma() {
        setContentPane(panelPrincipal);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
    }

    /**
     * createUIComponents() es llamado por el diseñador de UI del IDE (IntelliJ).
     * Se usa para crear componentes que necesitan configuracion especial antes de mostrarse,
     * como la JTable con su DefaultTableModel personalizado.
     */
    private void createUIComponents() {
//        this.tablaModeloClientes = new DefaultTableModel(0, 4);
        // DefaultTableModel anonimo que sobreescribe isCellEditable para evitar edicion directa en celdas
        this.tablaModeloClientes = new DefaultTableModel(0, 4){
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        String[] cabecera = {"ID", "Nombre", "Apellido", "Membresia"};
        this.tablaModeloClientes.setColumnIdentifiers(cabecera);
        this.clientesTabla = new JTable(this.tablaModeloClientes);
        //Restringimos la seleccion multiple de registros
        this.clientesTabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        //Cargar listado de clientes
        listarClientes();
    }

    // Limpia la tabla y la repopula con los datos actuales de la BD
    private void listarClientes() {
        this.tablaModeloClientes.setRowCount(0);
        var clientes = this.clienteServicio.listarClientes();
        clientes.forEach(cliente -> {
            Object[] renglonCliente = {
                    cliente.getId(),
                    cliente.getNombre(),
                    cliente.getApellido(),
                    cliente.getMembresia()
            };
            this.tablaModeloClientes.addRow(renglonCliente);
        });
    }

    // Muestra un dialogo de alerta con JOptionPane (equivalente al Alert de JavaFX)
    private void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    /**
     * Valida los campos obligatorios y guarda (o actualiza) el cliente.
     * Si idCliente es null es un INSERT, si tiene valor es un UPDATE.
     */
    private void guardarCliente() {
        if(nombreTexto.getText().equals("")) {
            mostrarMensaje("Proporciona un Nombre");
            nombreTexto.requestFocusInWindow();
            return;
        }
        if(membresiaTexto.getText().equals("")) {
            mostrarMensaje("Proporciona una Membresia");
            membresiaTexto.requestFocusInWindow();
            return;
        }

        String nombre = nombreTexto.getText();
        String apellido = membresiaTexto.getText();
        Integer membresia = Integer.parseInt(membresiaTexto.getText());

        Cliente cliente = new Cliente(this.idCliente, nombre, apellido, membresia);

        this.clienteServicio.guardarCliente(cliente);

        if(idCliente == null) {
            mostrarMensaje("Se guardo el nuevo cliente");
        }else {
            mostrarMensaje("Se actualizo el cliente");
        }

        limpiarFormulario();
        listarClientes();

    }

    // Cuando el usuario hace clic en una fila, carga los datos en los campos del formulario
    private void cargarClienteSeleccionado() {
        var renglon = clientesTabla.getSelectedRow();
        if(renglon != -1) {
            var id = clientesTabla.getModel().getValueAt(renglon, 0).toString();
            this.idCliente = Integer.parseInt(id);
            var nombre = clientesTabla.getModel().getValueAt(renglon, 1).toString();
            this.nombreTexto.setText(nombre);
            var apellido = clientesTabla.getModel().getValueAt(renglon, 2).toString();
            this.apellidoTexto.setText(apellido);
            var membresia = clientesTabla.getModel().getValueAt(renglon, 3).toString();
            this.membresiaTexto.setText(membresia);
        }
    }

    // Vacia los campos del formulario y limpia la seleccion de la tabla
    private void limpiarFormulario() {
        nombreTexto.setText("");
        apellidoTexto.setText("");
        membresiaTexto.setText("");
        //Limpiamos el id cliente seleccionado
        this.idCliente = null;
        // deseleccionamos el registro seleccionado de la tabla
        this.clientesTabla.getSelectionModel().clearSelection();
    }

    // Elimina el cliente seleccionado en la tabla; muestra mensaje si no hay seleccion
    private void eliminarCliente() {
        var renglon = clientesTabla.getSelectedRow();
        if(renglon != -1) {
            var idStr = clientesTabla.getModel().getValueAt(renglon, 0).toString();
            this.idCliente = Integer.parseInt(idStr);
            Cliente cliente = new Cliente();
            cliente.setId(this.idCliente);
            clienteServicio.eliminarCliente(cliente);
            mostrarMensaje("Se elimino el cliente de ID " + idStr);
            limpiarFormulario();
            listarClientes();
        }else  {
            mostrarMensaje("Seleccione un cliente");
        }
    }

}
