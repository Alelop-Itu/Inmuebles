package com.alelop.inmueble;

/*
 * Author: Alejandra López
 * Fecha: 26/10/2025
 * Descripción: Esta clase llamada "Departamento_estudio"  Subclase final de Apartamento, con una sola habitación.
 *  *Atributo: id_inmobiliario, area_cuadrada, direccion, banos,num_habitaciones, valor_administracion
 */

public class Departamento_estudio extends Departamento {
    // Valor por metro cuadrado para Departamento_estudio
    private static final int ValorArea = 200;

    //
    int num_habitaciones = 1;

    /*Constructor Departamento_estudio
     *Se usan los atributos : id_inmobiliario, area_cuadrada, direccion, banos, num_habitaciones, valor_administracion
     * */
    public Departamento_estudio(int id_inmobiliario, int area_cuadrada, String direccion, int num_habitaciones, int banos, int valor_administracion) {
        // Un Departamento tipo estudio siempre tiene 1 habitación
        super(id_inmobiliario, area_cuadrada, direccion, banos, num_habitaciones, valor_administracion);
        // Calcular el precio de venta al instanciar
        calcularPrecioVenta(ValorArea);
    }

    // Método usado para imprimir
    public void imprimir() {
        System.out.println(" Departamento estudio ");
        super.imprimir();
    }

}
