package pl.wsb.clockwork.tracking.web;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class TimeEntryByIdApiTest {

    @Autowired
    private MockMvc mvc;

    @Test
    @DisplayName("GET /api/time-entries/1: wpis z data.sql jako DTO")
    void returnsOneEntry() throws Exception {
        mvc.perform(get("/api/time-entries/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.taskDescription").value("Implementacja API koszyka i walidacji"))
                .andExpect(jsonPath("$.durationMinutes").value(180))
                .andExpect(jsonPath("$.status").value("INVOICED"))
                .andExpect(jsonPath("$.projectName").value("Sklep B2B - moduł płatności"))
                .andExpect(jsonPath("$.author").value("Wojciech"));
    }

    @Test
    @DisplayName("GET /api/time-entries/999: brak wpisu daje 404 z polami status, title, detail")
    void unknownIdGives404() throws Exception {
        mvc.perform(get("/api/time-entries/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.title").value("Not Found"))
                .andExpect(jsonPath("$.detail").value("Nie znaleziono: wpis czasu o id = 999"));
    }
}
