package com.hazerta.capasbbdd.servicio;

import com.hazerta.capasbbdd.modelo.Producto;
import com.hazerta.capasbbdd.repository.AccesoProductos;
import com.hazerta.capasbbdd.repository.IAccesoProducto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class ServiceProductos implements IServiceProductos{
    @Autowired
    private IAccesoProducto acceso;

    public List<Producto> obtenerProductos() throws Exception {
        return acceso.obtenerProductos();
    }
}
