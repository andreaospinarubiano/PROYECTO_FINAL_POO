package com.hotel.modelo;

public class Validador {
    public static void validarNombre(String nombre){
        if(nombre == null || nombre.isEmpty()){
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }
        
    }
}
