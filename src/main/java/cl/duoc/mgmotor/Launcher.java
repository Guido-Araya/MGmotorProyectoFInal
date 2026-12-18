package cl.duoc.mgmotor;

/**
 * Punto de entrada real de la aplicación.
 * No extiende Application a propósito: así NetBeans/Maven puede ejecutarla
 * con classpath sin el error "JavaFX runtime components are missing".
 */
public class Launcher {
    public static void main(String[] args) {
        App.main(args);
    }
}
