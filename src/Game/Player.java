package PackageEjercicio2;

import java.io.Serializable;

/**
 * Esta clase representa un jugador con un nombre y una puntuación.
 * Es serializable, lo que permite guardar y recuperar sus instancias desde un flujo de entrada o salida.
 * Esta clase es inmutable por definición, proporcionando métodos getter automáticamente
 * y asegurando que los campos no se pueden cambiar una vez establecidos en la construcción del objeto.
 */
public class CornejoFloresBillyJoshuaPlayer implements Serializable {
    private final String nombre;
    private final int score;

    /**
     * Constructor de la clase Player.
     *
     * @param nombre El nombre del jugador.
     * @param score  La puntuación del jugador.
     */
    public CornejoFloresBillyJoshuaPlayer(String nombre, int score) {
        this.nombre = nombre;
        this.score = score;
    }

    /**
     * Devuelve el nombre del jugador.
     *
     * @return El nombre del jugador.
     */

    public String getNombre() {
        return nombre;
    }

    /**
     * Devuelve la puntuación del jugador.
     *
     * @return La puntuación del jugador.
     */
    public int getScore() {
        return score;
    }

    /**
     * Proporciona una representación en formato de cadena de la instancia de Player.
     *
     * @return Una cadena que describe al jugador con su nombre y puntuación.
     */
    @Override
    public String toString() {
        return "Nombre: "+ nombre +", Score" + score;
    }
}
