package com.alelop.inmueble;

/*
 * Author: Alejandra López
 * Fecha: 26/10/2025
 * Descripción: Esta clase llamada "Local" Clase que contiene la información sobre locales (comerciales u oficinas)
 */

public class Local extends Inmuebles {
    //Declaración de variable tipolocal,viene desde la clase enumeración
    protected TipoLocal tipolocal;

    /*Constructor
     * */
    public Local(int id_inmobiliario, int area_cuadrada, String direccion, TipoLocal tipolocal) {
        super(id_inmobiliario, area_cuadrada, direccion);
        this.tipolocal = tipolocal;
    }

    public void imprimir() {
        super.imprimir();
        System.out.println("Localización: " + tipolocal);
    }

    // Se calcula el valor del cobro mensual de administración .
    public double calcularAdministracionMensual() {
        // Los locales no tienen administración por defecto en el texto, se deja en 0.
        return 0;

    }

}
