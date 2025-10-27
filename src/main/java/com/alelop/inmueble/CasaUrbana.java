package com.alelop.inmueble;

/*
 * Author: Alejandra López
 * Fecha: 26/10/2025
 * Descripción: Esta clase llamada "CasaUrbana"  describe a las casas urbanas que pueden ser de conjunto cerrado o independiente
 *  *Atributo: id_inmobiliario, area_cuadrada, direccion, num_habitaciones, banos, num_pisos
*/

/*Constructor Casa Urbana
 *Se usan los atributos : id_inmobiliario, area_cuadrada, direccion, num_habitaciones, banos
 * */
public class CasaUrbana extends Casa{
    public CasaUrbana(int id_inmobiliario, int area_cuadrada, String direccion, int num_habitaciones, int banos, int num_pisos) {
        super(id_inmobiliario, area_cuadrada, direccion, num_habitaciones, banos, num_pisos);
    }

}
