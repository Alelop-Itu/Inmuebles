package com.alelop.inmueble;

/*
 * Author: Alejandra López
 * Fecha: 26/10/2025
 * Descripción: Esta clase llamada "Casa" contiene información sobre las casas que pueden ser rurales o urbanas
 * Atributo: Es la cantidad de pisos que posee (num_pisos)
 */

//Herencia de la clase InmuebleVivienda
public class Casa extends InmuebleVivienda {
    //Guarda la cantidad de pisos de cada casa
    protected int num_pisos;

    /* Constructor Casa
     * Se usan los atributos : id_inmobiliario, area_cuadrada, direccion, num_habitaciones, banos, num_pisos
     */

    public Casa(int id_inmobiliario, int area_cuadrada, String direccion, int num_habitaciones, int banos, int num_pisos) {
        super(id_inmobiliario, area_cuadrada, direccion, num_habitaciones, banos, num_pisos);
    }

    //Se reutiliza método para impresión
    public void imprimir() {
        super.imprimir();
        System.out.println("Numero de pisos: " + num_pisos);
    }

    //No se proporciona sobre si las casas pagan administración
    public double calcularAdministracionMensual() {
        return 0;
    }

}
