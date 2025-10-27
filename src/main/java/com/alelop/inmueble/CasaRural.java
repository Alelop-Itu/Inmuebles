package com.alelop.inmueble;

/*
 * Author: Alejandra López
 * Fecha: 26/10/2025
 * Descripción: Esta clase llamada "CasaRural"  se encarga de establecer las casa rurales
 *  * Atributo: ValorArea,administración, altitud
*/

public class CasaRural extends Casa {
    // Valor por metro cuadrado para Casa Rural
    private static final double ValorArea = 200;

    //Guarda el valor de la distancia
    protected int distancia;

    //Guarda el valor de la altitud
    protected double altitud;

    /*Constructor Casa Rural
    *Se usan los atributos : id_inmobiliario, area_cuadrada, direccion, num_habitaciones, banos, distancia, altitud
    * */

    public CasaRural(int id_inmobiliario, int area_cuadrada, String direccion, int num_habitaciones, int banos, int num_pisos, int distancia, double altitud ) {
        super(id_inmobiliario, area_cuadrada, direccion, num_habitaciones, banos, num_pisos);
        this.distancia = distancia;
        this.altitud = altitud;

        //Usado para calcular el precio de venta
        calcularPrecioVenta(ValorArea);
    }

    // Método usado para imprimir
    public void imprimir() {
        System.out.println(" Casa Rural ");
        super.imprimir();
        System.out.println("Distancia: " + distancia + " km");
        System.out.println("Altitud: " + altitud + " m");
    }

}
