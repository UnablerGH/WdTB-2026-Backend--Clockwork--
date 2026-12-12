package pl.wsb.clockwork.tracking.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
class P3TimeEntryRepositoryTest {

    @Autowired
    private TimeEntryRepository timeEntries;

    @Test
    @DisplayName("P3 Ile czasu zarejestrowano przy każdym projekcie? Nazwa projektu, liczba wpisów, łączna liczba minut, od największej liczby minut.")
    void p3TimePerProject() {
        List<ProjectTimeSummary> summary = timeEntries.timePerProject();

        // data.sql: Sklep B2B 180 + 120 min (2 wpisy), CRM 45 min (1 wpis); Migracja bez wpisów
        assertThat(summary)
                .extracting(ProjectTimeSummary::getProjectName, ProjectTimeSummary::getEntries, ProjectTimeSummary::getTotalMinutes)
                .containsExactly(
                        tuple("Sklep B2B - moduł płatności", 2L, 300L),
                        tuple("Aplikacja mobilna CRM", 1L, 45L));
    }
}
