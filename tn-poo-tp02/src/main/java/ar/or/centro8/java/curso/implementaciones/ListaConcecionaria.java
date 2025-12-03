package ar.or.centro8.java.curso.implementaciones;

import java.text.NumberFormat;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import ar.or.centro8.java.curso.colecciones.Vehiculo;
import ar.or.centro8.java.curso.interfaces.IObtener;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ListaConcecionaria implements IObtener {

    private List<Vehiculo> listaVehiculos;

    public ListaConcecionaria(List<Vehiculo> listaVehiculos) {
        this.listaVehiculos = listaVehiculos;
    }

    public void agregarVehiculo(Vehiculo vehiculo) {
        listaVehiculos.add(vehiculo);
    }

    /**
     * Metodo para mostrar la lista de vehiculos
     */
    @Override
    public void obtenerVehiculos() {
        System.out.println("\n \n ");
        listaVehiculos.forEach(System.out::println);
    }

    /**
     * Metodo para mostrar el vehiculo mas caro
     */
    @Override
    public void obtenerMasCaro() {
        System.out.println("\n=============================\n");
        double precioMax = listaVehiculos
                .stream()
                .max(Comparator.comparingDouble(Vehiculo::getPrecio))
                .get()
                .getPrecio();
        listaVehiculos
                .stream()
                .filter(v -> v.getPrecio() == precioMax)
                .forEach(v -> System.out.println("Vehiculo mas caro: " + v.getMarca() + " " + v.getModelo()));
    }

    /**
     * Metodo para mostrar el vehiculo mas barato
     */
    @Override
    public void obtenerMasBarato() {
        double precioMin = listaVehiculos
                .stream()
                .min(Comparator.comparingDouble(Vehiculo::getPrecio))
                .get()
                .getPrecio();
        listaVehiculos
                .stream()
                .filter(v -> v.getPrecio() == precioMin)
                .forEach(v -> System.out.println("Vehiculo más barato: " + v.getMarca() + " " + v.getModelo()));
    }

    /**
     * Metodo para buscar el vehiculo que contenga la letra que se pase por
     * parametro, de acuerdo a lo pedido
     * por ahora la 'Y' se mandara ese parametero en el test.
     * Se utiliza el NumberFormat (formateador) con la configuracion regional de
     * español para argentina
     * que utiliza el signo $, el '.' para separador de miles y ',' para separador
     * decimal.
     */
    @Override
    public void obtenerPorLetra(String letra) {
        NumberFormat formateador = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-AR"));
        listaVehiculos
                .stream()
                .filter(v -> v.getModelo().toLowerCase().contains(letra.toLowerCase()))
                .forEach(v -> System.out.println(
                        "Vehículo que contiene en el modelo la letra 'Y': " +
                                v.getMarca() + " " + v.getModelo() + " " + formateador.format(v.getPrecio())));
    }

    /**
     * Metodo para obtener la lista de vehiculos ordenados por precio de mayor a menor por eso el uso del revesred
     */
    @Override
    public void obtenerOrdenadosPorPrecio() {
        System.out.println("\n=============================");
        System.out.println("\nVehiculos ordenados por precio de mayor a menor:");
        listaVehiculos
                .stream()
                .sorted(Comparator.comparingDouble(Vehiculo::getPrecio)
                        .reversed())
                .forEach(v -> System.out.println(v.getMarca() + " " + v.getModelo()));
    }

    /**
     * Se ordenan por orden natural los vehiculos por lo cual utilizo el sorted vacio
     */
    @Override
    public void obtenerOrdenNatural() {
        System.out.println("\n=============================");
        System.out.println("\nVehículos ordenados por orden natural (marca, modelo, precio):");
        listaVehiculos
                .stream()
                .sorted()
                .forEach(System.out::println);
    }

}