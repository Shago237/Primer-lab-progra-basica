/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examen2;

/**
 *
 * @author rener
 */
public class Empleados {
    public int cedula_empleados;
    public String nombre_empleado;

    public Empleados(int cedula_empleados, String nombre_empleado) {
        this.cedula_empleados = cedula_empleados;
        this.nombre_empleado = nombre_empleado;
    }

    public int getCedula_empleados() {
        return cedula_empleados;
    }

    public String getNombre_empleado() {
        return nombre_empleado;
    }
    
    
}
