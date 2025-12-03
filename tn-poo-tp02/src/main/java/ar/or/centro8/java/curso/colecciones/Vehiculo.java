package ar.or.centro8.java.curso.colecciones;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public abstract class Vehiculo implements Comparable<Vehiculo> {
    private String marca;
    private String modelo;
    private double precio;

    @Override
    public int compareTo(Vehiculo otroVehiculo) {
        String vehiculoOriginal = this.getMarca() + ", " + this.getModelo()+ " " + this.precio;
        String vehiculoParametro = otroVehiculo.getMarca() + ", " + otroVehiculo.getModelo() + " " + otroVehiculo.getPrecio();
        // utilizamos el método compareTo() de la clase String
        return vehiculoOriginal.compareTo(vehiculoParametro);
    }
   
}