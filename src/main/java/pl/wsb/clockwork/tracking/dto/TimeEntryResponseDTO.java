package pl.wsb.clockwork.tracking.dto;

import pl.wsb.clockwork.tracking.entity.TimeEntry;
import pl.wsb.clockwork.tracking.entity.TimeEntryStatus;

import java.time.LocalDate;

/** Wpis czasu pracy widziany przez klienta API (odpowiedź). Encja TimeEntry nie wychodzi poza serwis. */
public class TimeEntryResponseDTO {

    private final Long id;
    private final String taskDescription;
    private final LocalDate workDate;
    private final Integer durationMinutes;
    private final boolean billable;
    private final TimeEntryStatus status;
    private final Long projectId;
    private final String projectName;
    private final String author;

    public TimeEntryResponseDTO(Long id, String taskDescription, LocalDate workDate, Integer durationMinutes,
                                boolean billable, TimeEntryStatus status, Long projectId, String projectName,
                                String author) {
        this.id = id;
        this.taskDescription = taskDescription;
        this.workDate = workDate;
        this.durationMinutes = durationMinutes;
        this.billable = billable;
        this.status = status;
        this.projectId = projectId;
        this.projectName = projectName;
        this.author = author;
    }

    /** Mapowanie encja → DTO w jednym miejscu; wołane w serwisie. */
    public static TimeEntryResponseDTO from(TimeEntry e) {
        return new TimeEntryResponseDTO(e.getId(), e.getTaskDescription(), e.getWorkDate(), e.getDurationMinutes(),
                e.isBillable(), e.getStatus(), e.getProject().getId(), e.getProject().getName(),
                e.getUserAccount().getDisplayName());
    }

    public Long getId() {
        return id;
    }

    public String getTaskDescription() {
        return taskDescription;
    }

    public LocalDate getWorkDate() {
        return workDate;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isBillable() {
        return billable;
    }

    public TimeEntryStatus getStatus() {
        return status;
    }

    public Long getProjectId() {
        return projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public String getAuthor() {
        return author;
    }
}
