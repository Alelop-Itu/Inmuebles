package com.alelop.inmueble;

/*
 * Author: Alejandra López
 * Fecha: 26/10/2025
 * Descripción: Esta clase llamada "CasaConjunto"  Subclase final de Casa Urbana, con administración.
 *  *Atributo: id_inmobiliario, area_cuadrada, direccion, num_habitaciones, banos, num_pisos
 */

public class CasaConjunto extends CasaUrbana {
    // Valor por metro cuadrado para Casa Conjunto Cerrado
    private static final double ValorArea = 350;

    // Atributos adicionales
    //Guarda el valor de la administración
    protected double valor_administracion;
    //Guarda la respuesta de piscina o no
    protected boolean tienePiscina;
    //Guarda la respuesta de campos deportivos
    protected boolean tieneCamposDeportivos;

    /*Constructor Casa Conjunto Cerrado
     *Se usan los atributos : id_inmobiliario, area_cuadrada, direccion, num_habitaciones, banos, valor_administracion,
     * tienePiscina, tieneCamposDeportivos
     * */
    public CasaConjunto(int id_inmobiliario, int area_cuadrada, String direccion, int num_habitaciones, int banos, int num_pisos, int i, boolean b, boolean b1) {
        super(id_inmobiliario, area_cuadrada, direccion, num_habitaciones, banos, num_pisos);
        this.valor_administracion = valor_administracion;
        this.tienePiscina = tienePiscina;
        this.tieneCamposDeportivos = tieneCamposDeportivos;

        // Calcula el precio de venta al instanciar
        calcularPrecioVenta(ValorArea);
    }

    // Método usado para imprimir
    public void imprimir() {
        System.out.println(" Casa en Conjunto Cerrado ");
        super.imprimir();
        System.out.printf("Valor de Administración: $%,.2f%n", valor_administracion);
        System.out.println("Tiene Piscina: " + (tienePiscina ? "Sí" : "No"));
        System.out.println("Tiene Campos Deportivos: " + (tieneCamposDeportivos ? "Sí" : "No"));
    }

    // Se calcula el valor del cobro mensual de administración .
    public double calcularAdministracionMensual() {
        return valor_administracion;
    }

}
