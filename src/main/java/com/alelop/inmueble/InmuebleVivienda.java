package com.alelop.inmueble;

/*
 * Author: Alejandra López
 * Fecha: 26/10/2025
 * Descripción: Esta clase llamada "InmuebleVivienda" presenta las características que se van a encontrar en casas y
 * departamentos
 */

public class InmuebleVivienda extends Inmuebles {
    // Atributos para viviendas

    //Guarda el número de habitaciones de las viviendas
    protected int num_habitaciones;

    //Guarda el número de baños de cada vivienda
    protected int banos;

    /*Constructor de InmuebleVivienda
     *
     */
    public InmuebleVivienda(int id_inmobiliario, int area_cuadrada, String direccion, double precio_venta, int num_habitaciones, int banos) {
        super(id_inmobiliario, area_cuadrada, direccion);
        this.num_habitaciones = num_habitaciones;
        this.banos = banos;
    }

    /* Método que se encarga de imprimir los resultados del número de habitaciones y baños
     *
     */

    public void imprimir() {
        super.imprimir();
        System.out.println("Numero de habitaciones: " + this.num_habitaciones);
        System.out.println("Numero de baños: " + this.banos);
    }

}
