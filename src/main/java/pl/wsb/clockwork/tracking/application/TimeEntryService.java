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

    // ---- osoba 3 · wyszukiwanie po statusie (GET /search) ----
    /** Wpisy o podanym statusie, od najstarszej daty pracy. */
    public List<TimeEntryResponseDTO> byStatus(TimeEntryStatus status) {
        return timeEntries.findByStatusOrderByWorkDateAsc(status).stream().map(TimeEntryResponseDTO::from).toList();
    }

    // ---- osoba 1 · dodawanie wpisu (POST) ----

    // ---- osoba 2 · raport P3 (GET /report) ----

    // ---- osoba 3 · zmiana statusu (PATCH /{id}/status) ----
    /** Zmiana statusu wpisu o jeden etap do przodu; brak wpisu 404, inna zmiana 409. */
    @Transactional
    public TimeEntryResponseDTO changeStatus(Long id, TimeEntryStatusChangeRequestDTO request) {
        TimeEntry entry = find(id);
        TimeEntryStatus current = entry.getStatus();
        TimeEntryStatus target = request.getStatus();
        if (target.ordinal() != current.ordinal() + 1) {
            throw new StatusChangeNotAllowedException(id, current, target);
        }
        entry.setStatus(target);
        return TimeEntryResponseDTO.from(entry);
    }

}
