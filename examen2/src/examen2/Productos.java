/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examen2;

/**
 *
 * @author rener
 */
public class Productos {
   public int codigo_producto;
   public String nombre_producto;
   public String TipoProducto;
   public int cantidad;
   public double precio_base;
   public double precio_bruto;
   public double ganancias_esperadas;

    public Productos(int codigo_producto, String nombre_producto, String TipoProducto, int cantidad, double precio_base, double precio_bruto, double ganancias_esperadas) {
        this.codigo_producto = codigo_producto;
        this.nombre_producto = nombre_producto;
        this.TipoProducto = TipoProducto;
        this.cantidad = cantidad;
        this.precio_base = precio_base;
        this.precio_bruto = precio_bruto;
        this.ganancias_esperadas = ganancias_esperadas;
    }

    public int getCodigo_producto() {
        return codigo_producto;
    }

    public String getNombre_producto() {
        return nombre_producto;
    }

    public String getTipoProducto() {
        return TipoProducto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecio_base() {
        return precio_base;
    }

    public double getPrecio_bruto() {
        return precio_bruto;
    }

    public double getGanancias_esperadas() {
        return ganancias_esperadas;
    }
   
   
   
}
