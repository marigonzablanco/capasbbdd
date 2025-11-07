package com.hazerta.capasbbdd.modelo;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
//@RequiredArgsConstructor //genera un constructor que reciba cualquier parametro.
@ToString(onlyExplicitlyIncluded = true)
@Getter
@Setter
//@Data  //me evito el toString, Getter, Setter , equals y hashCode
public class Producto {
    @ToString.Include
    private int id;
    @ToString.Include
    private String nombre;

}
