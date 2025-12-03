package ar.or.centro8.java.curso.test;

import java.util.ArrayList;

import ar.or.centro8.java.curso.colecciones.Auto;
import ar.or.centro8.java.curso.colecciones.Moto;
import ar.or.centro8.java.curso.colecciones.Vehiculo;
import ar.or.centro8.java.curso.implementaciones.ListaConcecionaria;

public class TestConcecionaria {
    public static void main(String[] args) {
        Vehiculo auto1 = new Auto("Peugeot", "206", 4, 200000.00);
        Vehiculo moto1 = new Moto("Honda", "Titan", "125", 60000.00);
        Vehiculo auto2 = new Auto("Peugeot", "208", 5, 250000.00);
        Vehiculo moto2 = new Moto("Yamaha", "YBR", "160", 80500.50);

        ListaConcecionaria listaVehiculo = new ListaConcecionaria(new ArrayList<>());

        listaVehiculo.agregarVehiculo(auto1);
        listaVehiculo.agregarVehiculo(moto1);
        listaVehiculo.agregarVehiculo(auto2);
        listaVehiculo.agregarVehiculo(moto2);

        listaVehiculo.obtenerVehiculos();
        listaVehiculo.obtenerMasCaro();
        listaVehiculo.obtenerMasBarato();
        listaVehiculo.obtenerPorLetra("Y");
        listaVehiculo.obtenerOrdenadosPorPrecio();
        listaVehiculo.obtenerOrdenNatural();

    }

}
