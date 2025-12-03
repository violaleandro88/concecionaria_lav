package ar.or.centro8.java.curso.interfaces;

public interface IObtener {

    // Devuelve todos los vehiculos cargados en la lista
    void obtenerVehiculos();

    // Devuelve el vehiculo mas caro
    void obtenerMasCaro();

    // Devuelve el vehiculo mas barato
    void obtenerMasBarato();

    // Devuelve un vehiculo cuyo modelo contenga la letra indicada
    void obtenerPorLetra(String letra);

    // Devuelve los vehiculos ordenados por precio (de mayor a menor)
    void obtenerOrdenadosPorPrecio();

    // Devuelve los vehiculos en su orden natural (marca, modelo, precio)
    void obtenerOrdenNatural();
}