package pl.wsb.clockwork.project.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.clockwork.project.entity.Project;

@DataJpaTest
class P2ProjectRepositoryTest {

    @Autowired
    private ProjectRepository projects;

    @Test
    @DisplayName("P2 Przy których projektach zarejestrowano co najmniej jeden wpis czasu pracy w podanym okresie? Każdy projekt tylko raz.")
    void p2ProjectsWithTimeEntriesInPeriod() {
        // 10-11.03.2026: dwa wpisy, oba przy "Sklep B2B…" - projekt ma się pojawić raz
        List<Project> found = projects.withTimeEntriesBetween(LocalDate.of(2026, 3, 10), LocalDate.of(2026, 3, 11));

        assertThat(found).extracting(Project::getName).containsExactly("Sklep B2B - moduł płatności");
    }

    @Test
    @DisplayName("P2 Cały okres 10-12.03.2026 - dwa projekty, bez projektu bez wpisów")
    void p2WholePeriod() {
        List<Project> found = projects.withTimeEntriesBetween(LocalDate.of(2026, 3, 10), LocalDate.of(2026, 3, 12));

        assertThat(found).extracting(Project::getName)
                .containsExactly("Aplikacja mobilna CRM", "Sklep B2B - moduł płatności");
    }
}
