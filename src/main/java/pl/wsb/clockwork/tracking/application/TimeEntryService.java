package pl.wsb.clockwork.tracking.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.clockwork.tracking.dto.*;
import pl.wsb.clockwork.tracking.entity.*;
import pl.wsb.clockwork.tracking.repository.TimeEntryRepository;

import java.util.List;

/**
 * Wpisy czasu pracy: tu są decyzje. Serwis woła repozytorium, mapuje encje na DTO
 * i zgłasza problemy wyjątkami (ApiErrors zamienia je na odpowiedzi HTTP).
 */
@Service
@Transactional(readOnly = true)
public class TimeEntryService {

    private final TimeEntryRepository timeEntries;

    public TimeEntryService(TimeEntryRepository timeEntries) {
        this.timeEntries = timeEntries;
    }

    /** Wpis jako encja, do użytku wewnątrz serwisu; brak wpisu daje 404. */
    private TimeEntry find(Long id) {
        return timeEntries.findById(id).orElseThrow(() -> new NotFoundException("wpis czasu", id));
    }

    // ---- osoba 1 · lista wpisów (GET) ----

    // ---- osoba 2 · jeden wpis (GET /{id}) ----
    /** Jeden wpis czasu; brak wpisu daje 404. */
    public TimeEntryResponseDTO byId(Long id) {
        return TimeEntryResponseDTO.from(find(id));
    }

    // ---- osoba 3 · wyszukiwanie po statusie (GET /search) ----

    // ---- osoba 1 · dodawanie wpisu (POST) ----

    // ---- osoba 2 · raport P3 (GET /report) ----
    /** Raport P3: czas pracy na projekt (GROUP BY w repozytorium), od największej liczby minut. */
    public List<ProjectTimeSummaryDTO> timePerProject() {
        return timeEntries.timePerProject().stream().map(ProjectTimeSummaryDTO::from).toList();
    }

    // ---- osoba 3 · zmiana statusu (PATCH /{id}/status) ----

}
