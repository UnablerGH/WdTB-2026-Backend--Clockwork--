package pl.wsb.clockwork.tracking.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.clockwork.account.domain.UserAccount;
import pl.wsb.clockwork.account.repository.UserAccountRepository;
import pl.wsb.clockwork.project.entity.Project;
import pl.wsb.clockwork.project.repository.ProjectRepository;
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
    private final ProjectRepository projects;
    private final UserAccountRepository accounts;

    public TimeEntryService(TimeEntryRepository timeEntries, ProjectRepository projects,
                            UserAccountRepository accounts) {
        this.timeEntries = timeEntries;
        this.projects = projects;
        this.accounts = accounts;
    }

    /** Wpis jako encja, do użytku wewnątrz serwisu; brak wpisu daje 404. */
    private TimeEntry find(Long id) {
        return timeEntries.findById(id).orElseThrow(() -> new NotFoundException("wpis czasu", id));
    }

    // ---- osoba 1 · lista wpisów (GET) ----
    /** Wszystkie wpisy czasu, od najnowszej daty pracy. */
    public List<TimeEntryResponseDTO> all() {
        return timeEntries.findAll().stream()
                .map(TimeEntryResponseDTO::from)
                .sorted((a, b) -> b.getWorkDate().compareTo(a.getWorkDate()))
                .toList();
    }

    // ---- osoba 2 · jeden wpis (GET /{id}) ----

    // ---- osoba 3 · wyszukiwanie po statusie (GET /search) ----

    // ---- osoba 1 · dodawanie wpisu (POST) ----
    /** Nowy wpis czasu: DTO żądania → encja → zapis → DTO odpowiedzi. Projekt w archiwum: 409. */
    @Transactional
    public TimeEntryResponseDTO add(NewTimeEntryRequestDTO request) {
        Project project = projects.findById(request.getProjectId())
                .orElseThrow(() -> new NotFoundException("projekt", request.getProjectId()));
        if (project.isArchived()) {
            throw new ProjectArchivedException(project.getName());
        }
        UserAccount author = accounts.findById(request.getUserAccountId())
                .orElseThrow(() -> new NotFoundException("konto", request.getUserAccountId()));
        TimeEntry saved = timeEntries.save(new TimeEntry(request.getTaskDescription(), request.getWorkDate(),
                request.getDurationMinutes(), request.isBillable(), project, author));
        return TimeEntryResponseDTO.from(saved);
    }

    // ---- osoba 2 · raport P3 (GET /report) ----

    // ---- osoba 3 · zmiana statusu (PATCH /{id}/status) ----

}
