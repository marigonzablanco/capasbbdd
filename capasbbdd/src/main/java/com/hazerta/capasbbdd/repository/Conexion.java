package com.hazerta.capasbbdd.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    //atributo
    protected Connection miConexion;

    //metodos
    public void abriConexion() throws ClassNotFoundException, SQLException {
        Class.forName("org.postgresql.Driver");
        miConexion = DriverManager.getConnection("jdbc:postgresql://localhost:5432/Northwind",
                                            "postgres", "Leo@leito");
        System.out.println("conexion abierta con exito");
    }
    public void cerrarConexion() throws SQLException {
        if (miConexion != null && !miConexion.isClosed()) {
            miConexion.close();
            System.out.println("Conexión cerrada con éxito.");
        }
    }
}
