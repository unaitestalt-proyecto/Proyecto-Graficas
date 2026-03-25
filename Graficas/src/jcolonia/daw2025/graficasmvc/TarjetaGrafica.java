package jcolonia.daw2025.graficasmvc;

/**
 * Representa una tarjeta gráfica individual con sus especificaciones.
 * @author Unai Fernández López desde el Juan de colonia.
 */
public class TarjetaGrafica {
    private String fabricante, serie;
    private double precio;
    private int memoriaGb;

    /**
     * Crea una nueva tarjeta gráfica.
     * @param fab nombre del fabricante
     * @param ser modelo o serie
     * @param pre precio de mercado
     * @param mem cantidad de memoria en GB
     */
    public TarjetaGrafica(String fab, String ser, double pre, int mem) {
        this.fabricante = fab;
        this.serie = ser;
        this.precio = pre;
        this.memoriaGb = mem;
    }

    /**
     * Genera una línea de texto formateada para exportación CSV.
     * @return cadena con los datos separados por punto y coma
     */
    public String toLineaExportar() {
        return fabricante + ";" + serie + ";" + precio + ";" + memoriaGb;
    }

    @Override
    public String toString() {
        // Usamos \u20AC que es el código de escape para el símbolo del Euro
        return String.format("%s %s (%dGB) - %.2f\u20AC", fabricante, serie, memoriaGb, precio);
    }
}