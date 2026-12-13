package pl.wsb.clockwork.tracking.web;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class TimeEntrySearchApiTest {

    @Autowired
    private MockMvc mvc;

    @Test
    @DisplayName("GET /api/time-entries/search?status=APPROVED: tylko wpisy o tym statusie")
    void searchByStatus() throws Exception {
        mvc.perform(get("/api/time-entries/search").param("status", "APPROVED"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id").value(2))
                .andExpect(jsonPath("$[0].status").value("APPROVED"));
    }

    @Test
    @DisplayName("GET /api/time-entries/search?status=SUBMITTED: brak wpisów daje pustą listę")
    void searchWithoutResults() throws Exception {
        mvc.perform(get("/api/time-entries/search").param("status", "SUBMITTED"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    @DisplayName("GET /api/time-entries/search?status=XYZ: nieznany status daje 400")
    void unknownStatusGives400() throws Exception {
        mvc.perform(get("/api/time-entries/search").param("status", "XYZ"))
                .andExpect(status().isBadRequest());
    }
}
