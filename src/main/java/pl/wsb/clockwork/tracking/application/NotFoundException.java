package pl.wsb.clockwork.tracking.application;

/** Brak elementu o podanym id (np. wpisu czasu, projektu, konta). ApiErrors zamienia go na 404. */
public class NotFoundException extends RuntimeException {

    public NotFoundException(String what, Long id) {
        super("Nie znaleziono: " + what + " o id = " + id);
    }
}
