package pl.wsb.clockwork.tracking.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.clockwork.tracking.application.*;

/**
 * Wspólna obsługa błędów wszystkich kontrolerów: każdy wyjątek serwisu zamienia się
 * na odpowiedź ProblemDetail (pola status, title, detail) z właściwym kodem HTTP.
 */
@RestControllerAdvice
public class ApiErrors {

    /** Brak elementu o podanym id: 404. */
    @ExceptionHandler(NotFoundException.class)
    public ProblemDetail notFound(NotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    // ---- osoba 1 · reguła biznesowa przy dodawaniu wpisu (409) ----
    /** Dopisanie czasu do projektu w archiwum: 409. */
    @ExceptionHandler(ProjectArchivedException.class)
    public ProblemDetail projectArchived(ProjectArchivedException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    // ---- osoba 3 · reguła biznesowa przy zmianie statusu (409) ----
    /** Niedozwolona zmiana statusu wpisu (cofnięcie albo przeskok etapu): 409. */
    @ExceptionHandler(StatusChangeNotAllowedException.class)
    public ProblemDetail statusChangeNotAllowed(StatusChangeNotAllowedException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

}
