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
    /** GET /api/time-entries: lista wszystkich wpisów czasu. */
    @GetMapping
    public List<TimeEntryResponseDTO> all() {
        return service.all();
    }

    // ---- osoba 2 · jeden wpis (GET /{id}) ----

    // ---- osoba 3 · wyszukiwanie po statusie (GET /search) ----

    // ---- osoba 1 · dodawanie wpisu (POST) ----
    /** POST /api/time-entries: dodanie wpisu; złe dane 400, sukces 201 z adresem nowego wpisu. */
    @PostMapping
    public ResponseEntity<TimeEntryResponseDTO> add(@Valid @RequestBody NewTimeEntryRequestDTO request) {
        TimeEntryResponseDTO saved = service.add(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    // ---- osoba 2 · raport P3 (GET /report) ----

    // ---- osoba 3 · zmiana statusu (PATCH /{id}/status) ----

}
