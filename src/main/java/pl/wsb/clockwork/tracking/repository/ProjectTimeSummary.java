package pl.wsb.clockwork.tracking.repository;

/** Projekcja P3: jeden wiersz zestawienia czasu pracy przy projekcie. */
public interface ProjectTimeSummary {

    String getProjectName();

    long getEntries();

    Long getTotalMinutes();
}
