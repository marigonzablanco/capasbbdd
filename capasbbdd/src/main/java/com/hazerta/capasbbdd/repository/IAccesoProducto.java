package com.hazerta.capasbbdd.repository;

import com.hazerta.capasbbdd.modelo.Producto;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;

public interface IAccesoProducto {
    public List<Producto> obtenerProductos() throws Exception;
}
