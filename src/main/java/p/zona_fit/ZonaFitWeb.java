package p.zona_fit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicacion Spring Boot para la version web (JSF + PrimeFaces).
 * A diferencia del proyecto de tareas, aqui SI se levanta un servidor web
 * porque la interfaz es una pagina JSF accesible desde el navegador.
 */
@SpringBootApplication
public class ZonaFitWeb {

    // SpringApplication.run() levanta el servidor web (Tomcat embebido)
    // y escanea los componentes @Component, @Service, @Repository del paquete
    public static void main(String[] args) {
        SpringApplication.run(ZonaFitWeb.class, args);
    }
}
