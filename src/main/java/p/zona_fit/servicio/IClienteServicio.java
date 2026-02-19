package p.zona_fit.servicio;

import p.zona_fit.modelo.Cliente;

import java.util.List;

/**
 * Interfaz que define el contrato del servicio de clientes.
 * Tanto la version web (JSF) como la de escritorio (Swing) usan esta interfaz
 * sin necesitar conocer los detalles de implementacion (polimorfismo).
 */
public interface IClienteServicio {

    // Devuelve todos los clientes almacenados en la base de datos
    public List<Cliente> listarClientes();

    // Busca un cliente especifico por su ID
    public Cliente buscarClientePorId(Integer idCliente);

    // Guarda un cliente nuevo o actualiza uno existente
    public void guardarCliente(Cliente cliente);

    // Elimina un cliente de la base de datos
    public void eliminarCliente(Cliente cliente);
}
