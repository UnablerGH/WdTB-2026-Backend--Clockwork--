package pl.wsb.clockwork.tracking.web;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.matchesPattern;
import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class TimeEntryCreateApiTest {

    @Autowired
    private MockMvc mvc;

    private String body(String description, int minutes, long projectId) {
        return """
                {"taskDescription": "%s", "workDate": "2026-03-13", "durationMinutes": %d,
                 "projectId": %d, "userAccountId": 3}
                """.formatted(description, minutes, projectId);
    }

    @Test
    @DisplayName("POST /api/time-entries: poprawny wpis daje 201, nagłówek Location i DTO ze statusem DRAFT")
    void createsEntry() throws Exception {
        mvc.perform(post("/api/time-entries").contentType(MediaType.APPLICATION_JSON).content(body("Code review", 60, 2)))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", matchesPattern(".*/api/time-entries/\\d+")))
                .andExpect(jsonPath("$.id").value(notNullValue()))
                .andExpect(jsonPath("$.status").value("DRAFT"))
                .andExpect(jsonPath("$.billable").value(true))
                .andExpect(jsonPath("$.author").value("Bartosz"));
    }

    @Test
    @DisplayName("POST /api/time-entries: złe dane (pusty opis, ujemne minuty) dają 400")
    void rejectsInvalidData() throws Exception {
        mvc.perform(post("/api/time-entries").contentType(MediaType.APPLICATION_JSON).content(body("", -5, 2)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("POST /api/time-entries: projekt w archiwum daje 409 (ProblemDetail)")
    void rejectsArchivedProject() throws Exception {
        mvc.perform(post("/api/time-entries").contentType(MediaType.APPLICATION_JSON).content(body("Poprawki", 30, 3)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.title").value("Conflict"));
    }

    @Test
    @DisplayName("POST /api/time-entries: nieistniejący projekt daje 404 (ProblemDetail)")
    void rejectsUnknownProject() throws Exception {
        mvc.perform(post("/api/time-entries").contentType(MediaType.APPLICATION_JSON).content(body("Poprawki", 30, 99)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.detail").value("Nie znaleziono: projekt o id = 99"));
    }
}
