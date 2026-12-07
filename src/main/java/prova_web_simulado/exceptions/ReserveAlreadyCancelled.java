package prova_web_simulado.exceptions;

public class ReserveAlreadyCancelled extends RuntimeException {
    public ReserveAlreadyCancelled(String message) {
        super(message);
    }
}
