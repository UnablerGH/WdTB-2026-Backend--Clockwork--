package pl.wsb.clockwork.tracking.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/** Dane nowego wpisu czasu od klienta API (żądanie). Bez id: nadaje je baza. */
public class NewTimeEntryRequestDTO {

    @NotBlank
    @Size(max = 200)
    private String taskDescription;

    @NotNull
    @PastOrPresent
    private LocalDate workDate;

    /** Czas pracy w minutach: najwyżej jedna doba. */
    @NotNull
    @Positive
    @Max(1440)
    private Integer durationMinutes;

    /** Czy czas jest rozliczany z klientem; brak w żądaniu znaczy tak. */
    private boolean billable = true;

    @NotNull
    private Long projectId;

    @NotNull
    private Long userAccountId;

    public String getTaskDescription() {
        return taskDescription;
    }

    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }

    public LocalDate getWorkDate() {
        return workDate;
    }

    public void setWorkDate(LocalDate workDate) {
        this.workDate = workDate;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public boolean isBillable() {
        return billable;
    }

    public void setBillable(boolean billable) {
        this.billable = billable;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public Long getUserAccountId() {
        return userAccountId;
    }

    public void setUserAccountId(Long userAccountId) {
        this.userAccountId = userAccountId;
    }
}
