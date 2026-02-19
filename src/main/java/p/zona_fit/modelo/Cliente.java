package p.zona_fit.modelo;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

/**
 * Entidad que representa un Cliente del gimnasio en la base de datos.
 * @Entity indica a JPA/Hibernate que esta clase se mapea a una tabla MySQL.
 * Lombok genera automaticamente getters, setters, constructores, equals y hashCode.
 * @EqualsAndHashCode se agrega explicitamente para reforzar la comparacion por campos.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class Cliente {

    // Clave primaria generada automaticamente por MySQL (AUTO_INCREMENT)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Atributos del cliente - Hibernate crea las columnas correspondientes en la BD
    private String nombre;
    private String apellido;
    private Integer membresia;
}
