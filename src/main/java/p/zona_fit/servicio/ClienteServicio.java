package p.zona_fit.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import p.zona_fit.modelo.Cliente;
import p.zona_fit.repositorio.ClienteRepositorio;

import java.util.List;

/**
 * Implementacion del servicio de clientes.
 * @Service registra esta clase como componente de negocio en el contexto de Spring.
 * Actua como intermediario entre el controlador (JSF o Swing) y el repositorio (BD).
 */
@Service
public class ClienteServicio implements IClienteServicio{

    // Spring inyecta automaticamente el repositorio en tiempo de ejecucion
    @Autowired
    private ClienteRepositorio clienteRepositorio;

    @Override
    public List<Cliente> listarClientes() {
        // findAll() viene de JpaRepository, trae todos los registros de la tabla cliente
        List<Cliente> clientes = clienteRepositorio.findAll();
        return clientes;
    }

    @Override
    public Cliente buscarClientePorId(Integer idCliente) {
        // findById retorna un Optional; si no existe el ID devuelve null
        Cliente cliente = clienteRepositorio.findById(idCliente).orElse(null);
        return cliente;
    }

    @Override
    public void guardarCliente(Cliente cliente) {
        // save() funciona para INSERT y UPDATE: si el cliente tiene ID hace UPDATE, sino INSERT
        clienteRepositorio.save(cliente);
    }

    @Override
    public void eliminarCliente(Cliente cliente) {
        // delete() elimina el registro usando el ID del objeto recibido
        clienteRepositorio.delete(cliente);
    }
}
