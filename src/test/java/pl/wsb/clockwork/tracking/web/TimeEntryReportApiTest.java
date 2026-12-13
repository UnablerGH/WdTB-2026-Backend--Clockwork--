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
class TimeEntryReportApiTest {

    @Autowired
    private MockMvc mvc;

    @Test
    @DisplayName("GET /api/time-entries/report: P3 czas pracy na projekt, od największej liczby minut")
    void timePerProject() throws Exception {
        // data.sql: Sklep B2B 180 + 120 min (2 wpisy), CRM 45 min (1 wpis); Migracja bez wpisów
        mvc.perform(get("/api/time-entries/report"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].projectName").value("Sklep B2B - moduł płatności"))
                .andExpect(jsonPath("$[0].entries").value(2))
                .andExpect(jsonPath("$[0].totalMinutes").value(300))
                .andExpect(jsonPath("$[0].totalHours").value(5.0))
                .andExpect(jsonPath("$[1].projectName").value("Aplikacja mobilna CRM"))
                .andExpect(jsonPath("$[1].totalMinutes").value(45))
                .andExpect(jsonPath("$[1].totalHours").value(0.75));
    }
}
