package com.guerra.actividad4back;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Martín_Guerra
 */
public class Actividad4Back {

    public static void main(String[] args) {
        List<Producto>lista = new ArrayList<>();
        Producto p1 = new Producto("1234", "Monitor", 400000);
        Producto p2 = new Producto("5678", "Teclado", 44444);
        Producto p3 = new Producto("1234", "Monitor", 546333);
        
        
        agregarProducto(lista,p1);
        agregarProducto(lista,p2);
        agregarProducto(lista,p3);
        
        System.out.println("Lista de productos");
        for(Producto producto: lista){
            System.out.println("-"+ producto);
            
        }
    }
    
    private static void agregarProducto(List<Producto> lista, Producto producto){
        if (!lista.contains(producto)) {
            lista.add(producto);
            System.out.println("Agregado: " + producto);
        } else {
            System.out.println("No agregado, Ya se encuentra en la lista el producto:  " + producto);
        }
    }
}
