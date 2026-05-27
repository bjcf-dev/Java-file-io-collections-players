package PackageEjercicio2;

import java.io.*;
import java.util.*;

/**
 * Clase principal que gestiona un listado de jugadores, permitiendo añadir, eliminar y visualizar un ranking.
 * Los jugadores se guardam en un archivo binario para su recuperación y almacenamiento entre sesiones.
 */
public class CornejoFloresBillyJoshuaMainEjercicio2 {
    private static final String FILE_PATH = "nuevos_jugadores.dat"; // Ruta del archivo para guardar y cargar jugadores

    /**
     * Punto de entrada principal del programa.
     *
     * @param args Argumentos de línea de comando.
     */
    public static void main(String[] args) {
        CornejoFloresBillyJoshuaMainEjercicio2 programa = new CornejoFloresBillyJoshuaMainEjercicio2();
        programa.inicio(); // Inicia la ejecución del programa
    }

    /**
     * Inicia de la "interfaz de usuario" del programa y gestiona las operaciones de entrada del usuario.
     */
    public void inicio() {
        List<CornejoFloresBillyJoshuaPlayer> cornejoFloresBillyJoshuaPlayers = loadPlayers(); // Carga jugadores existentes desde archivo
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            // Menú de opciones para el usuario
            System.out.println("1. Añadir jugador");
            System.out.println("2. Eliminar jugador");
            System.out.println("3. Ranking de jugadores");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // salto de línea restante

            switch (choice) {
                case 1:
                    addPlayer(cornejoFloresBillyJoshuaPlayers, scanner); // Añade un nuevo jugador
                    break;
                case 2:
                    if (!cornejoFloresBillyJoshuaPlayers.isEmpty()) {
                        removePlayer(cornejoFloresBillyJoshuaPlayers, scanner); // Elimina un jugador existente
                    } else {
                        System.out.println("No hay jugadores para eliminar.");
                    }
                    break;
                case 3:
                    if (!cornejoFloresBillyJoshuaPlayers.isEmpty()) {
                        showRanking(cornejoFloresBillyJoshuaPlayers); // Muestra el ranking de jugadores
                    } else {
                        System.out.println("No hay jugadores para mostrar.");
                    }
                    break;
                case 4:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida, por favor elige de nuevo.");
            }
        } while (choice != 4);

        savePlayers(cornejoFloresBillyJoshuaPlayers); // Guarda los jugadores al finalizar
    }

    /**
     * Carga los jugadores desde un archivo de datos usando deserialización.
     *
     * @return Lista de jugadores cargados.
     */
    private static List<CornejoFloresBillyJoshuaPlayer> loadPlayers() {
        List<CornejoFloresBillyJoshuaPlayer> cornejoFloresBillyJoshuaPlayers = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH))) {
            Object obj = ois.readObject();
            if (obj instanceof List<?>) {
                for (Object o : (List<?>) obj) {
                    if (o instanceof CornejoFloresBillyJoshuaPlayer) {
                        cornejoFloresBillyJoshuaPlayers.add((CornejoFloresBillyJoshuaPlayer) o);
                    } else {
                        System.out.println("El objeto leído no contiene jugadores.");
                        return cornejoFloresBillyJoshuaPlayers;
                    }
                }
                System.out.println("Datos de jugadores cargados correctamente.");
            } else {
                System.out.println("El objeto leído no es una lista de jugadores.");
            }
        } catch (FileNotFoundException e) {
            System.out.println("No se encontró el archivo de jugadores. Se creará uno nuevo.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println(STR."Error al cargar los datos de jugadores: \{e.getMessage()}");
        }
        return cornejoFloresBillyJoshuaPlayers;
    }

    /**
     * Guarda la lista de jugadores en un archivo usando serialización.
     *
     * @param cornejoFloresBillyJoshuaPlayers Lista de jugadores a guardar.
     */
    private static void savePlayers(List<CornejoFloresBillyJoshuaPlayer> cornejoFloresBillyJoshuaPlayers) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(cornejoFloresBillyJoshuaPlayers);
            System.out.println("Datos de jugadores guardados correctamente.");
        } catch (IOException e) {
            System.out.println(STR."Error al guardar los datos de jugadores: \{e.getMessage()}");
        }
    }

    /**
     * Añade un nuevo jugador a la lista después de obtener su nombre del usuario.
     *
     * @param cornejoFloresBillyJoshuaPlayers Lista actual de jugadores.
     * @param scanner                         Objeto Scanner para leer la entrada del usuario.
     */
    private static void addPlayer(List<CornejoFloresBillyJoshuaPlayer> cornejoFloresBillyJoshuaPlayers, Scanner scanner) {
        System.out.println("Introduce el nombre del jugador:");
        String nombre = scanner.nextLine().trim();

        if (nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacío. Por favor, inténtalo de nuevo.");
            return;
        }

        int score = new Random().nextInt(101); // Genera una puntuación aleatoria entre 0 y 100
        CornejoFloresBillyJoshuaPlayer cornejoFloresBillyJoshuaPlayer = new CornejoFloresBillyJoshuaPlayer(nombre, score);
        cornejoFloresBillyJoshuaPlayers.add(cornejoFloresBillyJoshuaPlayer);

        System.out.println(STR."Jugador '\{nombre}' añadido correctamente.");
    }

    /**
     * Elimina un jugador de la lista basándose en el nombre ingresado por el usuario.
     *
     * @param cornejoFloresBillyJoshuaPlayers Lista de jugadores.
     * @param scanner                         Objeto Scanner para leer la entrada del usuario.
     */
    private static void removePlayer(List<CornejoFloresBillyJoshuaPlayer> cornejoFloresBillyJoshuaPlayers, Scanner scanner) {
        System.out.println("Lista de jugadores:");
        for (int i = 0; i < cornejoFloresBillyJoshuaPlayers.size(); i++) {
            System.out.println((i + 1) + ". " + cornejoFloresBillyJoshuaPlayers.get(i).getNombre());
        }

        System.out.println("Escribe el nombre del jugador a eliminar:");
        String nombreEliminar = scanner.nextLine().trim();

        boolean found = false;
        Iterator<CornejoFloresBillyJoshuaPlayer> iterator = cornejoFloresBillyJoshuaPlayers.iterator();
        while (iterator.hasNext()) {
            CornejoFloresBillyJoshuaPlayer jugador = iterator.next();
            if (jugador.getNombre().equalsIgnoreCase(nombreEliminar)) {
                iterator.remove();
                System.out.println("Jugador '" + nombreEliminar + "' eliminado correctamente.");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No se encontró ningún jugador con ese nombre.");
        }
    }

    /**
     * Muestra el ranking de los jugadores ordenados por puntuación de mayor a menor.
     *
     * @param cornejoFloresBillyJoshuaPlayers Lista de jugadores.
     */
    private static void showRanking(List<CornejoFloresBillyJoshuaPlayer> cornejoFloresBillyJoshuaPlayers) {
        cornejoFloresBillyJoshuaPlayers.sort((p1, p2) -> Integer.compare(p2.getScore(), p1.getScore())); // Ordena de mayor a menor puntuación
        System.out.println("Ranking de jugadores:");
        for (int i = 0; i < cornejoFloresBillyJoshuaPlayers.size(); i++) {
            System.out.println((i + 1) + ". " + cornejoFloresBillyJoshuaPlayers.get(i).getNombre() + ", Score: " + cornejoFloresBillyJoshuaPlayers.get(i).getScore());
        }
    }
}
