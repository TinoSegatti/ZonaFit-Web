package p.zona_fit.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import p.zona_fit.modelo.Cliente;

/**
 * Repositorio de acceso a datos para la entidad Cliente.
 * Al extender JpaRepository, Spring genera automaticamente los metodos CRUD:
 *   findAll()      - trae todos los clientes de la BD
 *   findById(id)   - busca por ID
 *   save(cliente)  - inserta uno nuevo o actualiza uno existente segun el ID
 *   delete(cliente)- elimina el registro
 * No es necesario escribir ninguna query SQL manualmente.
 */
public interface ClienteRepositorio extends JpaRepository<Cliente, Integer> {

}
