package pl.wsb.clockwork.tracking.application;

/** Reguła biznesowa: do projektu w archiwum nie można dopisać czasu pracy. ApiErrors zamienia ją na 409. */
public class ProjectArchivedException extends RuntimeException {

    public ProjectArchivedException(String projectName) {
        super("Projekt \"" + projectName + "\" jest w archiwum: nie można dopisać do niego czasu pracy");
    }
}
