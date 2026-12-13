package pl.wsb.clockwork.tracking.dto;

import pl.wsb.clockwork.tracking.repository.ProjectTimeSummary;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Wiersz raportu P3: ile czasu zarejestrowano przy projekcie (odpowiedź). */
public class ProjectTimeSummaryDTO {

    private final String projectName;
    private final long entries;
    private final long totalMinutes;
    private final BigDecimal totalHours;

    public ProjectTimeSummaryDTO(String projectName, long entries, long totalMinutes) {
        this.projectName = projectName;
        this.entries = entries;
        this.totalMinutes = totalMinutes;
        this.totalHours = BigDecimal.valueOf(totalMinutes).divide(BigDecimal.valueOf(60), 2, RoundingMode.HALF_UP);
    }

    /** Mapowanie projekcja z repozytorium → DTO; wołane w serwisie. */
    public static ProjectTimeSummaryDTO from(ProjectTimeSummary row) {
        long minutes = row.getTotalMinutes() == null ? 0 : row.getTotalMinutes();
        return new ProjectTimeSummaryDTO(row.getProjectName(), row.getEntries(), minutes);
    }

    public String getProjectName() {
        return projectName;
    }

    public long getEntries() {
        return entries;
    }

    public long getTotalMinutes() {
        return totalMinutes;
    }

    public BigDecimal getTotalHours() {
        return totalHours;
    }
}
