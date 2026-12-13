package pl.wsb.clockwork.tracking.dto;

import jakarta.validation.constraints.NotNull;
import pl.wsb.clockwork.tracking.entity.TimeEntryStatus;

/** Nowy status wpisu czasu od klienta API (żądanie PATCH). */
public class TimeEntryStatusChangeRequestDTO {

    @NotNull
    private TimeEntryStatus status;

    public TimeEntryStatus getStatus() {
        return status;
    }

    public void setStatus(TimeEntryStatus status) {
        this.status = status;
    }
}
