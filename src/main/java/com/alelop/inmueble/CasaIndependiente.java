package com.alelop.inmueble;

/*
 * Author: Alejandra López
 * Fecha: 26/10/2025
 * Descripción: Esta clase llamada "CasaIndependiente"  subclase final de Casa Urbana, que no está en un conjunto cerrado
 *  *Atributo: id_inmobiliario, area_cuadrada, direccion, num_habitaciones, banos, num_pisos
 */


public class CasaIndependiente extends CasaUrbana {
    // Valor por metro cuadrado para Casa Independiente
    private static final double ValorArea = 400;

    /*Constructor Casa Independiente
     *Se usan los atributos : id_inmobiliario, area_cuadrada, direccion, num_habitaciones, banos
     * */

    public CasaIndependiente(int id_inmobiliario, int area_cuadrada, String direccion, int num_habitaciones, int banos, int num_pisos) {
        super(id_inmobiliario, area_cuadrada, direccion, num_habitaciones, banos, num_pisos);
        // Calcular el precio de venta al instanciar
        calcularPrecioVenta(ValorArea);
    }

    // Método usado para imprimir
    public void imprimir() {
        System.out.println(" Casa Independiente ");
        super.imprimir();
    }

}
