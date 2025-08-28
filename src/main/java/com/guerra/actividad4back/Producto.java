package com.guerra.actividad4back;

import java.util.Objects;

/**
 * @author Martín_Guerra
 */
 
public class Producto {
    private String codigo;
    private String nombre;
    private int precio;

    public Producto() {
    }

    public Producto(String codigo, String nombre, int precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; 
        if (obj == null || getClass() != obj.getClass()) return false;
        Producto other = (Producto) obj;
        return Objects.equals(this.codigo, other.codigo);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

    @Override
    public String toString() {
        return "Producto{" + "codigo=" + codigo + ", nombre=" + nombre + ", precio=" + precio + '}';
    }
    
}
