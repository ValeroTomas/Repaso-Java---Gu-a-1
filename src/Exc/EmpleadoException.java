package Exc;

public class EmpleadoException extends RuntimeException {
    public EmpleadoException(String message) {
        super("[EMLPEADO EXCEPTION] " + message);
    }
}
