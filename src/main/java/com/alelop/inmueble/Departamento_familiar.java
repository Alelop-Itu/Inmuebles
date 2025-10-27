package com.alelop.inmueble;

/*
 * Author: Alejandra López
 * Fecha: 26/10/2025
 * Descripción: Esta clase llamada "Departamento_familiar"  Subclase final de Apartamento, de uso familiar.
 *  *Atributo: id_inmobiliario, area_cuadrada, direccion, num_habitaciones, banos, num_pisos
 */

public class Departamento_familiar extends Departamento {
    // Valor por metro cuadrado para Departamento Familiar
    private static final int ValorArea = 300;

    /*Constructor Departamento_familiar
     *Se usan los atributos : id_inmobiliario, area_cuadrada, direccion, num_habitaciones, banos, valor_administracion
     * */
    public Departamento_familiar(int id_inmobiliario, int area_cuadrada, String direccion, int num_habitaciones, int banos, int valor_administracion) {
        super(id_inmobiliario, area_cuadrada, direccion, num_habitaciones, banos, valor_administracion);

        // Calcular el precio de venta al instanciar
        calcularPrecioVenta(ValorArea);
    }

    // Método usado para imprimir
    public void imprimir() {
        System.out.println(" Departamento Familiar ");
        super.imprimir();
    }

}
