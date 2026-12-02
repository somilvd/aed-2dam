package ies.puesto.juegos.model.error;

public class Conflicto extends RuntimeException {
    public Conflicto(String message) {
        super(message);
    }
}
