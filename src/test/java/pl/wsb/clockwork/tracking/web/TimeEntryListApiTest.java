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
class TimeEntryListApiTest {

    @Autowired
    private MockMvc mvc;

    @Test
    @DisplayName("GET /api/time-entries: lista wpisów z data.sql jako DTO, od najnowszej daty")
    void listsAllEntries() throws Exception {
        mvc.perform(get("/api/time-entries"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$[0].workDate").value("2026-03-12"))
                .andExpect(jsonPath("$[0].projectName").value("Aplikacja mobilna CRM"))
                .andExpect(jsonPath("$[0].author").value("Bartosz"));
    }
}
