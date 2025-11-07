package com.hazerta.capasbbdd.servicio;

import com.hazerta.capasbbdd.modelo.Producto;
import org.springframework.stereotype.Service;

import java.util.List;

public interface IServiceProductos {
    public List<Producto> obtenerProductos() throws Exception;
}
