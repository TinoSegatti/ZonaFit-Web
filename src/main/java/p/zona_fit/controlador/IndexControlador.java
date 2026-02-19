package p.zona_fit.controlador;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import lombok.Data;
import org.primefaces.PrimeFaces;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import p.zona_fit.modelo.Cliente;
import p.zona_fit.servicio.IClienteServicio;

import java.util.List;

/**
 * Controlador JSF para la vista principal del gimnasio.
 * A diferencia del controlador MVC de Empleados, aqui usamos JSF con PrimeFaces:
 *   @Component  - Spring lo gestiona como bean
 *   @ViewScoped - el bean vive mientras el usuario este en la misma pagina JSF
 *   @Data       - Lombok genera los getters/setters que JSF necesita para leer/escribir los campos
 */
@Component
@Data
@ViewScoped
public class IndexControlador {

    // Spring inyecta el servicio (no el repositorio directamente - respetamos las capas)
    @Autowired
    IClienteServicio clienteServicio;

    // Lista de clientes que se muestra en el p:dataTable de la vista
    private List<Cliente> clientes;

    // Guarda el cliente sobre el que el usuario hace clic (editar o eliminar)
    private Cliente clienteSeleccionado;

    // Logger para registrar operaciones en consola durante el desarrollo
    private static final Logger logger = LoggerFactory.getLogger(IndexControlador.class);

    /**
     * @PostConstruct se ejecuta automaticamente cuando JSF crea el bean,
     * justo despues de que Spring inyecte las dependencias.
     * Equivalente al bloque init() de JavaFX pero en el mundo JSF.
     */
    @PostConstruct
    public void init(){
        cargarDatos();
    }

    // Carga la lista de clientes desde la BD y la imprime en el logger
    public void cargarDatos(){
        this.clientes = this.clienteServicio.listarClientes();
        this.clientes.forEach(cliente -> logger.info(cliente.toString()));
    }

    // Prepara un objeto Cliente vacio para que el dialogo modal lo use al agregar
    public void agregarCliente(){
        this.clienteSeleccionado = new Cliente();
    }

    /**
     * Guarda o actualiza un cliente segun si tiene ID o no.
     * Despues de guardar:
     *   - FacesContext.addMessage() muestra la notificacion en el p:growl de la vista
     *   - PrimeFaces.executeScript() cierra el dialogo modal via JavaScript
     *   - PrimeFaces.ajax().update() refresca solo la tabla y los mensajes (sin recargar la pagina)
     */
    public void guardarCliente(){
        logger.info("cliente a guardar: " + this.clienteSeleccionado.toString());
        // Agregar Cliente
        if(this.clienteSeleccionado.getId()== null){
            this.clienteServicio.guardarCliente(this.clienteSeleccionado);
            this.clientes.add(this.clienteSeleccionado);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Cliente Agregado!"));
        }
        // Update Cliente (modificar)
         else {
             this.clienteServicio.guardarCliente(this.clienteSeleccionado);
             FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Cliente Modificado!"));
        }

        // Ocultar la ventana modal
        PrimeFaces.current().executeScript("PF('ventanaModalCliente').hide()");
        // Actualizar la tabla usando ajax
        PrimeFaces.current().ajax().update("forma-clientes:mensajes",
                "forma-clientes:clientes-tabla");
        // Reset del objeto cliente seleccionado
        this.clienteSeleccionado = null;
    }

    /**
     * Elimina el cliente seleccionado de la BD y de la lista en memoria.
     * El p:confirmDialog de la vista pide confirmacion antes de llamar a este metodo.
     */
    public void eliminarCliente(){
        logger.info("cliente a eliminar: " + this.clienteSeleccionado.toString());
        this.clienteServicio.eliminarCliente(this.clienteSeleccionado);
        // Eliminar el registo de la tabla de clientes
        this.clientes.remove(this.clienteSeleccionado);
        // Reset del objeto cliente seleccionado
        this.clienteSeleccionado = null;

        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Cliente Eliminado!"));
        // Ocultar la ventana modal
        PrimeFaces.current().executeScript("PF('ventanaModalCliente').hide()");
        // Actualizar la tabla usando ajax
        PrimeFaces.current().ajax().update("forma-clientes:mensajes",
                "forma-clientes:clientes-tabla");
    }
}
