package pl.wsb.clockwork.project.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.clockwork.project.entity.Project;

@DataJpaTest
class P1ProjectRepositoryTest {

    @Autowired
    private ProjectRepository projects;

    @Test
    @DisplayName("P1 Jakie projekty realizujemy dla klienta o podanym numerze NIP? Alfabetycznie według nazwy projektu.")
    void p1ProjectsOfClientByTaxId() {
        // TechNova (PL5213001122) ma w data.sql dwa projekty: "Sklep B2B…" i "Migracja bazy danych"
        List<Project> found = projects.findByClient_TaxIdOrderByNameAsc("PL5213001122");

        assertThat(found).extracting(Project::getName)
                .containsExactly("Migracja bazy danych", "Sklep B2B - moduł płatności");
    }

    @Test
    @DisplayName("P1 Klient bez projektów (FinTrack) - pusta lista")
    void p1ClientWithoutProjects() {
        assertThat(projects.findByClient_TaxIdOrderByNameAsc("PL1132994455")).isEmpty();
    }
}
