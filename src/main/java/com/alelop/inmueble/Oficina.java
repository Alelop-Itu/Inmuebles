package com.alelop.inmueble;


/*
 * Author: Alejandra López
 * Fecha: 26/10/2025
 * Descripción: Esta clase llamada "LocalComercial"  Subclase final de Local.
 *  *Atributo: id_inmobiliario, area_cuadrada, direccion, tipoLocal
 */

public class Oficina extends Local {
    // Valor por metro cuadrado para Oficinas
    private static final double ValorArea = 450;

    // Atributo: determina si es del gobierno o no
    protected boolean esGobierno;

    public Oficina(int id_inmobiliario, int area_cuadrada, String direccion, TipoLocal tipoLocal, boolean esGobierno) {
        super(id_inmobiliario, area_cuadrada, direccion, tipoLocal);
        this.esGobierno = esGobierno;
        // Calcular el precio de venta al instanciar
        calcularPrecioVenta(ValorArea);
    }

    // Método usado para imprimir
    public void imprimir() {
        System.out.println(" Oficina ");
        super.imprimir();
        System.out.println("Es del Gobierno: " + (esGobierno ? "Sí" : "No"));
    }
}
