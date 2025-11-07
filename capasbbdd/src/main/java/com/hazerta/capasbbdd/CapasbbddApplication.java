package com.hazerta.capasbbdd;

import com.hazerta.capasbbdd.modelo.Producto;
import com.hazerta.capasbbdd.servicio.IServiceProductos;
import com.hazerta.capasbbdd.servicio.ServiceProductos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.SQLException;
import java.util.List;

@SpringBootApplication
public class CapasbbddApplication  implements CommandLineRunner {
    @Autowired
    private IServiceProductos servicio;

	public static void main(String[] args) {
		SpringApplication.run(CapasbbddApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        try {
            List<Producto> productos = servicio.obtenerProductos();

            for(Producto p : productos){
                System.out.println(p.toString());
            }

        } catch (ClassNotFoundException e) {
            System.out.println(e.toString());
        } catch (
                SQLException e) {
            System.out.println(e.toString());
        }
    }
}
