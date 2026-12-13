package pl.wsb.clockwork.tracking.web;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class TimeEntryStatusChangeApiTest {

    @Autowired
    private MockMvc mvc;

    private org.springframework.test.web.servlet.ResultActions changeStatus(long id, String body) throws Exception {
        return mvc.perform(patch("/api/time-entries/{id}/status", id).contentType(MediaType.APPLICATION_JSON).content(body));
    }

    @Test
    @DisplayName("PATCH /api/time-entries/3/status: DRAFT → SUBMITTED daje 200 i nowy status")
    void movesToNextStatus() throws Exception {
        changeStatus(3, "{\"status\": \"SUBMITTED\"}")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(3))
                .andExpect(jsonPath("$.status").value("SUBMITTED"));
    }

    @Test
    @DisplayName("PATCH /api/time-entries/1/status: wpis zafakturowany (INVOICED) nie wraca do DRAFT: 409")
    void cannotGoBack() throws Exception {
        changeStatus(1, "{\"status\": \"DRAFT\"}")
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409));
    }

    @Test
    @DisplayName("PATCH /api/time-entries/3/status: przeskok DRAFT → APPROVED daje 409")
    void cannotSkipStep() throws Exception {
        changeStatus(3, "{\"status\": \"APPROVED\"}")
                .andExpect(status().isConflict());
    }

    @Test
    @DisplayName("PATCH /api/time-entries/999/status: brak wpisu daje 404; brak statusu w żądaniu 400")
    void notFoundAndInvalid() throws Exception {
        changeStatus(999, "{\"status\": \"SUBMITTED\"}").andExpect(status().isNotFound());
        changeStatus(3, "{}").andExpect(status().isBadRequest());
    }
}
