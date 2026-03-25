package jcolonia.daw2025.graficasmvc;

/**
 * Gestiona la visualización de menús de opciones.
 * @author Unai Fernández López
 */
public class VistaMenu extends VistaGeneral {
    private String[] opciones;

    /**
     * Inicializa el menú con un conjunto de opciones.
     * @param ops array de cadenas con los nombres de las opciones
     */
    public VistaMenu(String[] ops) { 
        this.opciones = ops; 
    }

    /**
     * Dibuja el menú por pantalla numerando las opciones.
     */
    public void mostrar() {
        mostrar("\n--- GESTIÓN DE TARJETAS (Unai F.L.) ---");
        for (int i = 0; i < opciones.length; i++) {
            System.out.println((i + 1) + ") " + opciones[i]);
        }
        System.out.println("0) Salir");
    }
}