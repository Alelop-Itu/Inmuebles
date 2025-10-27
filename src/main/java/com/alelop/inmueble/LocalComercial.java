package com.alelop.inmueble;

/*
 * Author: Alejandra López
 * Fecha: 26/10/2025
 * Descripción: Esta clase llamada "LocalComercial"  Subclase final de Local.
 *  *Atributo: identificadorInmobiliario, area, direccion, tipoLocalocal
 */


public class LocalComercial extends Local {
    // Valor por metro cuadrado para Local Comercial
    private static final double ValorArea = 400;

    // Atributo: centro comercial donde está establecido
    protected String centroComercial;

    /*Constructor Departamento_estudio
     *Se usan los atributos : identificadorInmobiliario, area, direccion, tipoLocal
     * */
    public LocalComercial(int identificadorInmobiliario, int area, String direccion, TipoLocal tipoLocal, String centroComercial) {
        super(identificadorInmobiliario, area, direccion, tipoLocal);
        this.centroComercial = centroComercial;

        // Calcular el precio de venta al instanciar
        calcularPrecioVenta(ValorArea);
    }

    // Método usado para imprimir
    public void imprimir() {
        System.out.println(" Local Comercial ");
        super.imprimir();
        System.out.println("Centro Comercial: " + centroComercial);
    }
}
