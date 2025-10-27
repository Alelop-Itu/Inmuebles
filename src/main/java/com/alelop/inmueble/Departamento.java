package com.alelop.inmueble;


/*
 * Author: Alejandra López
 * Fecha: 26/10/2025
 * Descripción: Esta clase llamada "Departamento" con herencia desde InmuebleVivienda
 *  * Atributo: Valor de administración
 */



public class Departamento extends InmuebleVivienda {
    protected int valor_administracion;


    /*Constructor que llama que los atributos de las clases Inmuebles e InmueblesVivienda
     *Se usan los atributos : id_inmobiliario, area_cuadrada, direccion, num_habitaciones, banos, valor_administracion
     */
    public Departamento(int id_inmobiliario, int area_cuadrada, String direccion, int num_habitaciones, int banos, int valor_administracion) {
        super(id_inmobiliario, area_cuadrada, direccion, num_habitaciones, banos, valor_administracion);

    }
    //Se reutiliza método para impresión
    public void imprimir() {
        super.imprimir();
        System.out.printf("Valor de Administración:", valor_administracion);
    }

    // Se calcula el valor del cobro mensual de administración .
    public double calcularAdministracionMensual() {
        return valor_administracion;
    }

}
