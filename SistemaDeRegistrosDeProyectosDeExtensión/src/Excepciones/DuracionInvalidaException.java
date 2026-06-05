
package Excepciones;

public class DuracionInvalidaException extends Exception {
    public DuracionInvalidaException(String mensaje) {
        super(mensaje); // Pasa el mensaje a la clase Exception base
    }
}