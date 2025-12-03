package ar.or.centro8.java.curso.colecciones;

import java.text.NumberFormat;
import java.util.Locale;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Auto extends Vehiculo {
    private int puertas;

    public Auto(String marca, String modelo, int puertas, double precio) {
        super(marca, modelo, precio);
        this.puertas = puertas;
    }

    /**
     * Se utiliza el NumberFormat (formateador) con la configuracion regional de español para argentina
     * que utiliza el signo $, el '.' para separador de miles y ',' para separador decimal.
     */
    @Override
    public String toString() {
        NumberFormat formateador = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-AR"));
        return "Marca: " + getMarca() + " // Modelo: " + getModelo() + " // Puertas: " + puertas +
                " // Precio: " + formateador.format(getPrecio());
    }

}