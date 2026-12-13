package pl.wsb.clockwork.tracking.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.clockwork.tracking.application.TimeEntryService;
import pl.wsb.clockwork.tracking.dto.*;
import pl.wsb.clockwork.tracking.entity.TimeEntryStatus;

import java.net.URI;
import java.util.List;

/** REST API wpisów czasu pracy. Kontroler jest cienki: przyjmuje żądanie, woła serwis, oddaje DTO. */
@RestController
@RequestMapping("/api/time-entries")
public class TimeEntryController {

    private final TimeEntryService service;

    public TimeEntryController(TimeEntryService service) {
        this.service = service;
    }

    // ---- osoba 1 · lista wpisów (GET) ----

    // ---- osoba 2 · jeden wpis (GET /{id}) ----

    // ---- osoba 3 · wyszukiwanie po statusie (GET /search) ----
    /** GET /api/time-entries/search?status=APPROVED: wpisy o podanym statusie. */
    @GetMapping("/search")
    public List<TimeEntryResponseDTO> search(@RequestParam TimeEntryStatus status) {
        return service.byStatus(status);
    }

    // ---- osoba 1 · dodawanie wpisu (POST) ----

    // ---- osoba 2 · raport P3 (GET /report) ----

    // ---- osoba 3 · zmiana statusu (PATCH /{id}/status) ----
    /** PATCH /api/time-entries/{id}/status: zmiana statusu wpisu, np. {"status": "SUBMITTED"}. */
    @PatchMapping("/{id}/status")
    public TimeEntryResponseDTO changeStatus(@PathVariable Long id,
                                             @Valid @RequestBody TimeEntryStatusChangeRequestDTO request) {
        return service.changeStatus(id, request);
    }

}
