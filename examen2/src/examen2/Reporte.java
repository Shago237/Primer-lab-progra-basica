/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examen2;

/**
 *
 * @author rener
 */
public class Reporte {
    public void imprimir(SuperChino super_actual, empleado empleado_actual, Producto[] productos, double gananciasTotal){
    System.out.println("\n============================================");
    System.out.println("            REPORTE DE INVENTARIO           ");
    System.out.println("============================================");
    System.out.println("Nombre del super: " + super_actual.getnombre_super());
    System.out.println("Codigo del super: " + super_actual.getcodigo_super());
    System.out.println("Empleado:" + super_actual.getnombre_empleado() + "| cedula:" + empleado_actual.getcedula_empleado());
    System.out.println("----------------------------------------------------");
    
    for (int i = 0; i < productos.length; i++){
        
    }
    }
}
