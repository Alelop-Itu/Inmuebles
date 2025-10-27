package com.alelop.inmueble;

/*
 * Author: Alejandra López
 * Fecha: 226/10/2025
 * Descripción: Esta clase llamada "Main" representa la admistración de bienes inmuebles
 */

public class Main {
    public static void main(String[] args) {
        // 1. Crear una Casa Rural
        CasaRural casa1 = new CasaRural(1001, 150, "Vereda El Juncal", 4, 3, 2, 50, 2500.0);
        casa1.imprimir();
        System.out.println("Administración Mensual: " + casa1.calcularAdministracionMensual() + "\n");

        // 2. Crear una Casa en Conjunto Cerrado
        CasaConjunto casa2 = new CasaConjunto(2002, 120, "Calle 10 # 5-20", 3, 2, 2, 180000, false, false);
        casa2.imprimir();
        System.out.println("Administración Mensual: " + casa2.calcularAdministracionMensual() + "\n");

        // 3. Crear un Apartamento Familiar
        Departamento_familiar apto1 = new Departamento_familiar(3003, 85, "Avenida Principal 3A", 3, 2, (int) 120000.0);
        apto1.imprimir();
        System.out.println("Administración Mensual: " + apto1.calcularAdministracionMensual() + "\n");

        // 4. Crear un Local Comercial
        LocalComercial local1 = new LocalComercial(4004, 50, "Cra 8 # 22-10", TipoLocal.INTERNO, "Centro Comercial Andino");
        local1.imprimir();
        System.out.println("Administración Mensual: " + local1.calcularAdministracionMensual() + "\n");

        // 5. Crear una Oficina
        Oficina oficina1 = new Oficina(5005, 100, "Calle 72 # 11-50", TipoLocal.CALLE, true);
        oficina1.imprimir();
        System.out.println("Administración Mensual: " + oficina1.calcularAdministracionMensual() + "\n");
    }
}
