package com.alelop.inmueble;
/* Author: Alejandra López
 * Fecha: 26/10/2025
 *Descripción: Esta clase llamada "inmuebles" representa la clase general de los tipos de inmuebles.
 * Guarda información como el identificador inmobiliario, área en metros cuadrados y dirección.
 */

public class Inmuebles {
    //Guarda el número que identifica a cada inmueble
    protected int id_inmobiliario;

    //Guarda el área del inmueble en metros cuadrados
    protected int area_cuadrada;

    //Guarda la ubicación del inmueble
    protected String direccion;

    //Guarda el precio del inmueble
    protected double precio_venta;

    /* Contructor de la clase inmuebles
     *@param id_inmobiliario, area_cuadrada, direccion, precio_venta
     * Estos parámetros corresponden a la información general de todos los inmuebles
     */

    public Inmuebles(int id_inmobiliario, int area_cuadrada, String direccion) {
        this.id_inmobiliario = id_inmobiliario;
        this.area_cuadrada = area_cuadrada;
        this.direccion = direccion;
    }

    /* Método que calcula el precio de venta del inmueble
     *@param area_cuadrada , valorMetro
     * Parámetro que establece el precio base por metro cuadrado, precio por metro cuadrado del inmueble
     */

    protected void calcularPrecioVenta(double valorMetro) {
        this.precio_venta = area_cuadrada * valorMetro;
    }

    //Método que se encarga de imprimir los valores calculados en los métodos anteriores
    public void imprimir(){
        System.out.println("Identificador inmobiliario: " + id_inmobiliario);
        System.out.println("Área por metro cuadrado: " + area_cuadrada);
        System.out.println("Dirección: " + direccion);
        System.out.println("Precio de venta del inmueble: " +  precio_venta);

    }


}
